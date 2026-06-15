package com.employee.management.dto;

import com.employee.management.model.UserRole;
import lombok.Data;

@Data
public class StudentRequest {
    private Long id;
    private String FirstName;
    private String LastName;
    private String Phone;
    private String Email;
    private UserRole userRole = UserRole.STUDENT;
    private AddressDTO address;
}
