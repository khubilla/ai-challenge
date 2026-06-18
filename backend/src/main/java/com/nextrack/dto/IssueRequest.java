package com.nextrack.dto;

import com.nextrack.enums.IssueType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record IssueRequest(
    @NotBlank String title,
    String description,
    @NotNull IssueType type,
    Long assigneeId
) {}
