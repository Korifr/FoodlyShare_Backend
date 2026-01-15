package fr.foodlyshare.foodlyshare.dto.support;

import jakarta.validation.constraints.NotBlank;

public record BugReportDTO(
    @NotBlank String subject,
    @NotBlank String message
) {}
