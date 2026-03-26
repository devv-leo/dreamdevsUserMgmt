package dreamdev.moniepoint.dtos.responses;

import lombok.Data;

@Data
public class LoginResponse {
    private String email;
    private boolean isLoggedIn;
}
