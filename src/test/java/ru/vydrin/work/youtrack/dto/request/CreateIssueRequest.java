package ru.vydrin.work.youtrack.dto.request;

public record CreateIssueRequest(String summary, ProjectRef project) {
}
