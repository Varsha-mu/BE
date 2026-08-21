# Java Data Structures — Complete Reference Guide

A placement-ready guide covering every major data structure in Java: how it works internally, when to use it, time complexities, and working code for both **manual implementations** and **built-in Java Collections**.

---

## Table of Contents

1. [Overview & Classification](#1-overview--classification)
2. [Arrays](#2-arrays)
3. [Strings & StringBuilder](#3-strings--stringbuilder)
4. [Linked List](#4-linked-list)
5. [Stack](#5-stack)
6. [Queue & Deque](#6-queue--deque)
7. [Trees (Binary Tree, BST)](#7-trees)
8. [Heap / Priority Queue](#8-heap--priority-queue)
9. [Hashing (HashMap, HashSet, TreeMap)](#9-hashing)
10. [Graphs](#10-graphs)
11. [Trie](#11-trie)
12. [Java Collections Framework Cheat Sheet](#12-java-collections-framework-cheat-sheet)
13. [Time Complexity Master Table](#13-time-complexity-master-table)
14. [Interview Tips](#14-interview-tips)

---

## 1. Overview & Classification

Data structures in Java fall into two buckets:

- **Linear** — elements arranged sequentially: Array, ArrayList, LinkedList, Stack, Queue
- **Non-Linear** — elements arranged hierarchically or as networks: Tree, Heap, Graph, Trie

They're also split by how you access them:
- **Built-in (Collections Framework)** — `ArrayList`, `HashMap`, `PriorityQueue`, etc. Use these in real code.
- **Manual implementations** — writing your own `Node` classes. Interviewers ask you to build these to test understanding of pointers/references.

This guide gives you **both** for each structure.

---

## 2. Arrays

The most fundamental structure — a fixed-size, contiguous block of memory holding elements of the same type.

### Key Properties
| Property | Detail |
|---|---|
| Size | Fixed at creation |
| Access | O(1) via index |
| Insertion/Deletion | O(n) — requires shifting |
| Memory | Contiguous |

### 1D, 2D, and Dynamic Arrays

```java
public class ArrayDemo {
    public static void main(String[] args) {
        // 1D array
        int[] arr = new int[5];
        arr[0] = 10; arr[1] = 20; arr[2] = 30;
        int[] arr2 = {1, 2, 3, 4, 5}; // shorthand

        // 2D array (matrix)
        int[][] matrix = new int[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                matrix[i][j] = i * 3 + j;

        // Jagged array (rows of different lengths)
        int[][] jagged = new int[3][];
        jagged[0] = new int[]{1};
        jagged[1] = new int[]{1, 2};
        jagged[2] = new int[]{1, 2, 3};

        // Traversal
        for (int x : arr2) System.out.print(x + " ");

        // Common utility methods (java.util.Arrays)
        int[] copy = java.util.Arrays.copyOf(arr2, arr2.length);
        java.util.Arrays.sort(arr2);
        int idx = java.util.Arrays.binarySearch(arr2, 3);
        System.out.println("\nSorted: " + java.util.Arrays.toString(arr2));
        System.out.println("Found 3 at index: " + idx);
    }
}
```

### Dynamic Array — build your own (this is basically how `ArrayList` works internally)

```java
class DynamicArray {
    private int[] data;
    private int size;      // number of elements actually stored
    private int capacity;  // allocated space

    public DynamicArray() {
        capacity = 2;
        data = new int[capacity];
        size = 0;
    }

    public void add(int value) {
        if (size == capacity) resize();
        data[size++] = value;
    }

    private void resize() {
        capacity *= 2;
        int[] newData = new int[capacity];
        System.arraycopy(data, 0, newData, 0, size);
        data = newData;
    }

    public int get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return data[index];
    }

    public void removeAt(int index) {
        for (int i = index; i < size - 1; i++) data[i] = data[i + 1];
        size--;
    }

    public int size() { return size; }
}
```

**Interview note:** This doubling strategy is why `ArrayList.add()` is *amortized* O(1), not strictly O(1).

---

## 3. Strings & StringBuilder

Java `String` is **immutable** — every modification creates a new object. For heavy string building, use `StringBuilder` (mutable, backed by a resizable char array — same idea as Dynamic Array above).

```java
public class StringDemo {
    public static void main(String[] args) {
        String s = "hello";
        s = s + " world"; // creates a NEW string object, old one is discarded

        // StringBuilder — mutable, efficient for loops
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) sb.append(i).append(",");
        sb.deleteCharAt(sb.length() - 1); // remove trailing comma
        System.out.println(sb.toString());

        // Common ops
        System.out.println(s.charAt(0));
        System.out.println(s.substring(0, 5));
        System.out.println(s.indexOf("world"));
        System.out.println(new StringBuilder(s).reverse().toString());
    }
}
```

**Why immutability matters:** String pool reuse, thread safety, safe as HashMap keys. But it means `String s += x` inside a loop is **O(n²)** overall — always prefer `StringBuilder` there.

---

## 4. Linked List

A sequence of nodes where each node points to the next (and optionally the previous). No contiguous memory needed, so insertion/deletion is O(1) once you have the position — no shifting.

### Singly Linked List (manual implementation)

```java
class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; }
}

class SinglyLinkedList {
    Node head;

    // Insert at end — O(n)
    void insertEnd(int val) {
        Node newNode = new Node(val);
        if (head == null) { head = newNode; return; }
        Node curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = newNode;
    }

    // Insert at beginning — O(1)
    void insertFront(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }

    // Delete by value — O(n)
    void delete(int val) {
        if (head == null) return;
        if (head.data == val) { head = head.next; return; }
        Node curr = head;
        while (curr.next != null && curr.next.data != val) curr = curr.next;
        if (curr.next != null) curr.next = curr.next.next;
    }

    // Reverse the list — classic interview question, O(n)
    void reverse() {
        Node prev = null, curr = head;
        while (curr != null) {
            Node nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        head = prev;
    }

    // Detect cycle — Floyd's Tortoise & Hare, O(n)
    boolean hasCycle() {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    void print() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
}
```

### Doubly Linked List (each node has `prev` and `next`)

```java
class DNode {
    int data;
    DNode prev, next;
    DNode(int data) { this.data = data; }
}

class DoublyLinkedList {
    DNode head, tail;

    void insertEnd(int val) {
        DNode node = new DNode(val);
        if (head == null) { head = tail = node; return; }
        tail.next = node;
        node.prev = tail;
        tail = node;
    }

    void deleteNode(DNode node) {
        if (node.prev != null) node.prev.next = node.next;
        else head = node.next;
        if (node.next != null) node.next.prev = node.prev;
        else tail = node.prev;
    }
}
```

### Using Java's Built-in `LinkedList`

```java
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.addFirst(5);
        list.addLast(20);
        list.remove(Integer.valueOf(10)); // remove by value
        System.out.println(list); // [5, 20]

        // LinkedList implements both List and Deque — usable as a stack/queue too
        list.push(1);  // stack-like
        list.poll();   // queue-like
    }
}
```

**Array vs Linked List:**
| | Array | Linked List |
|---|---|---|
| Access | O(1) | O(n) |
| Insert/Delete at known position | O(n) | O(1) |
| Memory | Contiguous, less overhead | Extra pointer per node |
| Cache locality | Good | Poor |

---

## 5. Stack

LIFO (Last In, First Out). Think: stack of plates, function call stack, undo operations, balanced parentheses, expression evaluation.

### Manual implementation (array-based)

```java
class ArrayStack {
    private int[] arr;
    private int top;
    private int capacity;

    ArrayStack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    void push(int val) {
        if (top == capacity - 1) throw new RuntimeException("Stack Overflow");
        arr[++top] = val;
    }

    int pop() {
        if (isEmpty()) throw new RuntimeException("Stack Underflow");
        return arr[top--];
    }

    int peek() { return arr[top]; }
    boolean isEmpty() { return top == -1; }
}
```

### Using Java's Built-in Stack / Deque

```java
import java.util.Stack;
import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo {
    public static void main(String[] args) {
        // Legacy Stack class (synchronized, slower — avoid in new code)
        Stack<Integer> stack = new Stack<>();
        stack.push(1); stack.push(2); stack.push(3);
        System.out.println(stack.pop());  // 3
        System.out.println(stack.peek()); // 2

        // PREFERRED: ArrayDeque as a stack (faster, not synchronized)
        Deque<Integer> dstack = new ArrayDeque<>();
        dstack.push(1); dstack.push(2);
        System.out.println(dstack.pop()); // 2
    }
}
```

### Classic Problem: Balanced Parentheses

```java
static boolean isBalanced(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
        if (c == '(' || c == '{' || c == '[') stack.push(c);
        else {
            if (stack.isEmpty()) return false;
            char top = stack.pop();
            if (c == ')' && top != '(') return false;
            if (c == '}' && top != '{') return false;
            if (c == ']' && top != '[') return false;
        }
    }
    return stack.isEmpty();
}
```

---

## 6. Queue & Deque

FIFO (First In, First Out). Used in BFS, task scheduling, buffering.

### Manual Circular Queue (array-based, avoids wasted space)

```java
class CircularQueue {
    private int[] arr;
    private int front, rear, size, capacity;

    CircularQueue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0; rear = -1; size = 0;
    }

    void enqueue(int val) {
        if (size == capacity) throw new RuntimeException("Queue Full");
        rear = (rear + 1) % capacity;
        arr[rear] = val;
        size++;
    }

    int dequeue() {
        if (size == 0) throw new RuntimeException("Queue Empty");
        int val = arr[front];
        front = (front + 1) % capacity;
        size--;
        return val;
    }
}
```

### Java's Built-in Queue Interfaces

```java
import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Deque;

public class QueueDemo {
    public static void main(String[] args) {
        // Queue interface, backed by LinkedList
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1); queue.offer(2); queue.offer(3);
        System.out.println(queue.poll()); // 1 (removes and returns front)
        System.out.println(queue.peek()); // 2 (just looks)

        // Deque — double-ended queue, can act as queue AND stack
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(1);
        deque.addLast(2);
        deque.pollFirst();
        deque.pollLast();
    }
}
```

**Note:** `ArrayDeque` is generally preferred over `LinkedList` for both stack and queue use in modern Java — it's faster and avoids per-node object overhead.

---

## 7. Trees

Hierarchical, non-linear structure. Root → children → leaves.

### Binary Tree Node & Traversals

```java
class TreeNode {
    int data;
    TreeNode left, right;
    TreeNode(int data) { this.data = data; }
}

class BinaryTree {
    TreeNode root;

    // Inorder: Left -> Root -> Right (gives sorted order for BST)
    void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    // Preorder: Root -> Left -> Right (used to copy/serialize a tree)
    void preorder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // Postorder: Left -> Right -> Root (used to delete a tree safely)
    void postorder(TreeNode node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // Level order (BFS) — uses a Queue
    void levelOrder(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            System.out.print(curr.data + " ");
            if (curr.left != null) queue.offer(curr.left);
            if (curr.right != null) queue.offer(curr.right);
        }
    }

    int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }
}
```
*(Add `import java.util.LinkedList; import java.util.Queue;` at the top when compiling this standalone.)*

### Binary Search Tree (BST)

Left subtree < root < right subtree. Gives O(log n) search/insert/delete **on average** (O(n) worst case if unbalanced — that's what AVL/Red-Black trees fix).

```java
class BST {
    TreeNode root;

    TreeNode insert(TreeNode node, int val) {
        if (node == null) return new TreeNode(val);
        if (val < node.data) node.left = insert(node.left, val);
        else if (val > node.data) node.right = insert(node.right, val);
        return node;
    }

    boolean search(TreeNode node, int val) {
        if (node == null) return false;
        if (node.data == val) return true;
        return val < node.data ? search(node.left, val) : search(node.right, val);
    }

    TreeNode delete(TreeNode node, int val) {
        if (node == null) return null;
        if (val < node.data) node.left = delete(node.left, val);
        else if (val > node.data) node.right = delete(node.right, val);
        else {
            // node found
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            // two children: replace with inorder successor (smallest in right subtree)
            TreeNode successor = node.right;
            while (successor.left != null) successor = successor.left;
            node.data = successor.data;
            node.right = delete(node.right, successor.data);
        }
        return node;
    }
}
```

### Java's Built-in Tree Structures

Java doesn't expose a raw "tree" class directly, but `TreeMap` and `TreeSet` are **Red-Black trees** under the hood — self-balancing BSTs:

```java
import java.util.TreeMap;
import java.util.TreeSet;

public class BuiltInTreeDemo {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(5); set.add(1); set.add(3);
        System.out.println(set); // [1, 3, 5] — always sorted
        System.out.println(set.first() + " " + set.last());
        System.out.println(set.ceiling(2)); // smallest element >= 2 -> 3
        System.out.println(set.floor(4));   // largest element <= 4 -> 3

        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("banana", 2);
        map.put("apple", 1);
        System.out.println(map); // {apple=1, banana=2} — sorted by key
    }
}
```

---

## 8. Heap / Priority Queue

A **complete binary tree** where every parent is smaller (min-heap) or larger (max-heap) than its children. Used for scheduling, Dijkstra's algorithm, "k-th largest element" type problems.

### Manual Min-Heap (array-based)

```java
class MinHeap {
    private int[] heap;
    private int size;
    private int capacity;

    MinHeap(int capacity) {
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return 2 * i + 1; }
    private int right(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        int t = heap[i]; heap[i] = heap[j]; heap[j] = t;
    }

    void insert(int val) {
        if (size == capacity) throw new RuntimeException("Heap Full");
        heap[size] = val;
        int i = size;
        size++;
        while (i != 0 && heap[parent(i)] > heap[i]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    int extractMin() {
        if (size == 0) throw new RuntimeException("Heap Empty");
        int root = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapify(0);
        return root;
    }

    private void heapify(int i) {
        int smallest = i, l = left(i), r = right(i);
        if (l < size && heap[l] < heap[smallest]) smallest = l;
        if (r < size && heap[r] < heap[smallest]) smallest = r;
        if (smallest != i) {
            swap(i, smallest);
            heapify(smallest);
        }
    }
}
```

### Java's Built-in `PriorityQueue`

```java
import java.util.PriorityQueue;
import java.util.Collections;

public class HeapDemo {
    public static void main(String[] args) {
        // Min-heap by default
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(5); minHeap.offer(1); minHeap.offer(3);
        System.out.println(minHeap.poll()); // 1

        // Max-heap: pass a custom comparator
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.offer(5); maxHeap.offer(1); maxHeap.offer(3);
        System.out.println(maxHeap.poll()); // 5

        // Custom objects — e.g., min-heap by task priority
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.offer(new int[]{101, 5}); // {id, priority}
        pq.offer(new int[]{102, 2});
        System.out.println(pq.poll()[0]); // 102 (lower priority number wins)
    }
}
```

**Classic problem:** Kth largest element using a min-heap of size k — keep the heap trimmed to `k` elements; the root is always the answer.

---

## 9. Hashing

Maps keys to values using a **hash function** for average O(1) lookup, insert, and delete.

### How it works internally
1. `hashCode()` converts the key into an integer.
2. That integer is mapped to a bucket index (`hash % capacity`).
3. Collisions (two keys → same bucket) are resolved via **chaining** (linked list/tree in that bucket) — this is what `HashMap` uses. Since Java 8, buckets convert to a Red-Black tree once they exceed 8 entries, capping worst-case lookup at O(log n) instead of O(n).

### HashMap, HashSet, LinkedHashMap, TreeMap — comparison

```java
import java.util.*;

public class HashingDemo {
    public static void main(String[] args) {
        // HashMap — no ordering guarantee, fastest average case
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("apple", 1);
        hm.put("banana", 2);
        hm.put("apple", 3); // overwrites -> apple=3
        System.out.println(hm.getOrDefault("cherry", 0)); // 0

        // Iterate
        for (Map.Entry<String, Integer> entry : hm.entrySet())
            System.out.println(entry.getKey() + " = " + entry.getValue());

        // HashSet — no duplicates, backed by a HashMap internally
        HashSet<Integer> hs = new HashSet<>();
        hs.add(1); hs.add(2); hs.add(1); // second add(1) ignored
        System.out.println(hs.size()); // 2

        // LinkedHashMap — preserves insertion order
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("z", 1); lhm.put("a", 2);
        System.out.println(lhm); // {z=1, a=2} — insertion order kept

        // TreeMap — sorted by key (Red-Black tree), O(log n) ops
        TreeMap<String, Integer> tm = new TreeMap<>(hm);
        System.out.println(tm); // sorted alphabetically
    }
}
```

### Building a Simple HashMap From Scratch (interview favorite)

```java
class MyHashMap {
    class Entry {
        String key;
        int value;
        Entry next; // for chaining collisions
        Entry(String key, int value) { this.key = key; this.value = value; }
    }

    private Entry[] buckets;
    private int capacity = 16;

    MyHashMap() { buckets = new Entry[capacity]; }

    private int hash(String key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    void put(String key, int value) {
        int idx = hash(key);
        Entry curr = buckets[idx];
        while (curr != null) {
            if (curr.key.equals(key)) { curr.value = value; return; }
            curr = curr.next;
        }
        Entry newEntry = new Entry(key, value);
        newEntry.next = buckets[idx]; // insert at head of chain
        buckets[idx] = newEntry;
    }

    int get(String key) {
        int idx = hash(key);
        Entry curr = buckets[idx];
        while (curr != null) {
            if (curr.key.equals(key)) return curr.value;
            curr = curr.next;
        }
        return -1; // not found
    }
}
```

**Interview tip:** Know *why* `HashMap` requires overriding both `equals()` and `hashCode()` for custom key objects — if two equal objects produce different hash codes, they'll land in different buckets and lookups will silently fail.

---

## 10. Graphs

A set of nodes (vertices) connected by edges. No built-in `Graph` class in Java — you build it using `HashMap<Integer, List<Integer>>` (adjacency list) or a 2D array (adjacency matrix).

### Adjacency List Representation + BFS/DFS

```java
import java.util.*;

class Graph {
    private Map<Integer, List<Integer>> adjList = new HashMap<>();

    void addEdge(int u, int v) {
        adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(u); // undirected
    }

    // BFS — shortest path in unweighted graphs, level-by-level
    void bfs(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");
            for (int neighbor : adjList.getOrDefault(node, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
    }

    // DFS — explores as deep as possible before backtracking
    void dfs(int start) {
        Set<Integer> visited = new HashSet<>();
        dfsHelper(start, visited);
    }

    private void dfsHelper(int node, Set<Integer> visited) {
        visited.add(node);
        System.out.print(node + " ");
        for (int neighbor : adjList.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) dfsHelper(neighbor, visited);
        }
    }
}
```

### Adjacency Matrix (better for dense graphs)

```java
class GraphMatrix {
    private int[][] matrix;
    private int vertices;

    GraphMatrix(int vertices) {
        this.vertices = vertices;
        matrix = new int[vertices][vertices];
    }

    void addEdge(int u, int v) {
        matrix[u][v] = 1;
        matrix[v][u] = 1; // undirected
    }
}
```

### Weighted Graph + Dijkstra's Shortest Path (uses PriorityQueue from Section 8)

```java
class WeightedGraph {
    private Map<Integer, List<int[]>> adjList = new HashMap<>(); // {neighbor, weight}

    void addEdge(int u, int v, int weight) {
        adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(new int[]{v, weight});
        adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(new int[]{u, weight});
    }

    int[] dijkstra(int src, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]); // {node, dist}
        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0], d = curr[1];
            if (d > dist[node]) continue; // stale entry, skip

            for (int[] edge : adjList.getOrDefault(node, new ArrayList<>())) {
                int neighbor = edge[0], weight = edge[1];
                if (dist[node] + weight < dist[neighbor]) {
                    dist[neighbor] = dist[node] + weight;
                    pq.offer(new int[]{neighbor, dist[neighbor]});
                }
            }
        }
        return dist;
    }
}
```

**Graph representation trade-off:**
| | Adjacency List | Adjacency Matrix |
|---|---|---|
| Space | O(V + E) | O(V²) |
| Check edge exists | O(degree) | O(1) |
| Best for | Sparse graphs | Dense graphs |

---

## 11. Trie

A tree specialized for storing strings efficiently — each node represents a character, and paths from root to a marked node spell out words. Used in autocomplete, spell-check, IP routing.

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26]; // for lowercase a-z
    boolean isEndOfWord = false;
}

class Trie {
    private TrieNode root = new TrieNode();

    void insert(String word) {
        TrieNode curr = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (curr.children[idx] == null) curr.children[idx] = new TrieNode();
            curr = curr.children[idx];
        }
        curr.isEndOfWord = true;
    }

    boolean search(String word) {
        TrieNode node = traverse(word);
        return node != null && node.isEndOfWord;
    }

    boolean startsWith(String prefix) {
        return traverse(prefix) != null;
    }

    private TrieNode traverse(String s) {
        TrieNode curr = root;
        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            if (curr.children[idx] == null) return null;
            curr = curr.children[idx];
        }
        return curr;
    }
}
```

**Complexity:** Insert/search is O(L) where L is word length — independent of how many words are stored, which is what makes Tries so powerful for autocomplete over huge dictionaries.

---

## 12. Java Collections Framework Cheat Sheet

```
                     Collection
                    /    |     \
                List    Set    Queue
               /  |  \    |       \
        ArrayList | LinkedList  Deque -> ArrayDeque
                Vector   HashSet
                        LinkedHashSet
                        TreeSet (implements SortedSet)

                     Map (separate hierarchy, not a Collection)
                    /    |      \
              HashMap  TreeMap  LinkedHashMap
                 |
             Hashtable (legacy, synchronized)
```

| Interface | Common Implementations | Ordering | Duplicates | Null allowed |
|---|---|---|---|---|
| `List` | `ArrayList`, `LinkedList` | Insertion order | Yes | Yes |
| `Set` | `HashSet` | None | No | One null |
| `Set` | `LinkedHashSet` | Insertion order | No | One null |
| `Set` | `TreeSet` | Sorted | No | No |
| `Queue` | `LinkedList`, `ArrayDeque` | FIFO | Yes | Depends |
| `Deque` | `ArrayDeque` | Both ends | Yes | No |
| `Map` | `HashMap` | None | Keys unique | One null key |
| `Map` | `LinkedHashMap` | Insertion order | Keys unique | One null key |
| `Map` | `TreeMap` | Sorted by key | Keys unique | No null key |

---

## 13. Time Complexity Master Table

| Structure | Access | Search | Insert | Delete | Notes |
|---|---|---|---|---|---|
| Array | O(1) | O(n) | O(n) | O(n) | Fixed size |
| ArrayList | O(1) | O(n) | O(1) amortized | O(n) | Dynamic array |
| LinkedList | O(n) | O(n) | O(1)* | O(1)* | *at known position |
| Stack (array/deque) | O(n) | O(n) | O(1) | O(1) | Only top accessible |
| Queue (array/deque) | O(n) | O(n) | O(1) | O(1) | Only front/rear |
| HashMap / HashSet | — | O(1) avg, O(log n) worst | O(1) avg | O(1) avg | Java 8+ treeifies buckets |
| TreeMap / TreeSet | — | O(log n) | O(log n) | O(log n) | Red-Black tree, sorted |
| Binary Search Tree | — | O(log n) avg, O(n) worst | O(log n) avg | O(log n) avg | Degrades if unbalanced |
| Heap (PriorityQueue) | O(1) peek | O(n) | O(log n) | O(log n) | Root = min/max |
| Trie | — | O(L) | O(L) | O(L) | L = word length |
| Graph (BFS/DFS) | — | O(V + E) | O(1) edge | O(V) | V=vertices, E=edges |

---

## 14. Interview Tips

- **Know the "why," not just the "how."** Interviewers frequently ask *why* `HashMap` isn't ordered, or *why* `ArrayList.add()` is amortized O(1) — be ready to explain resizing/hashing mechanics, not just usage.
- **Default to `ArrayDeque`** over the legacy `Stack`/`Vector` classes in new code — they're synchronized and slower without giving you thread safety guarantees you usually need anyway.
- **Practice implementing from scratch:** LinkedList reversal, BST insert/delete, min-heap, BFS/DFS, and a basic HashMap are the five most commonly asked "build it live" questions.
- **Always state complexity out loud** when solving a problem in an interview — it signals you're thinking about trade-offs, not just getting to a working answer.
- **Common "aha" traps:** mutating a `List` while iterating over it with a for-each (`ConcurrentModificationException`), using mutable objects as `HashMap` keys, and forgetting `TreeMap`/`TreeSet` require `Comparable` or a `Comparator`.

---

*Reference guide compiled for placement and technical interview preparation.*
