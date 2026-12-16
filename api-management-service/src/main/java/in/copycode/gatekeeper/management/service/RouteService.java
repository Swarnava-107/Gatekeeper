package in.copycode.gatekeeper.management.service;

import in.copycode.gatekeeper.management.dto.requestDto.RouteRequest;
import in.copycode.gatekeeper.management.dto.responseDto.RouteResponse;
import in.copycode.gatekeeper.management.entity.ApiRoute;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import tools.jackson.databind.ObjectMapper;

@Service
public class RouteService {

    private final ApiRouteRepository apiRouteRepository;
    private final TenantContext tenantContext;
    private final ObjectMapper objectMapper;

    public RouteService(ApiRouteRepository apiRouteRepository,
                        TenantContext tenantContext,
                        ObjectMapper objectMapper){
        this.apiRouteRepository = apiRouteRepository;
        this.tenantContext = tenantContext;
        this.objectMapper = objectMapper;
    }

    // create route
    @Transactional
    public RouteResponse createRoute(RouteRequest routeRequest){

    }
}
