package hellospringboot.session14.service;


import hellospringboot.session14.dto.EmployeeCreateDTO;
import hellospringboot.session14.entity.Employee;
import hellospringboot.session14.repository.EmployeeRepository;

import org.springframework.stereotype.Service;



@Service
public class EmployeeService {


    private final EmployeeRepository repository;


    public EmployeeService(EmployeeRepository repository){

        this.repository = repository;

    }



    public Employee create(EmployeeCreateDTO dto){


        Employee employee = new Employee();


        employee.setFullName(
                dto.getFullName()
        );


        employee.setEmail(
                dto.getEmail()
        );


        employee.setDepartment(
                dto.getDepartment()
        );


        // sau này thay bằng link Cloudinary
        employee.setAvatarUrl(
                "avatar.jpg"
        );


        return repository.save(employee);

    }

}