package ru.vydrin.work.api.dto.request;

public record CreateIssueRequest(String summary, ProjectRef project) {
}
