package in.copycode.gatekeeper.management.controller;

import in.copycode.gatekeeper.management.dto.requestDto.RouteRequest;
import in.copycode.gatekeeper.management.dto.responseDto.RouteResponse;
import in.copycode.gatekeeper.management.entity.ApiRoute;
import in.copycode.gatekeeper.management.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tenant")
public class TenantRouteController {

    private final RouteService routeService;

    public TenantRouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    // CRUD for routes
    //------------------

    // create route
    @PostMapping("/routes")
    public ResponseEntity<RouteResponse> createRoute(@Valid @RequestBody RouteRequest routeRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(routeService.createRoute(routeRequest));
    }

    // find route by id
    @GetMapping("/routes/{id}")
    public ResponseEntity<RouteResponse> findRouteById(@Valid @PathVariable Long id){
        return ResponseEntity.ok(routeService.findRouteById(id));
    }

    // find all route
    @GetMapping("/routes")
    public ResponseEntity<List<RouteResponse>> findAllRoute(){
        return ResponseEntity.ok(routeService.findAllForTenant());
    }

    // update route
    @PutMapping("/routes/{id}")
    public ResponseEntity<RouteResponse> update(@PathVariable Long id,
                                                @Valid @RequestBody RouteRequest request) {
        return ResponseEntity.ok(routeService.update(id, request));
    }

    // change route status
    @PatchMapping("/routes/{id}/status")
    public ResponseEntity<RouteResponse> changeStatus(@PathVariable Long id,
                                                      @Valid @RequestBody RouteStatusRequest request) {
        return ResponseEntity.ok(routeService.changeStatus(id, request));
    }

    // delete route
    @DeleteMapping("/routes/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        routeService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
