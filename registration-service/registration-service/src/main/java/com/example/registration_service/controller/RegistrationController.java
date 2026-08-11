package com.example.registration_service.controller;

import com.example.registration_service.DTO.RegistrationRequestDTO;
import com.example.registration_service.entity.Registration;
import com.example.registration_service.service.RegistrationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/registrations")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    // =========================
    // ĐĂNG KÝ HỌC PHẦN
    // =========================
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Registration register(
            @Valid @RequestBody RegistrationRequestDTO dto
    ) {
        return registrationService.register(dto);
    }

    // =========================
    // HỦY ĐĂNG KÝ
    // =========================
    @DeleteMapping("/{id}")
    public void cancel(@PathVariable Long id) {
        registrationService.cancel(id);
    }
}