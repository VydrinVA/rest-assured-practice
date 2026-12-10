package ru.vydrin.work.youtrack.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record IssueCommentDto (String id, String text) { }
