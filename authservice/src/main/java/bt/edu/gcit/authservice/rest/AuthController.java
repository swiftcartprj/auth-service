package bt.edu.gcit.authservice.rest;

import bt.edu.gcit.authservice.entity.User;      // <--- UPDATE THIS
import bt.edu.gcit.authservice.service.AuthService; // <--- UPDATE THIS
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register/customer")
    public ResponseEntity<String> registerCustomer(@RequestBody User user) {
        authService.registerCustomer(user);
        return ResponseEntity.ok("Customer registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        return authService.authenticate(credentials.get("email"), credentials.get("password"))
                .map(user -> ResponseEntity.ok((Object) Map.of(
                    "message", "Login successful",
                    "role", user.getRole()
                )))
                .orElse(ResponseEntity.status(401).body("Invalid credentials"));
    }
}