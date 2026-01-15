package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.comment.CreateCommentDTO;
import fr.foodlyshare.foodlyshare.dto.comment.UpdateCommentDTO;
import fr.foodlyshare.foodlyshare.model.Comment;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface ICommentService {


    Comment createComment(Long recipeId, CreateCommentDTO createCommentDTO);

    List<Comment> getAllComments();

    Optional<Comment> getCommentById(Long id);

    List<Comment> getCommentByName(String name);

    Comment updateComment(Long id, Long recipeId, UpdateCommentDTO updateCommentDTO);

    Optional<Comment> deleteComment(Long id);
}
