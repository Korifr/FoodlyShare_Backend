package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.comment.CommentResponseDTO;
import fr.foodlyshare.foodlyshare.dto.comment.CreateCommentDTO;
import fr.foodlyshare.foodlyshare.dto.comment.UpdateCommentDTO;
import fr.foodlyshare.foodlyshare.model.Comment;
import fr.foodlyshare.foodlyshare.service.CommentService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/comment")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PostMapping("/create/{recipeId}") //OK
    public ResponseEntity<CommentResponseDTO> createComment (@PathVariable Long recipeId, @Valid @RequestBody CreateCommentDTO createCommentDTO) {
        Comment comment = commentService.createComment(recipeId, createCommentDTO);
        CommentResponseDTO response = CommentResponseDTO.fromComment(comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PutMapping("/update/{id}/{recipeId}")
    public ResponseEntity<CommentResponseDTO> updateComment (@PathVariable Long id, @PathVariable Long recipeId, @Valid @RequestBody UpdateCommentDTO updateCommentDTO) {
        Comment comment = commentService.updateComment(id, recipeId, updateCommentDTO);
        CommentResponseDTO response = CommentResponseDTO.fromComment(comment);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<CommentResponseDTO> findCommentById (@PathVariable Long id) {
        Comment comment = commentService.findCommentById(id);
        CommentResponseDTO response = CommentResponseDTO.fromComment(comment);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/all/recipe/{recipeId}")
    @Transactional //OK
    public ResponseEntity<List<CommentResponseDTO>> findCommentByRecipeId (@PathVariable Long recipeId) {
        List<Comment> comments = commentService.getAllCommentsByRecipe(recipeId);
        List<CommentResponseDTO> response = comments.stream()
            .map(CommentResponseDTO::fromComment)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/all/user/{userId}")
    @Transactional //OK
    public ResponseEntity<List<CommentResponseDTO>> findCommentByUserId (@PathVariable Long userId) {
        List<Comment> comments = commentService.getAllCommentsByUser(userId);
        List<CommentResponseDTO> response = comments.stream()
            .map(CommentResponseDTO::fromComment)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<List<CommentResponseDTO>> findCommentByName (@RequestParam String name) {
        List<Comment> comment = commentService.findCommentByName(name);
        List<CommentResponseDTO> response = comment.stream()
            .map(CommentResponseDTO::fromComment)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<CommentResponseDTO>> getAllCategories() {
        List<Comment> comment = commentService.getAllComments();
        List<CommentResponseDTO> response = comment.stream()
            .map(CommentResponseDTO::fromComment)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @Transactional
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteComment (@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.status(HttpStatus.OK).body("Comment deleted successfully");
    }

}
