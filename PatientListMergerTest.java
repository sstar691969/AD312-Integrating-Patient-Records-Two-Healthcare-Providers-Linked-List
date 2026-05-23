package com.healthmerge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PatientListMergerTest {

    PatientListMerger merger = new PatientListMerger();

    private ListNode node(int ssn) {
        return new ListNode(ssn, "Patient", 30);
    }

    private String toStr(ListNode head) {
        if (head == null) return "null";

        StringBuilder sb = new StringBuilder();
        while (head != null) {
            sb.append(head.ssn).append("->");
            head = head.next;
        }
        sb.append("null");
        return sb.toString();
    }

    @Test
    void testNormal() {
        ListNode l1 = node(1);
        l1.next = node(3);

        ListNode l2 = node(2);
        l2.next = node(4);

        assertEquals("1->2->3->4->null",
                toStr(merger.merge(l1, l2)));
    }

    @Test
    void testEmptyBoth() {
        assertNull(merger.merge(null, null));
    }

    @Test
    void testOneEmpty() {
        ListNode l1 = node(5);

        assertEquals("5->null",
                toStr(merger.merge(l1, null)));
    }
}