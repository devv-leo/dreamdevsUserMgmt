package dreamdev.moniepoint;

import dreamdev.moniepoint.controllers.UserController;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;


@ContextConfiguration(classes = Main.class)
@AutoConfigureMockMvc
public class TestConfig {
}
