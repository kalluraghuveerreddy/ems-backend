package com.raghu.emsbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
//public class EmployeeDto extends HateoasLink{
public class EmployeeDto extends RepresentationModel<EmployeeDto> {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
