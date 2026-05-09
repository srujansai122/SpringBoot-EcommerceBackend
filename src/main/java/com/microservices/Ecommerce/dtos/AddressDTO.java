package com.microservices.Ecommerce.dtos;

import lombok.Data;

@Data
public class AddressDTO{
    String street;
    String country;
    String state;
    String city;
    String pincode;
}

