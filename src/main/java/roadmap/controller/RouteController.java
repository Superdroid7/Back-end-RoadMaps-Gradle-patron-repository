package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.model.Route;
import roadmap.repository.RouteRepository; // Importamos al NPC
import java.util.List;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin(origins = "*")
public class RouteController {

    private final RouteRepository routeRepository = new RouteRepository();

    @GetMapping
    public List<Route> getRoutes() {
        return routeRepository.getAllRoutes();
    }

    @PostMapping
    public Route createRoute(@RequestBody Route route) {
        return routeRepository.saveRoute(route);
    }
}