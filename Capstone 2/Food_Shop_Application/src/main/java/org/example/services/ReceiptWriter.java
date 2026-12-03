package org.example.services;

import org.example.model.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {

        File directory = new File("src/main/resources/receipts");
        directory.mkdirs();

        LocalDateTime now = LocalDateTime.now();

        // File name format required by the PDF: yyyyMMdd-HHmmss.txt
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";

        File file = new File(directory, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

            writer.write("SENSHI'S CAULDRON - RECEIPT");
            writer.newLine();
            writer.write("Ordered: " + now.format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.newLine();
            writer.write("--------------------------------");
            writer.newLine();
            writer.write(order.toString());
            writer.newLine();

            System.out.println("Receipt saved: " + file.getPath());

        } catch (Exception e) {
            System.out.println("Error saving receipt: " + e);
        }
    }
}
