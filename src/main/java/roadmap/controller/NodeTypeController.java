package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.model.Node;
import roadmap.model.NodeType;
import roadmap.repository.NodeTypeRepository;
import java.util.List;

@RestController
@RequestMapping("/api/node-types")
@CrossOrigin(origins = "*")
public class NodeTypeController {

    private final NodeTypeRepository nodeTypeRepository = new NodeTypeRepository();

    @GetMapping
    public List<NodeType> getAllNodeTypes() {
        return nodeTypeRepository.getAllNodeType();
    }
}