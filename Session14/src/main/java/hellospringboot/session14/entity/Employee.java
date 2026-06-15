package hellospringboot.session14.entity;


import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Employee {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String fullName;


    private String email;


    private String department;


    private String avatarUrl;


}