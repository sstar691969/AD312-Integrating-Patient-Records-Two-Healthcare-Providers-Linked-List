
package com.healthmerge;

public class Main {
    public static void main(String[] args) {

        // Create first sorted list
        ListNode l1 = new ListNode(101, "Alice", 30);
        l1.next = new ListNode(103, "Bob", 40);

        // Create second sorted list
        ListNode l2 = new ListNode(102, "Charlie", 35);
        l2.next = new ListNode(104, "David", 50);

        // Merge
        PatientListMerger merger = new PatientListMerger();
        ListNode result = merger.merge(l1, l2);

        // Print result
        System.out.println("Merged List:");
        while (result != null) {
            System.out.println(result.ssn + " " + result.fullName);
            result = result.next;
        }
    }
}