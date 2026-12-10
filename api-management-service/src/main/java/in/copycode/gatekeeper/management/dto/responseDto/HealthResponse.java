package in.copycode.gatekeeper.management.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HealthResponse {
    private String serviceName;
    private String serviceDescription;
    private String status;


    // hello hiiiii
}
