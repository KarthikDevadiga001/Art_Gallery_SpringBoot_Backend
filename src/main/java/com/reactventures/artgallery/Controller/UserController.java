package com.reactventures.artgallery.Controller;

import com.reactventures.artgallery.models.User;
import com.reactventures.artgallery.service.JWTservice;
import com.reactventures.artgallery.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.token.TokenService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin("http://localhost:5173")
public class UserController {
    @Autowired
    UserService userservice;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JWTservice jwt;

    @PostMapping("register")
    public User register(@RequestBody User user) {

        return userservice.save(user);
    }

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody User user) {

        System.out.println("Received user: " + user);
        System.out.println("Username: " + user.getUsername());
        System.out.println("Password: " + user.getPassword());
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
            );
            System.out.println("Authentication successful: " + authentication.isAuthenticated());

            String jwtToken=null;
            if (authentication.isAuthenticated()) {
                jwtToken= jwt.generateToken(user.getUsername());
            }

            Map<String, Object> responseBody = new HashMap<>();
            responseBody.put("username", user.getUsername());
            responseBody.put("email", user.getEmail());
            responseBody.put("role", user.getRole());

            if(jwtToken!=null){
                ResponseCookie cookie = ResponseCookie.from("jwt", jwtToken)
                        .httpOnly(true)
                        .path("/")
                        .maxAge(30 * 60) // 30 minutes
                        .build();
                return ResponseEntity.ok()
                        .header(HttpHeaders.SET_COOKIE, cookie.toString())
                        .body(responseBody);
            }else{
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }


        } catch (Exception e) {
            System.out.println("Authentication failed: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Authentication failed");
        }


    }
    @GetMapping("validate")
    public ResponseEntity<?> validateUser(@CookieValue(name = "jwt", required = false) String jwtToken) {
        if (jwtToken == null || jwtToken.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No token found");
        }

        if (jwt.isValidToken(jwtToken)) {
            String userName = jwt.getUserNameFromToken(jwtToken);

            return ResponseEntity.ok(Map.of("username", userName));

        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

    }

    @PostMapping("logout")
    public ResponseEntity<?> logout(@CookieValue(name = "jwt", required = false) String jwtToken) {

        ResponseCookie cookie = ResponseCookie.from("jwt", "")
                .httpOnly(true)
                .path("/")
                .maxAge(0) // Expire immediately
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Logout successful");
    }
}
