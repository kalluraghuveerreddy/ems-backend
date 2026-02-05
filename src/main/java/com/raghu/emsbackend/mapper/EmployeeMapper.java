package com.raghu.emsbackend.mapper;

import com.raghu.emsbackend.dto.EmployeeDto;
import com.raghu.emsbackend.entity.Employee;

public class EmployeeMapper {

    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        if (employeeDto == null) {
            return null;
        }
        Employee employeeEntity = new Employee();
        employeeEntity.setId(employeeDto.getId());
        employeeEntity.setFirstName(employeeDto.getFirstName());
        employeeEntity.setEmail(employeeDto.getEmail());
        employeeEntity.setLastName(employeeDto.getLastName());
        return employeeEntity;
    }

    public static EmployeeDto mapToEmployeeDto(Employee employee) {
        if (employee == null) {
            return null;
        }
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setId(employee.getId());
        employeeDto.setFirstName(employee.getFirstName());
        employeeDto.setEmail(employee.getEmail());
        employeeDto.setLastName(employee.getLastName());
        return employeeDto;
    }

}