package org.testinginjakartaee.ejb;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VisitorCountBeanTest {

    private final VisitorCountBean visitorCountBean = new VisitorCountBean();

    @Test
    void getVisitorMessage() {
        // arrange
        int count = 3;

        // act
        String message = visitorCountBean.getVisitorMessage(count);

        // assert
        assertEquals("You are the third visitor", message);
    }

    @Test
    void getVisitorMessageForFirstVisitor() {
        assertEquals("You are the first visitor", visitorCountBean.getVisitorMessage(1));
    }

    @Test
    void getVisitorMessageForSecondVisitor() {
        assertEquals("You are the second visitor", visitorCountBean.getVisitorMessage(2));
    }

    @Test
    void getVisitorMessageForOtherVisitors() {
        assertEquals("You are the nth visitor", visitorCountBean.getVisitorMessage(4));
        assertEquals("You are the nth visitor", visitorCountBean.getVisitorMessage(100));
    }

    @Test
    void getVisitorMessageForZeroOrNegativeCount() {
        assertEquals("You are the nth visitor", visitorCountBean.getVisitorMessage(0));
        assertEquals("You are the nth visitor", visitorCountBean.getVisitorMessage(-1));
    }
}
