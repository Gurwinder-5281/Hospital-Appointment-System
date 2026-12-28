package com.hospital.app.controller;

import com.hospital.app.entity.Patient;
import com.hospital.app.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Patient register(@Valid @RequestBody Patient patient) { return service.create(patient); }
    @GetMapping public List<Patient> getAll() { return service.findAll(); }
    @GetMapping("/{id}") public Patient getById(@PathVariable Long id) { return service.findById(id); }
}
