package ru.vydrin.work.youtrack.api;

public final class IssueEndpoints {

    private IssueEndpoints() {}

    public static final String ISSUE = "/api/issues";

    public static final String ISSUE_BY_ID = "/api/issues/{issueId}";

    public static final String COMMENTS = "/api/issues/{issueId}/comments";
}
