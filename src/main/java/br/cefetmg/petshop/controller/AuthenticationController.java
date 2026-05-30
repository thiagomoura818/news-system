package br.cefetmg.petshop.controller;

import br.cefetmg.petshop.dto.LoginRequest;
import br.cefetmg.petshop.dto.LoginResponse;
import br.cefetmg.petshop.dto.RegisterRequest;
import br.cefetmg.petshop.model.security.Usuario;
import br.cefetmg.petshop.service.AuthorizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationManager authenticationManager;
    private final AuthorizationService authorizationService;

    @PostMapping(value = "/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest data) {
        LoginResponse loginResponse = authorizationService.login(data, authenticationManager);
        return ResponseEntity.ok().body(loginResponse);
    }

    @PostMapping(value = "/register", consumes = {"application/json"})
    public ResponseEntity<Usuario> register(@RequestBody @Valid RegisterRequest data) {
        Usuario usuario = authorizationService.register(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

}
