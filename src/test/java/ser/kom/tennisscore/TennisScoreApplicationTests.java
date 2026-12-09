package ser.kom.tennisscore;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import static org.junit.jupiter.api.Assertions.assertTrue;

class TennisScoreApplicationTests {

    @Test
    void contextLoads() {
        try (ConfigurableApplicationContext context = SpringApplication.run(TennisScoreApplication.class,
                "--spring.main.web-application-type=none",
                "--spring.autoconfigure.exclude=org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration")) {
            assertTrue(context.isActive());
        }
    }

}
