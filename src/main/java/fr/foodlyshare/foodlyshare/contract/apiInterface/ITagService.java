package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.tag.CreateTagDTO;
import fr.foodlyshare.foodlyshare.dto.tag.UpdateTagDTO;
import fr.foodlyshare.foodlyshare.model.Tag;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface ITagService {


    Tag createTag(CreateTagDTO createTagDTO);

    List<Tag> getAllTags();

    Optional<Tag> getTagById(Long id);

    Optional<Tag> getTagByName(String name);

    Tag updateTag(Long id, UpdateTagDTO updateTagDTO);

    Optional<Tag> deleteTag(Long id);
}
