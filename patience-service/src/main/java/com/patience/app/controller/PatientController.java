package com.patience.app.controller;

import com.patience.app.dto.PatientRequestDTO;
import com.patience.app.service.PatientService;
import com.patience.app.dto.PatientResponseDTO;
import com.patience.app.validators.PatientValidationGroups;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("patient")
@Tag(name="Patient",description = "APIs for managing patient service")
public class PatientController {

  private final  PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    @Operation(summary = "Get All Patient List")
    public ResponseEntity<List<PatientResponseDTO>> getAllPatientList(){
        List<PatientResponseDTO> patientResponseDTOList = patientService.getAllPatientList();
        System.out.println(patientResponseDTOList);
        return ResponseEntity.ok().body(patientResponseDTOList);
    }
    @PostMapping
    @Operation(summary = "Save the New Patient")
    public ResponseEntity<PatientResponseDTO> savePatient(@Validated({Default.class, PatientValidationGroups.class}) @RequestBody PatientRequestDTO patientRequestDTO){
        PatientResponseDTO  patientResponseDTO = patientService.savePatient(patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);
    }
    @PutMapping("{id}")
    @Operation(summary = "Edit the Existing Patient")
    public ResponseEntity<PatientResponseDTO>updatePatient(@PathVariable UUID id,@Validated({Default.class}) @RequestBody PatientRequestDTO patientRequestDTO){
        PatientResponseDTO patientResponseDTO = patientService.updatePatient(id,patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id){
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
