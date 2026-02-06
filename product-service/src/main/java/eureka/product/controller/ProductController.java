package eureka.product.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/products")
public class ProductController {

    @Value("${server.port}")
    private String serverPort;

    @GetMapping
    public String product() {
        return serverPort + " : products";
    }
}
