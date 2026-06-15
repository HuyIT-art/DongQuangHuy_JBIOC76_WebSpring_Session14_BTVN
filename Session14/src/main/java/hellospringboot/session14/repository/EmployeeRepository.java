package hellospringboot.session14.repository;


import hellospringboot.session14.entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository
        extends JpaRepository<Employee,Long> {


}