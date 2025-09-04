package com.patience.app.service;

import com.patience.app.dto.PatientRequestDTO;
import com.patience.app.dto.PatientResponseDTO;
import com.patience.app.exception.EmailAlreadyExistsException;
import com.patience.app.exception.PatienNotFoundException;
import com.patience.app.mapper.PatientMapper;
import com.patience.app.model.Patient;
import com.patience.app.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getAllPatientList(){
        List<Patient> patientList = patientRepository.findAll();
        return patientList.stream().map(PatientMapper::toDto).toList();
    }

    public PatientResponseDTO savePatient(PatientRequestDTO patientRequestDTO){
        System.out.println((patientRepository.existsByEmail(patientRequestDTO.getEmail())));
        if(patientRepository.existsByEmail(patientRequestDTO.getEmail()))
            throw new EmailAlreadyExistsException("Entered Email ID is Already Exists");
        Patient patient = patientRepository.save(PatientMapper.toModel(patientRequestDTO));
        return PatientMapper.toDto(patient);
    }

    public PatientResponseDTO updatePatient(UUID uuid, PatientRequestDTO patientRequestDTO){
        Patient patient=patientRepository.findById(uuid).orElseThrow(()->new PatienNotFoundException("Patient is Not Found for this ID"+uuid));
        patient.setName(patientRequestDTO.getName());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patientRepository.save(patient);
        return PatientMapper.toDto(patient);
    }

    public void deletePatient(UUID uuid){
        patientRepository.deleteById(uuid);
    }
}
