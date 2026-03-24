package stepDefinition;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"stepDefinition", "Pages","applicationManager"})
public class TestConfig {
}