package com.dev.project.dev.project;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;
import com.dev.project.dev.project.IssueDTO;
import com.dev.project.dev.project.IssueStatus;
import com.dev.project.dev.project.IssueType;
import com.dev.project.dev.project.IssueService;
import com.dev.project.dev.project.Sprint;


@RestController
@RequestMapping("api/issues")
@RequiredArgsConstructor


public class IssueController {

    @Autowired
    private IssueService issueService;
    private Long id;

    @PostMapping("create")
    public ResponseEntity<IssueDTO> create(@RequestBody IssueDTO dto) {
        IssueDTO created = issueService.createIssue(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<IssueDTO> getByIssueId(@PathVariable Long id) {
        return ResponseEntity.ok(issueService.getById(id));
    }

    @GetMapping("assignee/{assignedEmail}")
    public ResponseEntity<List<IssueDTO>> getByAssignedEmail(@PathVariable String assignedEmail) {
        return ResponseEntity.ok(issueService.getByAssignedEmail(assignedEmail));
    }

    @PatchMapping("{id}/status")
    public ResponseEntity<IssueDTO> updateStatus(@PathVariable Long id,
                                                 @RequestParam IssueStatus issueStatus,
                                                 @RequestHeader(value = "X-UserEmail", required = false) String user) {
        return ResponseEntity.ok(issueService.updateStatus(id, issueStatus, user));
    }

    @PostMapping("{id}/comments")
    public ResponseEntity<IssueComments> addComments(@PathVariable Long id,
                                                     @RequestBody Map<String, String> body,
                                                     @RequestHeader(value = "X-UserEmail", required = false) String user) {
        String commentBody = body.get("body");
        String author = user != null ? user : body.getOrDefault("authorEmail", "user@gmail.com");
        return ResponseEntity.ok(issueService.addComment(id, author, commentBody));
    }

    @PostMapping("sprints")
    public ResponseEntity<Sprint> createSprint(@RequestBody Sprint sprint) {
        return ResponseEntity.ok(issueService.createSprint(sprint));
    }

    @GetMapping("search")
    public ResponseEntity<List<IssueDTO>> search(@RequestParam Map<String, String> allRequestParam) {
        return ResponseEntity.ok(issueService.search(allRequestParam));
    }
}

