package fr.foodlyshare.foodlyshare.dto.comment;

import fr.foodlyshare.foodlyshare.constant.entities.CommentConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCommentDTO(

    @Size(min = CommentConstant.NAME_MIN_LENGTH, max = CommentConstant.NAME_MAX_LENGTH, message = CommentConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = CommentConstant.NAME_NOT_BLANK_MESSAGE)
    String name,

    @Size(min = CommentConstant.CONTENT_MIN_LENGTH, max = CommentConstant.CONTENT_MAX_LENGTH, message = CommentConstant.CONTENT_SIZE_MESSAGE)
    @NotBlank(message = CommentConstant.CONTENT_NOT_BLANK_MESSAGE)
    String content,

    Long userId
) {}
