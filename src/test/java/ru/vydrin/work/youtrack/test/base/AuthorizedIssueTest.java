package ru.vydrin.work.youtrack.test.base;

import org.junit.jupiter.api.BeforeEach;
import ru.vydrin.work.youtrack.api.IssueApi;

public abstract class AuthorizedIssueTest extends AuthorizedApiTest{

    protected IssueApi issueApi;

    @BeforeEach
    protected void prepareIssuesApi() {
        issueApi = new IssueApi(requestSpec);
    }
}
