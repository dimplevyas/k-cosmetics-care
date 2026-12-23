package k_cosmetics_care;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from K-Cosmetics Care";
    }

    @GetMapping("/products")
    public String products() {
        return "Products from K-Cosmetics Care";
    }
}
