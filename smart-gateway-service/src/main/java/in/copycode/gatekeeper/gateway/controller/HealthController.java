package in.copycode.gatekeeper.gateway.controller;

import in.copycode.gatekeeper.gateway.dto.responseDto.HealthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
@RequiredArgsConstructor
public class HealthController {

    @Value("${info.app.name}")
    private String serviceName;

    @Value("${info.app.description}")
    private String serviceDescription;

//    public HealthController(@Value("${info.app.name}") String serviceName,
//                            @Value("${info.app.description}") String serviceDescription) {
//        this.serviceName = serviceName;
//        this.serviceDescription = serviceDescription;
//    }

    @GetMapping
    public ResponseEntity<HealthResponse> health() {
        return ResponseEntity.ok(new HealthResponse(serviceName, serviceDescription, "UP"));
    }
}
