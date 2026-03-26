package dreamdev.moniepoint.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

/**
 * This class allows for uniform responses to be sent back to the client*/
@Data
@AllArgsConstructor
public class ApiResponse {
  private boolean success;
  private Object data;
}
