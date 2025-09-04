package com.patience.app.dto;

import com.patience.app.validators.PatientValidationGroups;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
    @NotBlank(message="Please enter the name")
    @Size(max=100,message = "Name must not be exeeds 100 ")
    private String name;

    @NotBlank(groups = PatientValidationGroups.class, message="Please enter email ID")
    @Email(groups = PatientValidationGroups.class,message="Please enter valid Email ID")
    private String email;

    @NotBlank(message = "Please enter the Address")
    private String address;

    @NotBlank(message="Please enter the Date of Birth")
    private String dateOfBirth;

//    @NotBlank(message = "Please enter the Register Date")
    private String registeredDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }
}
