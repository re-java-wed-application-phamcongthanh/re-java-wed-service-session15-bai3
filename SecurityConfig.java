import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // 1. Cho phép mọi người truy cập tự do vào trang chủ "/"
                        .requestMatchers("/").permitAll()

                        // 2. Tất cả các request khác (như /products) BẮT BUỘC phải đăng nhập
                        .anyRequest().authenticated()
                )
                // 3. Sử dụng Form Login mặc định do Spring Security cung cấp để người dùng nhập user/pass
                .formLogin(form -> form.permitAll());

        return http.build();
    }
}