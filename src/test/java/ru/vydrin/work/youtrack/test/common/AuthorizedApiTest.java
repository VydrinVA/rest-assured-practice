package ru.vydrin.work.youtrack.test.common;

import org.junit.jupiter.api.BeforeEach;
import ru.vydrin.work.youtrack.api.RequestSpecs;
import ru.vydrin.work.youtrack.api.IssueApi;

public abstract class AuthorizedApiTest extends BaseTest{

    @BeforeEach
    void setUpApi() {
        issueApi = new IssueApi(RequestSpecs.authorized());
    }
}
