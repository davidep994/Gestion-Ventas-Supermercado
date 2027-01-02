package com.davidepinna.marketops.auth;
import com.davidepinna.marketops.common.ApiException;import jakarta.validation.*;import jakarta.validation.constraints.*;
import org.springframework.http.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.security.oauth2.jwt.*;import org.springframework.web.bind.annotation.*;
import java.time.Instant;import java.time.temporal.ChronoUnit;
@RestController @RequestMapping("/api/auth")
public class AuthController{
private final AppUserRepository users;private final PasswordEncoder encoder;private final JwtEncoder jwt;
public AuthController(AppUserRepository u,PasswordEncoder e,JwtEncoder j){users=u;encoder=e;jwt=j;}
public record RegisterRequest(@Email @NotBlank String email,@Size(min=8,max=72) String password){}
public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
public record AuthResponse(String token,String email,String role){}
@PostMapping("/register") ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest r){
 if(users.existsByEmailIgnoreCase(r.email())) throw ApiException.conflict("EMAIL_ALREADY_REGISTERED","Email already registered");
 var u=users.save(new AppUser(r.email().toLowerCase(),encoder.encode(r.password()),"ADMIN"));return ResponseEntity.status(201).body(response(u));}
@PostMapping("/login") AuthResponse login(@Valid @RequestBody LoginRequest r){
 var u=users.findByEmailIgnoreCase(r.email()).filter(x->encoder.matches(r.password(),x.getPasswordHash()))
 .orElseThrow(()->ApiException.badRequest("INVALID_CREDENTIALS","Invalid email or password"));return response(u);}
private AuthResponse response(AppUser u){var claims=JwtClaimsSet.builder().issuer("marketops").issuedAt(Instant.now()).expiresAt(Instant.now().plus(12,ChronoUnit.HOURS)).subject(u.getEmail()).claim("userId",u.getId()).claim("role",u.getRole()).build();
 String token=jwt.encode(JwtEncoderParameters.from(JwsHeader.with(org.springframework.security.oauth2.jose.jws.MacAlgorithm.HS256).build(),claims)).getTokenValue();return new AuthResponse(token,u.getEmail(),u.getRole());}
}
