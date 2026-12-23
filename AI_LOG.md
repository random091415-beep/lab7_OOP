# AI Usage Log

## Date: 2026-12-20

**Course:** Object-Oriented Programming  
**Assignment:** Lab 07 - Data Structure Design and Implementation  
**AI Tool:** Microsoft 365 Copilot (GPT-5)

---

## 1. Purpose of AI Usage

AI was used to understand Java Generics, Collections Framework,
and the implementation of the Set interface using HashMap.

AI also helped explain methods, review code, and create test cases.

---

## 2. AI Interaction History

### Prompt 1: Understanding Lab 07

**Prompt:**
What are the requirements for Lab 07?

**AI Response:**
- Explained the requirements of Lab 07.
- Implement the Set interface using HashMap.
- Create Lab07.java to test the implementation.
- Follow the import restrictions.

**Outcome:**
Understood the assignment requirements.

---

### Prompt 2: Understanding Lecture 07

**Prompt:**
Summarize the lecture slides and explain the concepts.

**AI Response:**
- Explained Parametric Polymorphism.
- Explained Generics and Type Parameters.
- Explained Java Collections Framework.
- Compared List, Set, and Map.
- Explained covariance and contravariance.

**Outcome:**
Gained a better understanding of the concepts required for Lab 07.

---

### Prompt 3: Starting the Implementation

**Prompt:**
How should I start implementing Lab 07?

**AI Response:**
- Suggested creating mySet.java and Lab07.java.
- Explained implements Set<E>.
- Explained using HashMap<E, Boolean> to store elements.

**Outcome:**
Created the basic structure of mySet<E>.

---

### Prompt 4: Abstract Methods

**Prompt:**
Which abstract methods must be implemented?

**AI Response:**
Listed the required methods from Set<E>:
- size()
- isEmpty()
- contains()
- iterator()
- toArray()
- toArray(T[] a)
- add()
- remove()
- containsAll()
- addAll()
- retainAll()
- removeAll()
- clear()

**Outcome:**
Identified the methods required for compilation.

---

### Prompt 5: remove()

**Prompt:**
How do I implement remove()?
Is my implementation correct?

**AI Response:**
- Explained HashMap.containsKey().
- Explained HashMap.remove().
- Reviewed the implementation.

**Outcome:**
Implemented remove() to return true when an element is removed.

---

### Prompt 6: clear()

**Prompt:**
Is my clear() implementation correct?

**AI Response:**
Confirmed that map.clear() removes all stored elements.

**Outcome:**
Completed clear().

---

### Prompt 7: iterator()

**Prompt:**
How do I implement iterator(), and what does it do?

**AI Response:**
- Explained Iterator<E>.
- Explained hasNext() and next().
- Suggested using map.keySet().iterator().

**Outcome:**
Implemented iterator() using HashMap keys.

---

### Prompt 8: containsAll()

**Prompt:**
Explain containsAll() and how to implement it.

**AI Response:**
- Explained checking every element in a Collection.
- Demonstrated using a for-each loop.
- Explained when to return true or false.

**Outcome:**
Implemented containsAll().

---

### Prompt 9: addAll()

**Prompt:**
Explain addAll() and how to implement it.

**AI Response:**
- Explained Collection<? extends E>.
- Suggested reusing add().
- Explained tracking changes using a boolean variable.

**Outcome:**
Implemented addAll().

---

### Prompt 10: removeAll()

**Prompt:**
Is my removeAll() implementation correct?

**AI Response:**
- Reviewed the implementation.
- Explained how to reuse remove().
- Suggested handling the case c == this.

**Outcome:**
Implemented removeAll() with handling for self-removal.

---

### Prompt 11: retainAll()

**Prompt:**
Explain retainAll() and how to implement it.

**AI Response:**
- Explained retaining only matching elements.
- Explained Iterator.remove().
- Explained avoiding concurrent modification during iteration.

**Outcome:**
Implemented retainAll().

---

### Prompt 12: Code Review

**Prompt:**
Review my complete mySet<E> implementation.

**AI Response:**
- Reviewed all implemented methods.
- Identified strengths and possible improvements.
- Explained optional methods such as toArray().
- Discussed equals() and hashCode().

**Outcome:**
Reviewed the implementation and identified improvements.

---

### Prompt 13: Testing

**Prompt:**
Create test cases for all methods.

**AI Response:**
- Generated Lab07.java test examples.
- Demonstrated method calls.
- Explained expected results.

**Outcome:**
Received test cases for the implemented methods.

---

### Prompt 14: Simplified Testing

**Prompt:**
Create simpler tests that display the results of each method.

**AI Response:**
- Simplified Lab07.java.
- Used System.out.println() to display results.
- Organized tests by method.

**Outcome:**
Prepared a simple console-based test program.

---

## 3. Summary of AI Contributions

AI assisted with:

1. Understanding Lab 07 requirements.
2. Learning Java Generics and Collections.
3. Understanding the Set interface.
4. Explaining individual methods.
5. Reviewing Java implementations.
6. Identifying possible improvements.
7. Generating test examples.

---

## 4. Student Contributions

I worked on implementing mySet<E> using HashMap.

I wrote and reviewed methods including:
- remove()
- clear()
- containsAll()
- addAll()
- removeAll()
- retainAll()

I also reviewed the overall implementation
and requested explanations to better understand
how each method works.

---

## 5. Reflection

This lab helped me understand how Java interfaces
and generics can be used to implement data structures.

I learned how HashMap can be used to implement Set
by storing elements as keys.

I also learned how to use Iterator to access elements
and safely remove them during iteration.

AI helped me understand unfamiliar concepts,
review my code, and prepare test cases.

The implementation and test results should be
verified locally before submission.

---

## 6. AI Usage Declaration

AI was used as a learning assistant for explanations,
code examples, code review, and testing guidance.

The code was reviewed and modified during development.

No successful execution or assignment submission
was confirmed in the conversation.

