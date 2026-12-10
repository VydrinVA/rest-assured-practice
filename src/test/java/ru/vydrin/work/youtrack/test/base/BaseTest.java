package ru.vydrin.work.youtrack.test.base;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.vydrin.work.youtrack.extensions.TestResultLogger;
import ru.vydrin.work.youtrack.util.PropertiesManager;

import java.util.Properties;

@ExtendWith(TestResultLogger.class)
public abstract class BaseTest {

    protected Properties props;

    @BeforeEach
    protected void loadConfiguration() {
        props = PropertiesManager.getTestProperties();
    }
}
