package in.ashokit.app.service;

import in.ashokit.app.entity.Employee;
import in.ashokit.app.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @CachePut(value = "employee", key = "#employee.empno")
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Cacheable(value = "employee", key = "#id", unless = "#result == null")
    public Employee findById(Integer id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Cacheable(value = "employees")
    public List<Employee> findAll() {
        return (List<Employee>) employeeRepository.findAll();
    }

    @CacheEvict(value = "employee", key = "#id")
    public void deleteById(Integer id) {
        employeeRepository.deleteById(id);
    }

    public Employee updateSal(Integer empno, Double newSal) {
        employeeRepository.updateSal(empno, newSal);
        return employeeRepository.findById(empno).orElse(null);
    }

}
