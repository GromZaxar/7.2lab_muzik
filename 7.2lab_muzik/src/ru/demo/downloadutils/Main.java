package ru.demo.downloadutils;

import java.io.*;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

public class Main {

    /**
     * Загружает файл по URL с использованием NIO
     * @param fileUrl URL файла для загрузки
     * @param outputPath Путь для сохранения файла
     * @throws IOException если произошла ошибка при загрузке
     */
    public static void downloadFile(String fileUrl, String outputPath) throws IOException {
        URL url = new URL(fileUrl);

        try (ReadableByteChannel byteChannel = Channels.newChannel(url.openStream());
             FileOutputStream stream = new FileOutputStream(outputPath)) {

            stream.getChannel().transferFrom(byteChannel, 0, Long.MAX_VALUE);
        }
    }

    /**
     * Загружает файл с проверкой расширения
     * @param fileUrl URL файла
     * @param outputPath Путь для сохранения
     * @param allowedExtensions Разрешенные расширения
     * @throws IOException если расширение не разрешено или ошибка загрузки
     */
    public static void downloadFileWithExtensionCheck(String fileUrl,
                                                      String outputPath,
                                                      String[] allowedExtensions) throws IOException {

        // Проверяем расширение файла
        String fileName = getFileNameFromUrl(fileUrl);
        boolean isValid = false;

        for (String ext : allowedExtensions) {
            if (fileName.toLowerCase().endsWith(ext.toLowerCase())) {
                isValid = true;
                break;
            }
        }

        if (!isValid) {
            throw new IOException("Недопустимое расширение файла: " + fileName);
        }

        downloadFile(fileUrl, outputPath);
    }

    /**
     * Извлекает имя файла из URL
     */
    private static String getFileNameFromUrl(String fileUrl) {
        int lastSlash = fileUrl.lastIndexOf('/');
        int queryStart = fileUrl.indexOf('?', lastSlash);

        if (queryStart != -1) {
            return fileUrl.substring(lastSlash + 1, queryStart);
        } else {
            return fileUrl.substring(lastSlash + 1);
        }
    }
}