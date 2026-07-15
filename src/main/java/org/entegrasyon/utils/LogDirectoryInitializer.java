package org.entegrasyon.utils;

import java.io.File;

public class LogDirectoryInitializer {

    public static void initializeLogDirectory() {

        String logDirPath = System.getProperty("catalina.base") + "/logs/edevlet";

        File logDir = new File(logDirPath);

        if (!logDir.exists()) {

            boolean created = logDir.mkdirs();

            if (created) {
                System.out.println("Log dizini oluşturuldu: " + logDirPath);
            } else {
                System.out.println("Log dizini oluşturulamadı: " + logDirPath);
            }

        } else {
            System.out.println("Log dizini zaten mevcut: " + logDirPath);
        }
    }
}