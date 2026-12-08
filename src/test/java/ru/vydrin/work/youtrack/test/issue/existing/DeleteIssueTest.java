package ru.vydrin.work.youtrack.test.issue.existing;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.vydrin.work.youtrack.api.ResponseSpecs;
import ru.vydrin.work.youtrack.api.dto.response.ApiErrorDto;
import ru.vydrin.work.youtrack.test.issue.existing.common.ExistingIssueTest;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeleteIssueTest extends ExistingIssueTest {

    @Test
    public void shouldDeleteIssueWithCorrectId() {
        String issueId = createdIssue.id();

        issueApi.deleteIssue(issueId).then().spec(ResponseSpecs.status(200));

        issueApi.getIssueById(issueId).then().spec(ResponseSpecs.status(404));

        createdIssue = null;
    }

    @ParameterizedTest(name = "[{index} Invalid issue ID: {0}]")
    @CsvFileSource(resources = "/invalid-issue-ids.csv")
    public void shouldReturn404ForNonexistentIssueId(String issueId) {
        Response response = issueApi.deleteIssue(issueId);

        response.then().spec(ResponseSpecs.status(404));;

        ApiErrorDto error = response.as(ApiErrorDto.class);

        assertAll(
                () -> assertEquals("Not Found", error.error()),
                () -> assertEquals("Entity with id %s not found".formatted(issueId), error.errorDescription(),
                        "Некорректное описание ошибки для issueId=" + issueId)
        );
    }
}
