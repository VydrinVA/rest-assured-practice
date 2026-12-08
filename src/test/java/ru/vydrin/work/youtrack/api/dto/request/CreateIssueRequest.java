package ru.vydrin.work.youtrack.api.dto.request;

public record CreateIssueRequest(String summary, ProjectRef project) {
}
