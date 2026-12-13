package in.copycode.gatekeeper.management.dto.requestDto;

import in.copycode.gatekeeper.management.entity.OrganizationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrganizationStatusRequest {

    @NotNull
    private OrganizationStatus organizationStatus;
}
