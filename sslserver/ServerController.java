package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServerController {

    @RequestMapping("/hash")
    public String checksum() {

        String data = "Hello World Check Sum!";

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(
                    data.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();

            for (byte b : encodedHash) {
                String hex = Integer.toHexString(0xff & b);

                if (hex.length() == 1) {
                    hexString.append('0');
                }

                hexString.append(hex);
            }

            return "<h2>Artemis Financial</h2>"
                    + "<p><strong>Data:</strong> " + data + "</p>"
                    + "<p><strong>SHA-256 Checksum:</strong></p>"
                    + "<p>" + hexString.toString() + "</p>";

        } catch (NoSuchAlgorithmException e) {
            return "Error generating checksum.";
        }
    }
}
