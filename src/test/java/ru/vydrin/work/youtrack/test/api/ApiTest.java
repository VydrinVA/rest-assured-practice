package ru.vydrin.work.youtrack.test.api;

import org.junit.jupiter.api.extension.ExtendWith;
import ru.vydrin.work.youtrack.extensions.TestResultLogger;
import ru.vydrin.work.youtrack.api.IssueApi;

@ExtendWith(TestResultLogger.class)
public abstract class ApiTest {

    protected final IssueApi issueApi = new IssueApi();
}
