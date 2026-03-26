package dreamdev.moniepoint.dtos.responses;

import lombok.Data;

@Data
public class UserRegistrationResponse {
    private String email;
    private boolean isLoggedIn;

}
