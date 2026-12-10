package ru.vydrin.work.youtrack.test.common;

import org.junit.jupiter.api.extension.ExtendWith;
import ru.vydrin.work.youtrack.api.IssueApi;
import ru.vydrin.work.youtrack.extensions.TestResultLogger;

@ExtendWith(TestResultLogger.class)
public class BaseTest {

    protected IssueApi issueApi;

}
