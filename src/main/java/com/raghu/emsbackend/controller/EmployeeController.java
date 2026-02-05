package com.raghu.emsbackend.controller;

import com.raghu.emsbackend.dto.EmployeeDto;
import com.raghu.emsbackend.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/employees")
@AllArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/create")
    public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto response = employeeService.saveEmployee(employeeDto);
        Link link= WebMvcLinkBuilder.linkTo(EmployeeController.class)
                .slash("/read")
                .slash(response.getId())
                .withRel("read")
                .withType("GET");
        response.add(link);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/read/{empId}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long empId) {
        EmployeeDto employeeDto = employeeService.findEmployeeById(empId);
        return ResponseEntity.status(HttpStatus.OK).body(employeeDto);
    }
    @GetMapping("/readAll")
    public ResponseEntity<List<EmployeeDto>> findAllEmployees() {
        List<EmployeeDto> allEmployees = employeeService.findAllEmployees();
        System.out.println(allEmployees);
        return ResponseEntity.status(HttpStatus.OK).body(allEmployees);
    }
    @PutMapping("/update/{empId}")
    public ResponseEntity<EmployeeDto> updateEmployee(@RequestBody EmployeeDto employeeDto, @PathVariable Long empId) {

        EmployeeDto updatedEmployeeDto = employeeService.updateEmployee(employeeDto, empId);
        return ResponseEntity.status(HttpStatus.OK).body(updatedEmployeeDto);
    }
    @DeleteMapping("/delete/{empId}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long empId) {
        employeeService.deleteEmployee(empId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
    @GetMapping("/testAsync")
    public ResponseEntity<Void> testAsyncMethod() {
        System.out.println("Inside testAsyncMethod: " + Thread.currentThread().getName());
        employeeService.testAsyncMethod();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
