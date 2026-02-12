package com.usman.prod_ready_features.prod_ready_features.dto;

import com.usman.prod_ready_features.prod_ready_features.entities.enums.Role;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Setter
@Getter
public class SignUpDto {
    private String email;
    private String password;
    private String name;
    private Set<Role> roles;
}
