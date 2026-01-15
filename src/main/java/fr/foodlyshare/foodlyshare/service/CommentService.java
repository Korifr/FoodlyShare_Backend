package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.ICommentService;
import fr.foodlyshare.foodlyshare.dto.comment.CreateCommentDTO;
import fr.foodlyshare.foodlyshare.dto.comment.UpdateCommentDTO;
import fr.foodlyshare.foodlyshare.exception.comment.CommentNotFoundException;
import fr.foodlyshare.foodlyshare.exception.comment.CommentValidationException;
import fr.foodlyshare.foodlyshare.exception.recipe.RecipeNotFoundException;
import fr.foodlyshare.foodlyshare.exception.user.UserNotFoundException;
import fr.foodlyshare.foodlyshare.model.Comment;
import fr.foodlyshare.foodlyshare.model.Recipe;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.repository.CommentRepository;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import fr.foodlyshare.foodlyshare.repository.UserRepository;
import fr.foodlyshare.foodlyshare.service.security.AuthenticationService;
import jakarta.transaction.Transactional;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CommentService implements ICommentService {

    private final RecipeRepository recipeRepository;
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    public CommentService(RecipeRepository recipeRepository, CommentRepository commentRepository, UserRepository userRepository) {
        this.recipeRepository = recipeRepository;
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Comment createComment(Long recipeId, CreateCommentDTO createCommentDTO) {

        // Récupérer l'utilisateur connecté
        String currentUsername = AuthenticationService.getCurrentUsername();

        // Récupérer l'utilisateur associé au userId fourni dans la requête
        User user = userRepository.findById(createCommentDTO.userId())
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Vérifier si l'utilisateur connecté correspond à celui de la requête
        if (!user.getUsername().equals(currentUsername)) {
            throw new AccessDeniedException("Vous ne pouvez créer de commentaires que pour votre propre compte.");
        }


        Comment comment = new Comment()
            .setName(createCommentDTO.name())
            .setContent(createCommentDTO.content())
            .setRecipe(recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found")))
            .setUser(user);

        return commentRepository.save(comment);
    } //OK

    @Override
    public Comment updateComment(Long id, Long recipeId, UpdateCommentDTO updateCommentDTO) {

        Comment existingComment = commentRepository.findById(id).orElseThrow(() -> new CommentNotFoundException("Comment not found"));

        Recipe existingRecipe = recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        if (!existingComment.getRecipe().getId().equals(existingRecipe.getId())) throw new CommentValidationException("Comment not found, recipe not found");

        // Récupérer l'utilisateur connecté
        String currentUsername = AuthenticationService.getCurrentUsername();

        // Récupérer l'utilisateur associé au userId fourni dans la requête
        User user = userRepository.findById(updateCommentDTO.userId())
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Vérifier si l'utilisateur connecté correspond à celui de la requête
        if (!user.getUsername().equals(currentUsername)) {
            throw new AccessDeniedException("Vous ne pouvez modifier de commentaires qui ne vous appartient pas.");
        }

        if (updateCommentDTO.name() != null && !updateCommentDTO.name().equals(existingComment.getName())) existingComment.setName(updateCommentDTO.name() != null ? updateCommentDTO.name() : existingComment.getName());

        if (updateCommentDTO.content() != null && !updateCommentDTO.content().equals(existingComment.getContent())) existingComment.setContent(updateCommentDTO.content() != null ? updateCommentDTO.content() : existingComment.getContent());

        return commentRepository.save(existingComment);
    } //OK

    @Override
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    } //OK


    public List<Comment> getAllCommentsByRecipe(Long recipeId) {
        List<Comment> comments = commentRepository.findAllByRecipeId(recipeId);

        if (comments.isEmpty()) {
            throw new CommentNotFoundException("Aucun commentaire trouvé pour la recette : " + recipeId);
        }

        return comments;
    }


    public List<Comment> getAllCommentsByUser(Long userId) {
        List<Comment> comments = commentRepository.findAllByUserId(userId);

        if (comments.isEmpty()) {
            throw new CommentNotFoundException("Aucun commentaire rencontré pour l'utilisateur : " + userId);
        }

        return comments;
    }


    @Override
    public Optional<Comment> getCommentById(Long id) {

        return commentRepository.findById(id);
    } //OK


    public Comment findCommentById(Long id) {
        return getCommentById(id)
            .orElseThrow(() -> new CommentNotFoundException("Commentaire non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public List<Comment> getCommentByName(String name) {
        return commentRepository.findByName(name);
    }


    public List<Comment> findCommentByName(String name) {
        List<Comment> comments = getCommentByName(name);

        if (comments.isEmpty()) {
            throw new CommentNotFoundException("Aucun commentaire trouvé pour le nom : " + name);
        }

        return comments;
    }

    @Transactional
    @Override
    public Optional<Comment> deleteComment(Long id) {

        Comment existingComment = commentRepository.findById(id)
            .orElseThrow(() -> new CommentNotFoundException("Comment not found"));

        // Récupérer l'utilisateur connecté
        String currentUsername = AuthenticationService.getCurrentUsername();

        // Récupérer l'utilisateur associé au userId fourni dans la requête
        User currentUser = userRepository.findByUsername(currentUsername)
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Vérifier la propriété du commentaire (ÉTAPE CRUCIALE MANQUANTE)
        if (!existingComment.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("Vous n'êtes pas l'auteur de ce commentaire");
        }

        commentRepository.delete(existingComment);

        return Optional.of(existingComment);
    } //OK
    //TODO FAIRE DELETE

}
