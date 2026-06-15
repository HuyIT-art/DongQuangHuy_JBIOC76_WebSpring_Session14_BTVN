package hellospringboot.session14.controller;


import hellospringboot.session14.dto.LoginResponse;
import hellospringboot.session14.security.JwtProvider;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private JwtProvider jwtProvider;



    @PostMapping("/login")
    public LoginResponse login(
            @RequestParam String username,
            @RequestParam String password
    ){


        // giả lập kiểm tra login

        if(username.equals("admin")
                && password.equals("123")){


            String token =
                    jwtProvider.generateToken(
                            username,
                            "ADMIN"
                    );


            return new LoginResponse(
                    token,
                    "Bearer",
                    username
            );

        }


        throw new RuntimeException("Sai tài khoản");


    }

}