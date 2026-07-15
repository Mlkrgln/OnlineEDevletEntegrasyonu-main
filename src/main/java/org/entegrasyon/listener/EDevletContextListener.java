package org.entegrasyon.listener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.entegrasyon.endpoint.EDevletEndpoint;
import org.entegrasyon.utils.LogDirectoryInitializer;

import javax.servlet.ServletContextListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.annotation.WebListener;

@WebListener
public class EDevletContextListener implements ServletContextListener {

    // Log4j2 Logger Tanımı
    private static final Logger logger = LogManager.getLogger(EDevletContextListener.class);

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            // Uygulama başlatılmadan önce yapılacak işlemler
            logger.info("E-Devlet Application is starting...");
            LogDirectoryInitializer.initializeLogDirectory();
            // EDevletEndpoint'i başlat
            EDevletEndpoint.start();

            // Başarılı başlatma mesajı
            logger.info("E-Devlet Application started successfully!");
        } catch (Exception e) {
            // Hata durumunda log yaz
            logger.error("Error during application startup: ", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Uygulama kapatılmadan önce yapılacak işlemler
        logger.info("E-Devlet Application is shutting down...");

    }
}
