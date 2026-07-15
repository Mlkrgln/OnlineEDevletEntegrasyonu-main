package org.entegrasyon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.entegrasyon.Enum.Database;
import org.entegrasyon.config.DatabaseConfig;
import org.entegrasyon.dao.BkmOdemeDao;
import org.entegrasyon.dao.TahakkukDao;
import org.entegrasyon.dao.TahsilatDao;

import org.entegrasyon.entity.BkmOdeme;
import org.entegrasyon.entity.Tahakkuk;
import org.entegrasyon.model.MakbuzNoInfo;
import org.entegrasyon.model.request.NotifyPaymentGDTO;
import org.entegrasyon.model.response.NotifyPaymentCDTO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;
import java.util.UUID;

import static org.eclipse.jetty.util.StringUtil.isBlank;

public class NotifyPaymentRepository {

    private static final Logger logger =
            LogManager.getLogger(NotifyPaymentRepository.class);

    private static final int KAYIT_ID = 4;

    private final BkmOdemeDao bkmOdemeDao = new BkmOdemeDao();
    private final TahakkukDao tahakkukDao = new TahakkukDao();
    private final TahsilatDao tahsilatDao = new TahsilatDao();
    private final MakbuzBilgisiRepository makbuzRepo =
            new MakbuzBilgisiRepository();

