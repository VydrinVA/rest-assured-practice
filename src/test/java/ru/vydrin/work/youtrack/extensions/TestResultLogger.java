package ru.vydrin.work.youtrack.extensions;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.util.Optional;

public class TestResultLogger implements TestWatcher {

    @Override
    public void testSuccessful(ExtensionContext context) {
        System.out.printf("[Успех!] %s%n", testName(context));
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        System.err.printf("[Неуспех(] %s | Error: %s%n", testName(context),
                cause == null ? "Unknown error" : cause);
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        System.out.printf("[Упаль] %s | Reason: %s%n", testName(context),
                cause == null ? "Unknown" : cause.getMessage());
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        System.out.printf("[Скип] %s | Reason: %s%n", testName(context), reason.orElse("Not specified"));
    }

    private String testName(ExtensionContext context) {
        return context.getRequiredTestClass().getSimpleName() + " :: " + context.getDisplayName();
    }
}