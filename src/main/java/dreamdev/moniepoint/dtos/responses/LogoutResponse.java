package dreamdev.moniepoint.dtos.responses;

import lombok.Data;

@Data
public class LogoutResponse {
    private String email;
    private boolean isLoggedIn;
}
