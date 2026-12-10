package ru.vydrin.work.youtrack.test.base;

import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeEach;
import ru.vydrin.work.youtrack.common.RequestSpecs;
import ru.vydrin.work.youtrack.api.IssueApi;

public abstract class AuthorizedApiTest extends BaseTest{

    protected RequestSpecification requestSpec;

    @BeforeEach
    protected void prepareAuthorization() {
        requestSpec = RequestSpecs.authorized();
    }
}
