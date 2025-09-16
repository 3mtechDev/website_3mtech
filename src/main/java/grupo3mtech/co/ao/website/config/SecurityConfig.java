/*
package anluge.co.ao.ecomerce.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // permite tudo sem login
                //.requestMatchers("/","/login", "/css/**", "/js/**", "/images/**").permitAll()
                //.anyRequest().authenticated()
            )
            .csrf(csrf -> csrf.disable()); // desativa CSRF para testes
        return http.build();
    }
}

 */