package ru.vydrin.work.youtrack.test.issue.existing;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.vydrin.work.youtrack.api.ResponseSpecs;
import ru.vydrin.work.youtrack.api.dto.response.ApiErrorDto;
import ru.vydrin.work.youtrack.api.dto.request.UpdateIssueDescriptionRequest;
import ru.vydrin.work.youtrack.test.issue.existing.common.ExistingIssueTest;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class ChangeSummaryTest extends ExistingIssueTest {
    @Test
    void shouldUpdateIssueDescription() {
        String description = "Autotest-" + UUID.randomUUID();

        UpdateIssueDescriptionRequest request = new UpdateIssueDescriptionRequest(description);

        issueApi.changeSummary(createdIssue.id(), request)
                .then()
                .spec(ResponseSpecs.status(200))
                .body("description", equalTo(description));

        issueApi.getIssueById(createdIssue.id())
                .then()
                .spec(ResponseSpecs.status(200))
                .body("description", equalTo(description));
    }

    @ParameterizedTest(name = "[{index} Invalid issue ID: {0}]")
    @CsvFileSource(resources = "/invalid-issue-ids.csv")
    public void shouldReturn404ForNonexistentIssueId(String issueId) {
        String description = "Autotest-" + UUID.randomUUID();

        UpdateIssueDescriptionRequest request = new UpdateIssueDescriptionRequest(description);

        Response response = issueApi.changeSummary(issueId, request);

        response.then().spec(ResponseSpecs.status(404));

        ApiErrorDto error = response.as(ApiErrorDto.class);

        assertAll(
                () -> assertEquals("Not Found", error.error()),
                () -> assertEquals("Entity with id %s not found".formatted(issueId), error.errorDescription(),
                        "Некорректное описание ошибки для issueId=" + issueId)
        );
    }
}
