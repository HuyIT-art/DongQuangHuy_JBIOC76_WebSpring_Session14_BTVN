package hellospringboot.session14.controller;


import hellospringboot.session14.dto.EmployeeCreateDTO;
import hellospringboot.session14.entity.Employee;
import hellospringboot.session14.service.EmployeeService;


import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {



    private final EmployeeService service;


    public EmployeeController(
            EmployeeService service
    ){

        this.service = service;

    }



    @PostMapping
    public ResponseEntity<Employee> create(

            @ModelAttribute EmployeeCreateDTO dto

    ){


        return ResponseEntity.ok(
                service.create(dto)
        );


    }

}