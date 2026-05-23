# AD312-Integrating-Patient-Records-Two-Healthcare-Providers-Linked-List
Integrating Patient Records from Two Healthcare Providers | Linked List

William Anderson

AD312


Patient Merge System (HealthMerge Inc.)

Problem
Merge two sorted linked lists of patient records (sorted by SSN) into a single sorted list without losing any data.

---

Solution
We use a **two-pointer approach** to merge two sorted linked lists efficiently.

---

Data Structure
- Singly Linked List
- Node contains:
  - SSN
  - Full Name
  - Age

---

Algorithm
1. Create dummy node
2. Compare SSNs of both lists
3. Attach smaller node to result
4. Move pointer forward
5. Attach remaining nodes

---

Time Complexity
O(n + m)

Space Complexity
O(1)

---

How to Run

Compile: how to run test?
```bash
javac src/main/java/com/healthmerge/*.java
