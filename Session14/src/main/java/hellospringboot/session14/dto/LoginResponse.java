package hellospringboot.session14.dto;


import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class LoginResponse {

    private String accessToken;

    private String type;

    private String username;

}