package fr.foodlyshare.foodlyshare.dto.comment;

import fr.foodlyshare.foodlyshare.dto.user.UserCommentDTO;
import fr.foodlyshare.foodlyshare.dto.user.UserResponseDTO;
import fr.foodlyshare.foodlyshare.model.*;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

public record CommentResponseDTO(

    Long id,
    String name,
    String content,
    LocalDateTime createdAt,
    String recipe,
    UserCommentDTO user

) {
    public static CommentResponseDTO fromComment(Comment comment) {
        return new CommentResponseDTO(
            comment.getId(),
            comment.getName(),
            comment.getContent(),
            comment.getCreatedAt(),
            comment.getRecipe().getName(),
            new UserCommentDTO(
                comment.getUser().getId(),
                comment.getUser().getUsername(),
                comment.getUser().getCloudPathPhoto()
            )
        );
    }
}
