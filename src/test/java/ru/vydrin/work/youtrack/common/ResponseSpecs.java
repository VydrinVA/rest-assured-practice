package ru.vydrin.work.youtrack.common;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public final class ResponseSpecs {

    private ResponseSpecs() {}

    public static ResponseSpecification status(int code) {
        return new ResponseSpecBuilder()
                .expectStatusCode(code)
                .build();
    }
}
