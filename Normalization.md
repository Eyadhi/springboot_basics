# Database Normalization - Complete Notes

## What is Normalization?

Normalization is the process of organizing data in a database to:

* Reduce data redundancy (duplicate data)
* Improve data consistency
* Eliminate update, insert, and delete anomalies
* Improve database design

---

# Functional Dependency (FD)

A functional dependency shows the relationship between attributes.

```
A → B
```

Means:

> If two rows have the same value of **A**, then they must have the same value of **B**.

Example:

```
StudentID → StudentName
```

Knowing the StudentID uniquely determines the StudentName.

---

# Composite Functional Dependency

```
AB → C
```

Means:

The combination of **A and B** determines **C**.

Neither A alone nor B alone is sufficient.

---

# Candidate Key

A Candidate Key is:

> The smallest set of attributes that can uniquely identify every tuple (row).

Properties:

* Uniquely identifies every row.
* Minimal (no unnecessary attributes).

Example

```
Relation:
R(A,B,C,D)

FDs

AB → C
C → D
```

Closure

```
AB+
= AB
→ C
→ D

= ABCD
```

Therefore

```
Candidate Key = AB
```

---

# Super Key

A Super Key is any set of attributes that uniquely identifies a row.

Example

Candidate Key

```
AB
```

Super Keys

```
AB
ABC
ABD
ABCD
```

Every Candidate Key is a Super Key.

But not every Super Key is a Candidate Key.

---

# Prime Attribute

A Prime Attribute is an attribute that belongs to at least one Candidate Key.

Example

Candidate Key

```
AB
```

Prime Attributes

```
A
B
```

---

# Non-Prime Attribute

Any attribute not present in any Candidate Key.

Example

```
Candidate Key = AB

Non-prime = C,D,E
```

---

# Proper Subset

A Proper Subset contains some but not all attributes of a set.

Example

Candidate Key

```
ABC
```

Proper Subsets

```
A
B
C
AB
AC
BC
```

ABC itself is NOT a proper subset.

---

# Attribute Closure

Attribute Closure is used to determine Candidate Keys.

Notation

```
A+
```

means

All attributes that can be determined using A.

Example

```
FD

A → B
B → C
```

Then

```
A+
= A
→ B
→ C

= ABC
```

---

# First Normal Form (1NF)

## Rule

* Every attribute must contain atomic values.
* No multivalued attributes.
* No repeating groups.

Wrong

| Student | Courses   |
| ------- | --------- |
| Alice   | Java, SQL |

Correct

| Student | Course |
| ------- | ------ |
| Alice   | Java   |
| Alice   | SQL    |

---

# Second Normal Form (2NF)

## Rule

Must satisfy:

* 1NF
* No Partial Dependency

A relation violates 2NF only when:

* Candidate Key is composite.
* A non-prime attribute depends on part of the Candidate Key.

Example

Candidate Key

```
AB
```

FD

```
A → D
```

Diagram

```
AB
│
A
│
▼
D
```

Here

* A is part of Candidate Key.
* D is non-prime.

Therefore

```
A → D
```

is a Partial Dependency.

Highest NF = 1NF

---

# Partial Dependency

Definition

A non-prime attribute depends on a proper subset of a composite Candidate Key.

Checklist

```
Is Left Side a Proper Subset of Candidate Key?

YES

↓

Is Right Side Non-prime?

YES

↓

Partial Dependency
```

Example

Candidate Key

```
ABC
```

FD

```
AB → D
```

AB is a proper subset.

D is non-prime.

Therefore

Partial Dependency.

---

# Third Normal Form (3NF)

## Rule

Must satisfy:

* 2NF
* No Transitive Dependency

---

# Transitive Dependency

A non-prime attribute determines another non-prime attribute.

Example

Candidate Key

```
AB
```

FD

```
AB → C
C → D
```

Diagram

```
AB
│
▼
C
│
▼
D
```

D depends on C instead of directly on AB.

Therefore

```
AB → C → D
```

This is a Transitive Dependency.

---

# Difference Between Partial and Transitive Dependency

## Partial Dependency

```
Candidate Key

AB

↓

A

↓

D
```

Part of key determines a non-prime attribute.

Violates

```
2NF
```

---

## Transitive Dependency

```
Candidate Key

AB

↓

C

↓

D
```

Non-prime determines another non-prime.

Violates

```
3NF
```

---

# BCNF

Rule

For every Functional Dependency

```
X → Y
```

X must be a Super Key.

BCNF is stricter than 3NF.

---

# Steps to Solve Any Normalization Problem

## Step 1

Find Candidate Keys.

Use Attribute Closure.

---

## Step 2

Find Prime Attributes.

Attributes present in Candidate Keys.

---

## Step 3

Find Non-prime Attributes.

Remaining attributes.

---

## Step 4

Check 2NF.

Ask

```
Does a non-prime attribute depend on only part of a composite Candidate Key?
```

If Yes

```
Not in 2NF
```

---

## Step 5

Check 3NF.

Ask

```
Does a non-prime attribute determine another non-prime attribute?
```

If Yes

```
Not in 3NF
```

---

## Step 6

Check BCNF.

Ask

```
Is every determinant a Super Key?
```

If No

```
Not BCNF
```

---

# Example 1

Relation

```
R(A,B,C,D)
```

FD

```
AB → C
A → D
```

Candidate Key

```
AB
```

Prime

```
A
B
```

Non-prime

```
C
D
```

```
A → D
```

Partial Dependency

Highest NF

```
1NF
```

---

# Example 2

Relation

```
R(A,B,C,D)
```

FD

```
AB → C
C → D
```

Candidate Key

```
AB
```

Prime

```
A
B
```

Non-prime

```
C
D
```

```
C → D
```

Transitive Dependency

Highest NF

```
2NF
```

---

# Memory Tricks

## Candidate Key

Smallest attribute set that identifies every row.

---

## Prime Attribute

Present in any Candidate Key.

---

## Non-prime Attribute

Not present in any Candidate Key.

---

## Partial Dependency

Part of Candidate Key

↓

Non-prime

↓

Not in 2NF

---

## Transitive Dependency

Non-prime

↓

Non-prime

↓

Not in 3NF

---

## Super Key

Candidate Key + Extra Attributes

Example

```
Candidate Key = AB

Super Keys

AB
ABC
ABD
ABCD
```

---

# Exam Shortcut

### Candidate Key

Find attributes not appearing on RHS.

They must be included in every Candidate Key.

---

### 2NF

Check only for Partial Dependency.

```
Part of Composite Key

↓

Non-prime
```

---

### 3NF

Check only for Transitive Dependency.

```
Non-prime

↓

Non-prime
```

---

### BCNF

Every determinant must be a Super Key.

---

# One-Line Revision

* **Candidate Key** → Smallest unique identifier.
* **Super Key** → Candidate Key + extra attributes.
* **Prime Attribute** → Part of any Candidate Key.
* **Non-prime Attribute** → Not in any Candidate Key.
* **Proper Subset** → Part of a Candidate Key.
* **Partial Dependency** → Proper subset → Non-prime (violates 2NF).
* **Transitive Dependency** → Non-prime → Non-prime (violates 3NF).
* **BCNF** → Every determinant is a Super Key.
