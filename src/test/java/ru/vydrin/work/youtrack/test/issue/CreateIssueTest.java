package ru.vydrin.work.youtrack.test.issue;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.vydrin.work.youtrack.api.ResponseSpecs;
import ru.vydrin.work.youtrack.test.common.AuthorizedApiTest;
import ru.vydrin.work.youtrack.api.dto.request.CreateIssueRequest;
import ru.vydrin.work.youtrack.api.dto.request.ProjectRef;
import ru.vydrin.work.youtrack.api.dto.response.ApiErrorDto;
import ru.vydrin.work.youtrack.api.dto.response.IssueDto;
import ru.vydrin.work.youtrack.util.PropertiesManager;

import java.util.Properties;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CreateIssueTest extends AuthorizedApiTest {

    private final Properties props = PropertiesManager.getTestProperties();

    @Test
    void shouldCreateIssueWithCorrectData() {
        String summary = "Autotest-" + UUID.randomUUID();

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                new ProjectRef(props.getProperty("youtrack.projectId"))
        );

        String createdId = null;

        try {
            Response response = issueApi.createIssue(request);

            response.then().spec(ResponseSpecs.status(200));

            IssueDto createdIssue = response.as(IssueDto.class);

            assertNotNull(createdIssue);

            createdId = createdIssue.id();

            assertAll(
                    () -> assertEquals(summary, createdIssue.summary()),
                    () -> assertNotNull(createdIssue.id()),
                    () -> assertNotNull(createdIssue.idReadable())
            );

        } finally {
            if (createdId != null) {
                issueApi.deleteIssue(createdId);
            }
        }
    }

    @ParameterizedTest(name = "[{index}] Invalid project ID: {0}")
    @CsvFileSource(resources = "/project-ids-for-invalid-create.csv")
    public void shouldReturn400ForWellFormedNonexistentProjectId(String projectId) {
        Response response = issueApi.createIssue(new CreateIssueRequest("asdf", new ProjectRef(projectId)));

        response.then().spec(ResponseSpecs.status(400));

        ApiErrorDto error = response.as(ApiErrorDto.class);

        assertAll(
                () -> assertEquals("Bad Request", error.error()),
                () -> assertEquals("An Project-type entity with the specified ID (%s) was not found".formatted(projectId),
                        error.errorDescription())
        );
    }

    @Test
    public void shouldReturn400rForCreationWithEmptySummary() {
        CreateIssueRequest request = new CreateIssueRequest(
                "",
                new ProjectRef(props.getProperty("youtrack.projectId"))
        );

        Response response = issueApi.createIssue(request);

        response.then().spec(ResponseSpecs.status(400));

        ApiErrorDto error = response.as(ApiErrorDto.class);

        assertAll(
                () -> assertEquals("invalid_properties", error.error()),
                () -> assertEquals("Property Issue.summary is invalid", error.errorDescription())
        );
    }
}
