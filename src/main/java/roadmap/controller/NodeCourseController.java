package roadmap.controller;

import org.springframework.web.bind.annotation.*;
import roadmap.config.DatabaseConnection;
import roadmap.model.Node;
import roadmap.model.NodeCourse;
import roadmap.model.NodeType;
import roadmap.repository.NodeCourseRepository;
import roadmap.repository.NodeTypeRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/nodecourses")
@CrossOrigin(origins = "*")
public class NodeCourseController {

    private final NodeCourseRepository nodeCourseRepository = new NodeCourseRepository();

    @GetMapping
    public List<NodeCourse> getAllNodeCourses() {
        return nodeCourseRepository.getAllNodeCourses();
    }

    @PostMapping
    public NodeCourse createNodeCourse(@RequestBody NodeCourse nodeCourse) {
        return nodeCourseRepository.saveNodeCourse(nodeCourse);
    }
}
