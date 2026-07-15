package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.BkmOdemeDao;
import org.entegrasyon.dao.BkmOdemeDetayDao;
import org.entegrasyon.dao.BkmOdemeParametreDao;
import org.entegrasyon.dao.TahakkukDao;
import org.entegrasyon.model.PaymentDetailDTO;
import org.entegrasyon.model.request.PreparePaymentOrderGDTO;
import org.entegrasyon.model.response.PreparePaymentOrderCDTO;
import org.entegrasyon.utils.CheckAndSetInfo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class PreparePaymentOrderRepository {

    private static final Logger logger =
            LogManager.getLogger(PreparePaymentOrderRepository.class);

    private final TahakkukDao tahakkukDao =
            new TahakkukDao();

    private final BkmOdemeDao bkmOdemeDao =
            new BkmOdemeDao();

    private final BkmOdemeDetayDao bkmOdemeDetayDao =
            new BkmOdemeDetayDao();

    private final BkmOdemeParametreDao bkmOdemeParametreDao =
            new BkmOdemeParametreDao();

    public PreparePaymentOrderCDTO preparePayment(
            PreparePaymentOrderGDTO request) {

        PreparePaymentOrderCDTO validation =
                validateRequest(request);

        if (validation != null) {
            return validation;
        }

        Connection connection = null;

        try {

            connection =
                    DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK);

            connection.setAutoCommit(false);

            Map<String, String> params =
                    request.getParametreler();

            String tckn =
                    params.get("edk_tcknSicil");

            int odemeSayisi =
                    Integer.parseInt(params.get("OdemeSayisi"));

            String sicil =
                    CheckAndSetInfo.findSicilByTckn(connection, tckn);

            if (sicil == null) {
                return createResponse(
                        "1",
                        "Vatandaş bulunamadı");
            }

            int sicilNo =
                    Integer.parseInt(sicil);

            List<Integer> recordIds =
                    getRecordIds(params, odemeSayisi);

            Integer paymentStatus =
                    bkmOdemeDao.getPaymentStatus(connection, recordIds);

            if (paymentStatus != null) {

                if (paymentStatus == 10) {
                    return createResponse(
                            "1",
                            "Seçilen borçlar için bekleyen bir ödeme işlemi bulunmaktadır.");
                }

                if (paymentStatus == 20) {
                    return createResponse(
                            "1",
                            "Seçilen borçlar daha önce ödenmiştir.");
                }
            }
            if (!tahakkukDao.validateOwnership(
                    connection,
                    sicilNo,
                    recordIds)) {

                return createResponse(
                        "1",
                        "Borç sahipliği doğrulanamadı");
            }

            List<PaymentDetailDTO> paymentDetails =
                    tahakkukDao.calculatePaymentDetails(
                            connection,
                            recordIds);

            if (paymentDetails == null || paymentDetails.isEmpty()) {

                return createResponse(
                        "1",
                        "Tahakkuk bulunamadı");
            }

            BigDecimal toplamTutar = BigDecimal.ZERO;

            for (PaymentDetailDTO detail : paymentDetails) {

                toplamTutar =
                        toplamTutar.add(detail.getToplamTutar());
            }

            // BKM'ye dönecek transaction numarası
            String merchantTransactionId =
                    UUID.randomUUID().toString();

            // DB Primary Key
            Long bkmOdemeId =
                    bkmOdemeDao.insertBkmOdeme(
                            connection,
                            merchantTransactionId,
                            request.getGatewayMerchantId(),
                            toplamTutar,
                            "TRY",
                            "10",
                            ""
                    );

            bkmOdemeDetayDao.insertBkmOdemeDetay(
                    connection,
                    bkmOdemeId,
                    paymentDetails);

            bkmOdemeParametreDao.insertBkmOdemeParametre(
                    connection,
                    bkmOdemeId,
                    params);

            connection.commit();

            PreparePaymentOrderCDTO response =
                    createResponse(
                            "0",
                            "İşlem Başarılı");

            response.setMerchantTransactionId(
                    merchantTransactionId);

            response.setPaymentAmount(
                    toplamTutar);

            response.setPaymentCurrency(
                    "TRY");

            response.setPaymentPreference(
                    "10");

            response.setPaymentTransactionType(
                    "");
            response.setDetail(params);

            return response;

        } catch (Exception e) {

            rollback(connection);

            logger.error(
                    "PreparePaymentOrder hatası.",
                    e);

            return createResponse(
                    "999",
                    "Beklenmeyen bir hata oluştu.");

        } finally {

            closeConnection(connection);
        }
    }

    private PreparePaymentOrderCDTO validateRequest(
            PreparePaymentOrderGDTO request) {

        if (request == null) {

            return createResponse(
                    "1",
                    "Request boş.");
        }

        if (isBlank(request.getGatewayMerchantId())) {

            return createResponse(
                    "1",
                    "GatewayMerchantId boş.");
        }

        Map<String, String> params =
                request.getParametreler();

        if (params == null || params.isEmpty()) {

            return createResponse(
                    "1",
                    "Parametre bulunamadı.");
        }

        if (isBlank(params.get("edk_tcknSicil"))) {

            return createResponse(
                    "1",
                    "TCKN bilgisi bulunamadı.");
        }

        if (isBlank(params.get("OdemeSayisi"))) {

            return createResponse(
                    "1",
                    "OdemeSayisi bulunamadı.");
        }

        return null;
    }

    private PreparePaymentOrderCDTO createResponse(
            String code,
            String message) {

        PreparePaymentOrderCDTO response =
                new PreparePaymentOrderCDTO();

        response.setReturnCode(code);
        response.setReturnMessage(message);

        return response;
    }

    private List<Integer> getRecordIds(
            Map<String, String> params,
            int odemeSayisi) {

        List<Integer> recordIds =
                new ArrayList<>();

        for (int i = 1; i <= odemeSayisi; i++) {

            String value =
                    params.get("Odeme" + i);

            if (isBlank(value)) {

                throw new IllegalArgumentException(
                        "Odeme" + i + " parametresi bulunamaexistsWaitingPaymentdı.");
            }

            recordIds.add(
                    Integer.parseInt(value));
        }

        return recordIds;
    }

    private void rollback(
            Connection connection) {

        if (connection == null) {
            return;
        }

        try {

            connection.rollback();

        } catch (SQLException e) {

            logger.error(
                    "Rollback hatası.",
                    e);
        }
    }

    private void closeConnection(
            Connection connection) {

        if (connection == null) {
            return;
        }

        try {

            connection.close();

        } catch (SQLException e) {

            logger.error(
                    "Connection kapatılamadı.",
                    e);
        }
    }

    private boolean isBlank(
            String value) {

        return value == null ||
                value.trim().isEmpty();
    }
}