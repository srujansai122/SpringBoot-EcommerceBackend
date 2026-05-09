package com.microservices.Ecommerce.dtos;

import com.microservices.Ecommerce.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    String Id;
    String firstName;
    String lastName;
    String email;
    String phone;
    UserRole role;
    AddressDTO address;
}
