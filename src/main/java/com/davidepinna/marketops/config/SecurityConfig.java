package com.davidepinna.marketops.config;
import org.springframework.beans.factory.annotation.Value;import org.springframework.context.annotation.*;import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.authentication.*;
import org.springframework.security.web.SecurityFilterChain;import org.springframework.web.cors.*;
import javax.crypto.spec.SecretKeySpec;import java.nio.charset.StandardCharsets;import java.util.List;
@Configuration @EnableWebSecurity
public class SecurityConfig{
@Bean SecurityFilterChain filterChain(HttpSecurity http,@Value("${app.cors.allowed-origin}") String origin)throws Exception{
 return http.csrf(c->c.disable()).cors(c->c.configurationSource(req->{var cfg=new CorsConfiguration();cfg.setAllowedOrigins(List.of(origin));cfg.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));cfg.setAllowedHeaders(List.of("*"));return cfg;}))
 .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
 .authorizeHttpRequests(a->a.requestMatchers("/api/auth/**","/actuator/health","/actuator/info","/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**","/","/index.html").permitAll()
 .requestMatchers(HttpMethod.GET,"/api/**").authenticated()
 .requestMatchers("/api/sales/**").hasAnyRole("ADMIN","CASHIER")
 .anyRequest().hasRole("ADMIN"))
 .oauth2ResourceServer(o->o.jwt(j->j.jwtAuthenticationConverter(converter()))).build();}
private JwtAuthenticationConverter converter(){var c=new JwtAuthenticationConverter();c.setJwtGrantedAuthoritiesConverter(jwt->{String r=jwt.getClaimAsString("role");return r==null?List.of():List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_"+r));});return c;}
@Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
@Bean JwtEncoder jwtEncoder(@Value("${app.jwt.secret}") String secret){var key=new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),"HmacSHA256");return new NimbusJwtEncoder(new com.nimbusds.jose.jwk.source.ImmutableSecret<>(key));}
@Bean JwtDecoder jwtDecoder(@Value("${app.jwt.secret}") String secret){var key=new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),"HmacSHA256");return NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build();}
}
