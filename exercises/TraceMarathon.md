# Hand-Tracing Marathon (S37)

Draw a trace table for each program: one column per variable, plus an **Output** column. Do not run anything until step 6.

Programs 1 to 6 are done in class. Programs 7 and 8 are yours.

## Program 1

```java
int x = 2;
while (x < 50) {
    x = x * x;
}
System.out.println(x);
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## Program 2

```java
int n = 1;
while (n < 3) {
    n += 4;
    System.out.print(n + " ");
}
System.out.println(n);
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## Program 3

```java
int c = 0, s = 0;
for (int i = 1; i <= 20; i++) {
    if (i % 4 == 0 || i % 6 == 0) {
        c++;
        s += i;
    }
}
System.out.println(c + " " + s);
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## Program 4

```java
String w = "banana";
int k = 0;
for (int i = 0; i < w.length() - 1; i++) {
    if (w.substring(i, i + 1).equals("a")
        && w.substring(i + 1, i + 2).equals("n")) {
        k++;
    }
}
System.out.println(k);
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## Program 5

```java
for (int r = 1; r <= 3; r++) {
    for (int c = 3; c > r; c--) {
        System.out.print("#");
    }
    System.out.println(r);
}
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## Program 6

```java
int p = 0;
for (int i = 1; i <= 4; i++) {
    for (int j = i; j <= 4; j += 2) {
        p++;
    }
}
System.out.println(p);
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## Program 7

```java
int t = 0;
for (int i = 10; i > 0; i -= 3) {
    t += i;
}
System.out.println(t);
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## Program 8

```java
int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
for (int i = 1; i <= 5; i++) {
    int v = (i * 37) % 20;
    if (v < lo) lo = v;
    if (v > hi) hi = v;
}
System.out.println(lo + " " + hi);
```

**Trace table**

| | | | Output |
|---|---|---|---|
| | | | |

**Exact output:**

**Mark one:** right first try / fixed / still lost

**If you missed it, what did you assume?**


## My still-lost list

- 
