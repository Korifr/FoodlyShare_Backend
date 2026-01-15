package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.ITagService;
import fr.foodlyshare.foodlyshare.dto.tag.CreateTagDTO;
import fr.foodlyshare.foodlyshare.dto.tag.UpdateTagDTO;
import fr.foodlyshare.foodlyshare.exception.category.CategoryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.tag.TagNotFoundException;
import fr.foodlyshare.foodlyshare.exception.tag.TagValidationException;
import fr.foodlyshare.foodlyshare.model.Tag;
import fr.foodlyshare.foodlyshare.repository.TagRepository;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TagService implements ITagService {

    private final RecipeRepository recipeRepository;
    private final TagRepository tagRepository;

    public TagService(RecipeRepository recipeRepository, TagRepository tagRepository) {
        this.recipeRepository = recipeRepository;
        this.tagRepository = tagRepository;
    }

    @Override
    public Tag createTag(CreateTagDTO createTagDTO) {

        tagRepository.findByName(createTagDTO.name())
            .ifPresent(tag -> {
                throw new TagValidationException("Tag déjà créée");
            });

        Tag tag = new Tag()
            .setName(createTagDTO.name());

        return tagRepository.save(tag);
    } //OK

    @Override
    public Tag updateTag(Long id, UpdateTagDTO updateTagDTO) {

        Tag existingTag = tagRepository.findById(id).orElseThrow(() -> new TagNotFoundException("Tag not found"));

        if (updateTagDTO.name() != null && !updateTagDTO.name().equals(existingTag.getName())) existingTag.setName(updateTagDTO.name() != null ? updateTagDTO.name() : existingTag.getName());


        return tagRepository.save(existingTag);
    } //OK

    @Override
    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    } //OK


    @Override
    public Optional<Tag> getTagById(Long id) {

        return tagRepository.findById(id);
    } //OK


    public Tag findTagById(Long id) {
        return getTagById(id)
            .orElseThrow(() -> new TagNotFoundException("Tag non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public Optional<Tag> getTagByName(String name) {
        return tagRepository.findByName(name);
    }


    public Tag findTagByName(String name) {
        return getTagByName(name)
            .orElseThrow(() -> new CategoryNotFoundException("Tag non trouvé : " + name));
    }

    @Transactional
    @Override
    public Optional<Tag> deleteTag(Long id) {

        Tag existingTag = tagRepository.findById(id)
            .orElseThrow(() -> new TagNotFoundException("Tag not found"));

        tagRepository.delete(existingTag);

        return Optional.of(existingTag);
    } //OK

}
