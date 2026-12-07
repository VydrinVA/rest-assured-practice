package ru.vydrin.work.issue.api.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record IssueDto(
        String id,
        String idReadable,
        String summary,
        String description
) {}