package agrisathi_backend.controller;

import agrisathi_backend.common.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<String> health() {

        return new ApiResponse<>(
                true,
                "Application Running Successfully",
                "AgriSathi Backend 🚀"
        );
    }
}