package com.pm.patient_service.Controller;

import com.pm.patient_service.Service.PatientService;
import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.dto.Validation.CreatePatientValidationGroup;
import com.pm.patient_service.dto.Validation.UpdatePatientValidationGroup;
import com.pm.patient_service.mapper.PatientMapper;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
public class PatientController {
    private final PatientService patientService;
    public PatientController(PatientService patientService){
        this.patientService =patientService;
    }
    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getPatients(){
        return ResponseEntity.ok().body(patientService.getPatients());
    }
    @PostMapping
    public ResponseEntity<PatientResponseDTO> createPatient(@Validated(CreatePatientValidationGroup.class) @RequestBody PatientRequestDTO patientRequestDTO){
        return ResponseEntity.ok( ).body(patientService.createPatient(patientRequestDTO)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable UUID id,
            @Validated(UpdatePatientValidationGroup.class) @RequestBody PatientRequestDTO patientRequestDTO){
        return ResponseEntity.ok().body(patientService.updatePatient(id, patientRequestDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePatient(
            @PathVariable UUID id
    ){
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

}
