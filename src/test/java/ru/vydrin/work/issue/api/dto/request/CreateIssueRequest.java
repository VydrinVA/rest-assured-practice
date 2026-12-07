package ru.vydrin.work.issue.api.dto.request;

public record CreateIssueRequest(String summary, ProjectRef project) {
}
