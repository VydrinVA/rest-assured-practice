package ru.vydrin.work.youtrack.test.issue.existing;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.vydrin.work.youtrack.api.ResponseSpecs;
import ru.vydrin.work.youtrack.api.dto.response.ApiErrorDto;
import ru.vydrin.work.youtrack.api.dto.response.IssueCommentDto;
import ru.vydrin.work.youtrack.api.dto.request.CreateCommentRequest;
import ru.vydrin.work.youtrack.test.issue.existing.common.ExistingIssueTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class AddCommTest extends ExistingIssueTest {
    @Test
    public void shouldAddCommentToExistingIssue() {
        String text = "Autotest-comment-" + UUID.randomUUID();

        CreateCommentRequest request = new CreateCommentRequest(text);

        Response response = issueApi.addComment(createdIssue.id(), request);

        response.then().spec(ResponseSpecs.status(200));

        IssueCommentDto comment = response.as(IssueCommentDto.class);

        assertAll(
                () -> assertNotNull(comment.id()),
                () -> assertEquals(text, comment.text())
        );
    }

    @ParameterizedTest(name = "[{index} Invalid issue ID: {0}]")
    @CsvFileSource(resources = "/invalid-issue-ids.csv")
    public void shouldReturn404ForNonexistentIssueId(String issueId) {

        String text = "Autotest-comment-" + UUID.randomUUID();

        CreateCommentRequest request = new CreateCommentRequest(text);

        Response response = issueApi.addComment(issueId, request);

        response.then().spec(ResponseSpecs.status(404));

        ApiErrorDto error = response.as(ApiErrorDto.class);

        assertAll(
                () -> assertEquals("Not Found", error.error()),
                () -> assertEquals("Entity with id %s not found".formatted(issueId), error.errorDescription(),
                        "Некорректное описание ошибки для issueId=" + issueId)
        );
    }

    @Test
    public void shouldReturn400ForAddWithoutText() {
        CreateCommentRequest request = new CreateCommentRequest("");

        Response response = issueApi.addComment(createdIssue.id(), request);

       response.then().spec(ResponseSpecs.status(400));

        ApiErrorDto error = response.as(ApiErrorDto.class);

        assertAll(
                () -> assertEquals("bad_request", error.error()),
                () -> assertEquals("Comment can't be empty.", error.errorDescription())
        );
    }
}
