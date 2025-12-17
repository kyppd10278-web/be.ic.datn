package x10.trainup.payment.infra.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vn.payos.PayOS;

@Configuration
public class PayOSConfig {

    @Bean
    public PayOS payOS(
            @Value("${payos.client-id}") String clientId,
            @Value("${payos.api-key}") String apiKey,
            @Value("${payos.checksum-key}") String checksumKey
    ) {
        System.out.println("[PayOSConfig] clientId=" + clientId);
        System.out.println("[PayOSConfig] apiKey=" + apiKey);
        System.out.println("[PayOSConfig] checksumKey=" + checksumKey);
        return new PayOS(clientId, apiKey, checksumKey);
    }
}
