package com.nextrack.dto;

import com.nextrack.enums.IssueStatus;
import jakarta.validation.constraints.NotNull;

public record StatusUpdateRequest(@NotNull IssueStatus status) {}
