package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.tag.CreateTagDTO;
import fr.foodlyshare.foodlyshare.dto.tag.TagResponseDTO;
import fr.foodlyshare.foodlyshare.dto.tag.UpdateTagDTO;
import fr.foodlyshare.foodlyshare.model.Tag;
import fr.foodlyshare.foodlyshare.service.TagService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/tag")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PostMapping("/create") //OK
    public ResponseEntity<TagResponseDTO> createTag (@Valid @RequestBody CreateTagDTO createTagDTO) {
        Tag tag = tagService.createTag(createTagDTO);
        TagResponseDTO response = TagResponseDTO.fromTag(tag);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PutMapping("/update/{id}")
    public ResponseEntity<TagResponseDTO> updateTag (@PathVariable Long id, @Valid @RequestBody UpdateTagDTO updateTagDTO) {
        Tag tag = tagService.updateTag(id, updateTagDTO);
        TagResponseDTO response = TagResponseDTO.fromTag(tag);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<TagResponseDTO> findTagById (@PathVariable Long id) {
        Tag tag = tagService.findTagById(id);
        TagResponseDTO response = TagResponseDTO.fromTag(tag);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<TagResponseDTO> findTagByName (@RequestParam String name) {
        Tag tag = tagService.findTagByName(name);
        TagResponseDTO response = TagResponseDTO.fromTag(tag);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<TagResponseDTO>> getAllTag() {
        List<Tag> categories = tagService.getAllTags();
        List<TagResponseDTO> response = categories.stream()
            .map(TagResponseDTO::fromTag)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletetag (@PathVariable Long id) {
        tagService.deleteTag(id);
        return ResponseEntity.status(HttpStatus.OK).body("Tag deleted successfully");
    }

}
