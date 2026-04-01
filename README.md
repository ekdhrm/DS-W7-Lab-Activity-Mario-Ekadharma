# Linked List — Analysis Questions

---

## Part A — Concept Check

### 1. Why does a linked list need a `head` variable?

The `head` variable is the **entry point** to the entire list. Because linked list nodes are scattered in memory (unlike arrays), there is no index to jump to. Without `head`, the program has no starting reference and cannot reach any node.

> Think of it like a scavenger hunt: `head` is the first clue. Lose it, and the whole chain is unreachable.

---

### 2. Why does each node store a `next` reference?

Linked list nodes are **not stored in contiguous memory**. Each node uses `next` to point to the location of the following node, forming a chain. Without `next`, each node would be an isolated island with no way to traverse from one to another.

---

### 3. Why is insertion at the beginning easier in a linked list than in an array?

| Operation | Linked List | Array |
|---|---|---|
| Insert at beginning | O(1) — rewire two pointers | O(n) — shift every element right |
| Memory reallocation needed? | No | Sometimes (if array is full) |

In a **linked list**, inserting at the beginning only requires:
1. Pointing the new node's `next` to the current `head`
2. Updating `head` to the new node

In an **array**, every existing element must shift one index to the right to make room — an O(n) operation.

---

## Part B — Code Reading

### 1. Why must the order in `insertAtBeginning()` be exactly this?

```java
newNode.next = head;  // Step 1
head = newNode;       // Step 2
```

**The order matters because of pointer safety.**

- **Step 1** saves the current `head` by linking `newNode.next` to it. The rest of the list is now reachable from `newNode`.
- **Step 2** moves `head` forward to `newNode`, making it the new entry point.

**If you reverse the order:**

```java
head = newNode;       // head now points to newNode
newNode.next = head;  // newNode.next points back to itself!
```

`head` would be overwritten before the old list is saved. `newNode.next` would then point to `newNode` itself, creating a **self-referencing loop** and permanently losing the rest of the list.

---

### 2. What breaks if `display()` uses `current.next != null` instead of `current != null`?

```java
// Buggy version
while (current.next != null) { ... }

// Correct version
while (current != null) { ... }
```

**The last node is always skipped.**

Here is why: the loop condition `current.next != null` becomes `false` when `current` is the last node (because the last node's `next` is `null`). The loop exits *before* printing that final node.

**Example — list: `1 → 2 → 3 → null`**

| Step | `current` | `current.next` | Printed? |
|---|---|---|---|
| 1 | Node(1) | Node(2) | Yes | 
| 2 | Node(2) | Node(3) | Yes |
| 3 | Node(3) | null — **loop stops** | **No** |

**Result:** Output is `1 2` instead of `1 2 3`. The last element is silently dropped every time.

---
 
## Part C — Comparison with Array
 
### 1. Which structure is better for fast random access?
 
**Array** — by a large margin.
 
Arrays store elements in **contiguous memory**, so the CPU can jump directly to any index using a simple formula:
 
```
address = base_address + (index × element_size)
```
 
This is an **O(1)** operation regardless of size.
 
A linked list has **no index**. To reach node 50, you must walk the chain one node at a time from `head` — an **O(n)** operation.
 
---
 
### 2. Which structure is better for frequent insertion at the beginning?
 
**Linked list** — it is not close.
 
| Structure | Insert at beginning | Why |
|---|---|---|
| Linked list | O(1) | Rewire two pointers only |
| Array | O(n) | Shift every element one slot right |
 
The larger the array, the more expensive each insertion becomes. A linked list cost stays flat no matter the size.
 
---
 
### 3. Why does a linked list use more memory than an array?
 
Every linked list node carries **two pieces of data**:
- The **value** it stores
- A **`next` reference** (pointer to the next node)
 
An array stores values only — no pointers needed because position is implied by index.
 
**Example — storing 5 integers:**
 
| Structure | Memory used |
|---|---|
| Array | 5 × (int size) |
| Linked list | 5 × (int size + pointer size) |
 
The pointer overhead is small per node, but it adds up at scale