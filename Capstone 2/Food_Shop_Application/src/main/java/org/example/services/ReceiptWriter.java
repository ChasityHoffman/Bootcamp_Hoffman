package org.example.services;

import org.example.model.Order;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public void saveReceipt(Order order) {

        try {

            File directory = new File("receipts");

            if (!directory.exists()) {
                directory.mkdir();
            }

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "yyyyMMdd-HHmmss"
                    );

            String fileName =
                    "receipts/" +
                            LocalDateTime.now()
                                    .format(formatter)
                            + ".txt";

            FileWriter writer =
                    new FileWriter(fileName);

            writer.write(order.toString());

            writer.close();

            System.out.println(
                    "Receipt saved."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error saving receipt."
            );
        }
    }
}
