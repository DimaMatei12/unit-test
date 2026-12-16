package org.testinginjakartaee.ejb;

import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testinginjakartaee.common.VisitorDto;

import java.util.List;

/**
 * Integration test: VisitorsBean depends on EntityManager, which is provided by
 * PersistenceSetup and connected to the in-memory H2 database ("test-persistence").
 * The in-memory database is shared by all tests of the suite, so the tests below
 * compare against the number of visitors present before the test, not against absolute values.
 */
@ExtendWith(CdiTestJunitExtension.class)
class VisitorsBeanTest {

    @Inject
    VisitorsBean visitorsBean;

    @Test
    void addVisitor() {
        int before = visitorsBean.getVisitors().size();

        visitorsBean.addVisitor("John Doe");

        Assertions.assertEquals(before + 1, visitorsBean.getVisitors().size());
    }

    @Test
    void addedVisitorCanBeRetrievedByName() {
        visitorsBean.addVisitor("Alex Unique");

        List<String> names = visitorsBean.getVisitors().stream()
                .map(VisitorDto::getName)
                .toList();

        Assertions.assertTrue(names.contains("Alex Unique"));
    }

    @Test
    void addMultipleVisitors() {
        int before = visitorsBean.getVisitors().size();

        visitorsBean.addVisitor("Visitor One");
        visitorsBean.addVisitor("Visitor Two");
        visitorsBean.addVisitor("Visitor Three");

        Assertions.assertEquals(before + 3, visitorsBean.getVisitors().size());
    }
}
