package org.entegrasyon.utils;

import java.security.Security;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class EdevletLogger implements ServletContextListener {

    private static final Logger logger = LogManager.getLogger(EdevletLogger.class);

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        LogDirectoryInitializer.initializeLogDirectory();

        long startTime = System.currentTimeMillis();

        logger.info("Uygulama başlatılıyor: {}", sce.getServletContext().getContextPath());

        try {

            Security.addProvider(new BouncyCastleProvider());

            logger.info("BouncyCastle provider eklendi.");

        } catch (Exception e) {

            logger.error("Başlatma hatası", e);

        }

        long endTime = System.currentTimeMillis();

        logger.info("Başlatma süresi: {} ms", (endTime - startTime));
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        logger.info("Uygulama kapatılıyor.");

    }
}