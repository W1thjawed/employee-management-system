package com.champion.EmsApplication.config;



import com.champion.EmsApplication.exception.RestAccessDeniedHandler;
import com.champion.EmsApplication.exception.RestAuthenticationEntryPoint;
import com.champion.EmsApplication.security.CustomUserDetailsService;
import com.champion.EmsApplication.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
                            CustomUserDetailsService customUserDetailsService){
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }




    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
                            throws Exception{
        return configuration.getAuthenticationManager();

    }
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // Register & Login

                        .requestMatchers("/api/auth/**")
                        .permitAll()

                        //swagger
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-ui.html"
                        )
                        .permitAll()


                        // USER MANAGEMENT


                        .requestMatchers("/api/users/**")
                        .hasAnyRole("ADMIN", "OWNER")


                        // ATTENDANCE MANAGEMENT

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/attendance/**")
                        .hasAnyRole("USER", "HR", "ADMIN","OWNER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/attendance/**")
                        .hasAnyRole("HR", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/attendance/**")
                        .hasAnyRole("HR", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/attendance/**")
                        .hasAnyRole("ADMIN", "OWNER")

                        // Department
                        .requestMatchers("/api/departments/**")
                        .hasAnyRole("HR", "ADMIN", "OWNER")


                        // LEAVE MANAGEMENT

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/leaves/**")
                        .hasAnyRole("USER", "HR", "ADMIN")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/leaves/**")
                        .hasAnyRole("USER", "HR", "ADMIN","OWNER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/leaves/**")
                        .hasAnyRole("HR", "ADMIN", "OWNER")


                        // SALARY MANAGEMENT

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/salaries/**"
                        )
                        .hasAnyRole("USER", "HR", "ADMIN","OWNER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/salaries/**"
                        )
                        .hasAnyRole("HR", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/salaries/**"
                        )
                        .hasAnyRole("HR", "ADMIN", "OWNER")


                        // EMPLOYEE MANAGEMENT


                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/employees/**")
                        .hasAnyRole("USER", "HR", "ADMIN","OWNER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/employees/**")
                        .hasAnyRole("HR", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/employees/**")
                        .hasAnyRole("HR", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/employees/**")
                        .hasAnyRole("ADMIN", "OWNER")

                        // Everything else

                        .anyRequest()
                        .authenticated()
                )

                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(
                                new RestAuthenticationEntryPoint()
                        )
                        .accessDeniedHandler(
                                new RestAccessDeniedHandler()
                        )
                )

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class);

//                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

}
