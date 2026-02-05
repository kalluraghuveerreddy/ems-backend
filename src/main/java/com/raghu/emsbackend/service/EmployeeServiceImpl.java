package com.raghu.emsbackend.service;

import com.raghu.emsbackend.customannotations.MyCustomAnnotation;
import com.raghu.emsbackend.dto.EmployeeDto;
import com.raghu.emsbackend.entity.Employee;
import com.raghu.emsbackend.exception.EmployeeNotFoundException;
import com.raghu.emsbackend.mapper.EmployeeMapper;
import com.raghu.emsbackend.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        Employee saveEemployee = employeeRepository.save(EmployeeMapper.mapToEmployee(employeeDto));
        return EmployeeMapper.mapToEmployeeDto(saveEemployee);
    }

    @Override
    public EmployeeDto findEmployeeById(Long id) {
        Employee employeeExist = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found for ID : " + id));
        return EmployeeMapper.mapToEmployeeDto(employeeExist);
    }

    @Override
    @Transactional
    @MyCustomAnnotation(name = "findAllEmployees")
    public List<EmployeeDto> findAllEmployees() {
        //System.out.println("Inside findAllEmployees: " + Thread.currentThread().getName());
        TransactionStatus transactionStatus = TransactionAspectSupport.currentTransactionStatus();
        //System.out.println("transactionStatus: " + transactionStatus.getTransactionName());
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::mapToEmployeeDto)
                .toList();
    }

    @Override
    public EmployeeDto updateEmployee(EmployeeDto employeeDto, Long id) {
        //check employee exist or not
        Employee employeeExist = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found for ID : " + id));
        employeeExist.setFirstName(employeeDto.getFirstName());
        employeeExist.setLastName(employeeDto.getLastName());
        employeeExist.setEmail(employeeDto.getEmail());

        //update the employee
        Employee updatedEmployee = employeeRepository.save(employeeExist);

        return EmployeeMapper.mapToEmployeeDto(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        //check employee exist or not
        Employee employeeExist = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found for ID : " + id));

        //delete employee
        employeeRepository.delete(employeeExist);
    }

    @Override
    @Async
    public void testAsyncMethod() {
        System.out.println("Inside Service testAsyncMethod: " + Thread.currentThread().getName());
    }
}
