package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.model.Node;
import roadmap.repository.NodeRepository;
import java.util.List;

@RestController
@RequestMapping("/api/nodes")
@CrossOrigin(origins = "*")
public class NodeController {

    private final NodeRepository nodeRepository = new NodeRepository();

    @GetMapping
    public List<Node> getAllNodes() {
        return nodeRepository.getNodes();
    }

    @PostMapping
    public Node createNode(@RequestBody Node node) {

        if (node.getIdNodeType() == 0) {
            node.setIdNodeType(1);
        }

        return nodeRepository.createNode(node);
    }
}