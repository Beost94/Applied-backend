package com.example.applied.jobad.modules.auth;


import com.example.applied.jobad.modules.auth.DTOS.LoginRequest;
import com.example.applied.jobad.modules.auth.DTOS.LoginResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        String accessToken = authService.login(
                request.email(),
                request.password()
        );

        return ResponseEntity.ok(new LoginResponse(accessToken));
    }
}