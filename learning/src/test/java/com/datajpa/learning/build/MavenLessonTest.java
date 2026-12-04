package com.datajpa.learning.build;

import com.datajpa.learning.design.patterns.ReportOptions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// JUnit test discovered by Surefire, unlike standalone *Checks.main() methods.
class MavenLessonTest {
    @Test
    void builderAndDirectConstructionShareValidation() {
        assertThrows(IllegalArgumentException.class, () -> new ReportOptions("Sales", 0));
        assertThrows(IllegalArgumentException.class,
                () -> ReportOptions.builder().title("Sales").maxRows(0).build());
        assertEquals(new ReportOptions("Sales", 50),
                ReportOptions.builder().title(" Sales ").maxRows(50).build());
    }
}