    public NotifyPaymentCDTO notifyPayment(NotifyPaymentGDTO request) {

        NotifyPaymentCDTO validation = validateRequest(request);
        if (validation != null) {
            return validation;
        }

        Connection genelConn = null;
        Connection iqConn = null;

        try {

            genelConn  = DatabaseConfig.getConnection(Database.GENEL_TAHAKKUK);
            iqConn = DatabaseConfig.getConnection(Database.AVANTGARDE_IQ);
            genelConn.setAutoCommit(false);
            iqConn.setAutoCommit(false);

            BkmOdeme odeme = bkmOdemeDao.findByMerchantTransactionId(
                    genelConn,
                    request.getMerchantTransactionId());

            if (odeme == null) {
                return createResponse(
                        "999",
                        "Ödeme bulunamadı.",
                        null);
            }

            Long bkmOdemeId = odeme.getId();

            if (!request.getGatewayMerchantId().equals(odeme.getGatewayMerchantId())) {
                return createResponse(
                        "999",
                        "GatewayMerchantId hatalı.",
                        null);
            }

            if (request.getPaymentAmount().compareTo(odeme.getPaymentAmount()) != 0) {
                return createResponse(
                        "999",
                        "Ödeme tutarı uyuşmuyor.",
                        null);
            }

            if (!request.getPaymentCurrency().equals(odeme.getPaymentCurrency())) {
                return createResponse(
                        "999",
                        "Para birimi hatalı.",
                        null);
            }

            NotifyPaymentCDTO duplicate =
                    checkDuplicatePayment(genelConn, odeme);

            if (duplicate != null) {
                rollback(genelConn);
                rollback(iqConn);
                return duplicate;
            }

           MakbuzNoInfo makbuz = processPayments(genelConn, iqConn, request, bkmOdemeId);

            String notificationReferenceNumber =
                    finalizePayment(
                            genelConn,
                            iqConn,
                            bkmOdemeId,
                            request,
                            makbuz);

            return createResponse(
                    "0",
                    "Başarılı",
                    notificationReferenceNumber);

        } catch (Exception e) {

            rollback(genelConn);
            rollback(iqConn);

            logger.error("NotifyPayment hatası.", e);

            return createResponse(
                    "999",
                    "Hata oluştu tekrar deneyiniz.",
                    null);

        } finally {

            closeConnection(genelConn);
            closeConnection(iqConn);
        }
    }
    /**
     * NotifyPayment request validasyonu.
     */
    private NotifyPaymentCDTO validateRequest(NotifyPaymentGDTO request) {

        if (isBlank(request.getGatewayMerchantId())) {
            return createResponse(
                    "999",
                    "GatewayMerchantId boş.",
                    null);
        }

        if (request.getReconciliationDate() == null) {
            return createResponse(
                    "999",
                    "ReconciliationDate boş.",
                    null);
        }

        if (request.getSurchargeAmount() == null) {
            return createResponse(
                    "999",
                    "SurchargeAmount boş.",
                    null);
        }

        if (request == null) {
            return createResponse(
                    "999",
                    "Request boş.",
                    null);
        }

        if (isBlank(request.getMerchantTransactionId())) {
            return createResponse(
                    "999",
                    "MerchantTransactionId boş.",
                    null);
        }

        if (isBlank(request.getOrderId())) {
            return createResponse(
                    "999",
                    "OrderId boş.",
                    null);
        }

        if (isBlank(request.getBankCode())) {
            return createResponse(
                    "999",
                    "BankCode boş.",
                    null);
        }

        if (request.getPaymentDate() == null) {
            return createResponse(
                    "999",
                    "PaymentDate boş.",
                    null);
        }

        if (request.getPaymentAmount() == null) {
            return createResponse(
                    "999",
                    "PaymentAmount boş.",
                    null);
        }

        if (isBlank(request.getPaymentCurrency())) {
            return createResponse(
                    "999",
                    "PaymentCurrency boş.",
                    null);
        }

        if (isBlank(request.getPaymentChannel())) {
            return createResponse(
                    "999",
                    "PaymentChannel boş.",
                    null);
        }

        return null;
    }
    /**
     * String boş kontrolü.
     */
    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
    /**
     * Servis cevabı oluşturur.
     */
    private NotifyPaymentCDTO createResponse(
            String returnCode,
            String returnMessage,
            String notificationReferenceNumber) {

        NotifyPaymentCDTO response = new NotifyPaymentCDTO();

        response.setReturnCode(returnCode);
        response.setReturnMessage(returnMessage);
        response.setNotificationReferenceNumber(notificationReferenceNumber);

        return response;
    }
    private MakbuzNoInfo processPayments(
            Connection genelConn,
            Connection iqConn,
            NotifyPaymentGDTO request,
            Long bkmOdemeId) throws Exception {

        List<Long> recordIds =
                bkmOdemeDao.getRecordIdsFromDetay(genelConn, bkmOdemeId);

        if (recordIds == null || recordIds.isEmpty()) {
            throw new Exception("Ödenecek kayıt bulunamadı.");
        }

        MakbuzNoInfo makbuz =
                makbuzRepo.getNextMakbuzNoAndLock(iqConn, KAYIT_ID);

        boolean paymentCreated = false;

        for (Long recordId : recordIds) {

            Tahakkuk borc =
                    tahakkukDao.findByIdForPayment(genelConn, recordId.intValue());

            if (borc == null) {

                logger.warn(
                        "Borç bulunamadı. RecordId={}",
                        recordId);

                continue;
            }

            paymentCreated = true;

            insertMainPayment(
                    genelConn,
                    request,
                    makbuz,
                    borc);

            insertInterestPayment(
                    genelConn,
                    request,
                    makbuz,
                    borc);

            updateTahakkuk(
                    genelConn,
                    request,
                    makbuz,
                    borc,
                    recordId);
        }

        if (!paymentCreated) {
            throw new Exception("Tahsil edilecek aktif borç bulunamadı.");
        }

        return makbuz;
    }
    private void insertMainPayment(
            Connection connection,
            NotifyPaymentGDTO request,
            MakbuzNoInfo makbuz,
            Tahakkuk borc) throws Exception {

        tahsilatDao.insertTahsilatFromSp(

                connection,

                request.getOrderId(),

                makbuz.getMakbuzNo(),

                makbuz.getMakbuzSeri(),

                borc,

                borc.getOdeme(),

                borc.getGelirKod(),

                request.getPaymentDate(),

                KAYIT_ID,

                borc.getAciklama());
    }
    private void insertInterestPayment(
            Connection connection,
            NotifyPaymentGDTO request,
            MakbuzNoInfo makbuz,
            Tahakkuk borc) throws Exception {

        tahsilatDao.insertGecikmeTahsilati(

                connection,

                request.getOrderId(),

                makbuz.getMakbuzNo(),

                makbuz.getMakbuzSeri(),

                borc,

                request.getPaymentDate(),

                KAYIT_ID);
    }
    private void updateTahakkuk(
            Connection connection,
            NotifyPaymentGDTO request,
            MakbuzNoInfo makbuz,
            Tahakkuk borc,
            Long recordId) throws Exception {

        tahakkukDao.updateTahakkukForPaymentFull(

                connection,

                recordId.intValue(),

                String.valueOf(borc.getSicilNo()),

                request.getOrderId(),

                makbuz.getMakbuzSeri(),

                makbuz.getMakbuzNo(),

                request.getPaymentDate());
    }
    private NotifyPaymentCDTO checkDuplicatePayment(
            Connection connection,
            BkmOdeme odeme) {

        if (odeme.getNotificationStatus() != null
                && odeme.getNotificationStatus() == 20) {

            logger.info(
                    "Mükerrer ödeme. MerchantTransactionId={}",
                    odeme.getMerchantTransactionId());

            return createResponse(
                    "0",
                    "Tahsilat zaten alınmış.",
                    odeme.getNotificationReferenceNumber());
        }

        return null;
    }
    private String finalizePayment(
            Connection connection,
            Connection iqConn,
            Long bkmOdemeId,
            NotifyPaymentGDTO request,
            MakbuzNoInfo makbuz) throws Exception {

        // Makbuz sıra numarasını artır
        makbuzRepo.incrementMakbuzSiraNo(
                iqConn,
                KAYIT_ID);

        // BKM ödeme durumunu başarılı yap
        String notificationReferenceNumber = UUID.randomUUID().toString();

        bkmOdemeDao.updateToSuccess(
                connection,
                bkmOdemeId,
                request,
                notificationReferenceNumber);

        // GenelTahakkuk işlemleri
        connection.commit();

        // IQ sadece sayaç
        iqConn.commit();

        logger.info(
                "NotifyPayment başarılı. MerchantTransactionId={}, MakbuzNo={}",
                bkmOdemeId,
                makbuz.getMakbuzNo());
        return notificationReferenceNumber;
    }
    private void rollback(Connection connection) {

        if (connection == null) {
            return;
        }

        try {

            connection.rollback();

        } catch (Exception e) {

            logger.error(
                    "Rollback sırasında hata oluştu.",
                    e);

        }
    }
    private void closeConnection(Connection connection) {

        if (connection == null) {
            return;
        }

        try {

            connection.close();

        } catch (Exception e) {

            logger.error(
                    "Connection kapatılamadı.",
                    e);

        }
    }
}