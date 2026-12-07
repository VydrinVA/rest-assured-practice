package ru.vydrin.work.common;

import org.junit.jupiter.api.extension.ExtendWith;
import ru.vydrin.work.extensions.TestResultLogger;
import ru.vydrin.work.issue.api.IssueApi;

@ExtendWith(TestResultLogger.class)
public abstract class ApiTest {

    protected final IssueApi issueApi = new IssueApi();
}
