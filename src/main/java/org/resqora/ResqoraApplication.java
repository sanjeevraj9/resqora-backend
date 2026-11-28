package org.resqora;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ResqoraApplication {

    public static void main(String[] args) throws Exception {
    	 String base64 = System.getenv("DB_TRUSTSTORE_BASE64");

         if (base64 == null || base64.isBlank()) {
             throw new IllegalStateException("DB_TRUSTSTORE_BASE64 is missing");
         }

         byte[] decoded = Base64.getDecoder().decode(base64.trim());

         Path trustStorePath = Path.of("/tmp/aiven-truststore.p12");
         Files.write(trustStorePath, decoded);
        SpringApplication.run(ResqoraApplication.class, args);
    }

}
