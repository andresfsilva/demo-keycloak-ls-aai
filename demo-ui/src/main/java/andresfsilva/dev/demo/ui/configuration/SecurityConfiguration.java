package andresfsilva.dev.demo.ui.configuration;

import com.vaadin.flow.spring.security.VaadinSecurityConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.with(VaadinSecurityConfigurer.vaadin(), vaadin -> {
            vaadin.oauth2LoginPage("/oauth2/authorization/ega", "{baseUrl}");
        });

        http.oauth2Client(Customizer.withDefaults());

        return http.build();
    }
}
