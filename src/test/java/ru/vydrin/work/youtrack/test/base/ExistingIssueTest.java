package ru.vydrin.work.youtrack.test.base;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import ru.vydrin.work.youtrack.dto.request.CreateIssueRequest;
import ru.vydrin.work.youtrack.dto.response.IssueDto;
import ru.vydrin.work.youtrack.dto.request.ProjectRef;
import ru.vydrin.work.youtrack.util.PropertiesManager;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public abstract class ExistingIssueTest extends AuthorizedIssueTest {

    protected IssueDto createdIssue;

    @BeforeEach
    void prepareIssue() {
        String summary = "Autotest-" + UUID.randomUUID();

        String projectId = PropertiesManager
                .getTestProperties()
                .getProperty("youtrack.projectId");

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                new ProjectRef(projectId)
        );

        Response response = issueApi.createIssue(request);

        assertEquals(200, response.statusCode());

        createdIssue = response.as(IssueDto.class);

        assertNotNull(createdIssue.id());
    }

    @AfterEach
    void cleanUp() {
        if (createdIssue != null) {
            issueApi.deleteIssue(createdIssue.id());
        }
    }
}
