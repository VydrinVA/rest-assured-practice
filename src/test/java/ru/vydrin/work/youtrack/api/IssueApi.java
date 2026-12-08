package ru.vydrin.work.youtrack.api;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.vydrin.work.youtrack.api.dto.request.CreateCommentRequest;
import ru.vydrin.work.youtrack.api.dto.request.CreateIssueRequest;
import ru.vydrin.work.youtrack.api.dto.request.UpdateIssueDescriptionRequest;
import ru.vydrin.work.youtrack.util.PropertiesManager;

import java.util.Properties;

public class IssueApi {

    private final RequestSpecification requestSpec;

    public IssueApi() {
        Properties props = PropertiesManager.getTestProperties();

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(props.getProperty("youtrack.url"))
                .addHeader(
                        "Authorization",
                        "Bearer " + props.getProperty("youtrack.token")
                )
                .setAccept(ContentType.JSON)
                .setContentType(ContentType.JSON)
                .build();
    }

    public Response createIssue(CreateIssueRequest request) {
        return RestAssured.given()
                .spec(requestSpec)
                .contentType(ContentType.JSON)
                .queryParam(
                        "fields",
                        "id,idReadable,summary,description"
                )
                .body(request)
                .when()
                .post("/api/issues");
    }

    public Response getIssues(int limit, int offset) {
        return RestAssured.given()
                .spec(requestSpec)
                .queryParam("fields", "id,idReadable,summary,description")
                .queryParam("$top", limit)
                .queryParam("$skip", offset)
                .when()
                .get("/api/issues");
    }

    public Response getIssueById(String id) {
        return RestAssured.given()
                .spec(requestSpec)
                .pathParam("issueId", id)
                .queryParam("fields", "id,idReadable,summary,description")
                .when()
                .get("/api/issues/{issueId}");
    }

    public Response changeSummary(String issueId, UpdateIssueDescriptionRequest request) {
        return RestAssured.given()
                .spec(requestSpec)
                .pathParams("issueId", issueId)
                .contentType(ContentType.JSON)
                .queryParam(
                        "fields",
                        "id,idReadable,summary,description"
                )
                .body(request)
                .when()
                .post("/api/issues/{issueId}");
    }

    public Response addComment(String issueId, CreateCommentRequest request) {
        return RestAssured.given()
                .spec(requestSpec)
                .pathParam("issueId", issueId)
                .queryParam("fields", "id,text")
                .body(request)
                .when()
                .post("/api/issues/{issueId}/comments");
    }

    public Response deleteIssue(String id) {
        return RestAssured.given()
                .spec(requestSpec)
                .pathParam("issueId", id)
                .when()
                .delete("/api/issues/{issueId}");
    }
}