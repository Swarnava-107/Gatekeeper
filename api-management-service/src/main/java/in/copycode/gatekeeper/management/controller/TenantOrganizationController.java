package in.copycode.gatekeeper.management.controller;

import in.copycode.gatekeeper.management.dto.requestDto.TenantAdminRequest;
import in.copycode.gatekeeper.management.dto.requestDto.TenantOrganizationRequest;
import in.copycode.gatekeeper.management.dto.responseDto.OrganizationResponse;
import in.copycode.gatekeeper.management.dto.responseDto.TenantAdminResponse;
import in.copycode.gatekeeper.management.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenant/organization")
public class TenantOrganizationController {

    private final OrganizationService organizationService;

    public TenantOrganizationController(OrganizationService organizationService){
        this.organizationService = organizationService;
    }

    // operations on tenant's endpoints
    // get own organization
    @GetMapping
    public ResponseEntity<OrganizationResponse> getOwnOrganization(){
        return ResponseEntity.ok(organizationService.getOwnOrganization());
    }

    // update organization name
    @PutMapping
    public ResponseEntity<OrganizationResponse> updateOwnOrganization(
            @Valid @RequestBody TenantOrganizationRequest request) {
        return ResponseEntity.ok(organizationService.updateOwnOrganization(request));
    }
}
