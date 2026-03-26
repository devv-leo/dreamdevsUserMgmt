package dreamdev.moniepoint.controllers;

import dreamdev.moniepoint.data.repositories.UserRepository;
import dreamdev.moniepoint.dtos.requests.UserRegistrationRequest;
import dreamdev.moniepoint.dtos.responses.ApiResponse;
import dreamdev.moniepoint.dtos.responses.UserRegistrationResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.servlet.client.RestTestClient;
import tools.jackson.databind.ObjectMapper;

/**
 * Test class for {@link UserController}.
 * <p>
 * This class tests the `register` method in the `UserController` class, ensuring
 * that it behaves correctly for different scenarios, such as successful registration and
 * failure due to exceptions.
 * test source: <a href="https://spring.io/guides/gs/testing-web">...</a>
 */

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class UserControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    @DisplayName("Test successful user registration")
    void testRegisterSuccess() {
        UserRegistrationRequest request = new UserRegistrationRequest();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setEmail("john.doe@example.com");
        request.setPassword("Password123!");


        UserRegistrationResponse userRegistrationResponse = new UserRegistrationResponse();
        userRegistrationResponse.setLoggedIn(false);
        userRegistrationResponse.setEmail("john.doe@example.com");

        ApiResponse response = new ApiResponse(true, userRegistrationResponse);


        restTestClient.post()
                .uri("http://localhost:%d/user".formatted(port))
                .body(request)
                .exchange()
                .expectStatus()
                .isCreated()
                .expectBody()
                .json(objectMapper.writeValueAsString(response));
    }

}