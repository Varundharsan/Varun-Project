package com.employee.management.dto;

import lombok.Data;
@Data
public class AddressDTO {
    private Long id;
    private String Street;
    private String City;
    private String State;
    private String Country;
    private String Zipcode;
}
