package x10.trainup.discord.service.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
@ConfigurationProperties(prefix = "discord")
@Getter
@Setter
public class DiscordConfig {

    /**
     * Map với discord.webhook-url trong application.yml
     */
    private String webhookUrl;

    /**
     * RestTemplate dùng để call Discord webhook
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
