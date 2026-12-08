package ru.vydrin.work.youtrack.test.issue.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.vydrin.work.youtrack.api.RequestSpecs;
import ru.vydrin.work.youtrack.extensions.TestResultLogger;
import ru.vydrin.work.youtrack.api.IssueApi;

@ExtendWith(TestResultLogger.class)
public abstract class IssueApiTest {

    protected IssueApi issueApi;

    @BeforeEach
    void setUpApi() {
        issueApi = new IssueApi(RequestSpecs.authorized());
    }
}
