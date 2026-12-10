package ru.vydrin.work.youtrack.test.issue;

import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.vydrin.work.youtrack.common.ResponseSpecs;
import ru.vydrin.work.youtrack.test.base.AuthorizedApiTest;
import ru.vydrin.work.youtrack.dto.response.ApiErrorDto;
import ru.vydrin.work.youtrack.dto.response.IssueDto;
import ru.vydrin.work.youtrack.test.base.AuthorizedIssueTest;
import ru.vydrin.work.youtrack.test.base.ExistingIssueTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GetIssueTest extends AuthorizedIssueTest {

    @Test
    void shouldGetIssues() {
        Response response = issueApi.getIssues(20, 0);

        response.then().spec(ResponseSpecs.status(200));

        List<IssueDto> issues = response.as(new TypeRef<>() {});

        assertNotNull(issues);

        for (IssueDto issue : issues) {
            assertNotNull(issue.id());
            assertNotNull(issue.idReadable());
            assertNotNull(issue.summary());
        }
    }

    @Nested
    class GetByIdTest extends ExistingIssueTest {
        @Test
        void shouldGetIssueByValidId() {
            Response response = issueApi.getIssueById(createdIssue.id());

            response.then().spec(ResponseSpecs.status(200));

            IssueDto issue = response.as(IssueDto.class);

            assertAll(
                    "Проверка получения задачи",

                    () -> assertEquals(createdIssue.id(), issue.id()),

                    () -> assertEquals(createdIssue.idReadable(), issue.idReadable()),

                    () -> assertEquals(createdIssue.summary(), issue.summary()),

                    () -> assertNull(issue.description())
            );
        }

        @ParameterizedTest(name = "[{index}] Invalid issue ID: {0}")
        @CsvFileSource(resources = "/invalid-issue-ids.csv")
        void shouldReturn404ForNonexistentIssueId(String testId) {
            Response response = issueApi.getIssueById(testId);

            response.then().spec(ResponseSpecs.status(404));

            ApiErrorDto error = response.as(ApiErrorDto.class);

            assertAll(
                    () -> assertEquals("Not Found", error.error()),
                    () -> assertEquals("Entity with id %s not found".formatted(testId), error.errorDescription(),
                            "Некорректное описание ошибки для issueId=" + testId)
            );
        }
    }
}