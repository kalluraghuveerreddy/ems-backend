package com.raghu.emsbackend.service;

import com.raghu.emsbackend.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {

   EmployeeDto  saveEmployee(EmployeeDto employeeDto);
   EmployeeDto findEmployeeById(Long id);
   List<EmployeeDto> findAllEmployees();
   EmployeeDto updateEmployee(EmployeeDto employeeDto, Long id);
   void deleteEmployee(Long id);
   void testAsyncMethod();

}
