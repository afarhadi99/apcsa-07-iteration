# Trace Tables (S34 homework)

Trace each program with a table **before** you run it. Write the exact output, with spaces and line breaks.

## Program 1

```java
int n = 3;
while (n < 40) {
    n = n * 2 + 1;
    System.out.print(n + " ");
}
System.out.println("done");
```

**Trace table** (add columns and rows as you need them)

| Variable: | Variable: | Output |
|---|---|---|
| | | |

**Exact output:**

```

```

**After running it:** right / wrong. If wrong, why?


## Program 2

```java
int sum = 0;
for (int i = 12; i >= 3; i -= 3) {
    sum += i;
    System.out.println(i + " " + sum);
}
```

**Trace table** (add columns and rows as you need them)

| Variable: | Variable: | Output |
|---|---|---|
| | | |

**Exact output:**

```

```

**After running it:** right / wrong. If wrong, why?


## Program 3

```java
String s = "program";
String out = "";
for (int i = 0; i < s.length(); i += 2) {
    out = s.substring(i, i + 1) + out;
}
System.out.println(out);
```

**Trace table** (add columns and rows as you need them)

| Variable: | Variable: | Output |
|---|---|---|
| | | |

**Exact output:**

```

```

**After running it:** right / wrong. If wrong, why?


## Program 4

```java
int value = 5273;
int count = 0;
while (value > 0) {
    if (value % 10 > 2) {
        count++;
    }
    value = value / 10;
}
System.out.println(count + " " + value);
```

**Trace table** (add columns and rows as you need them)

| Variable: | Variable: | Output |
|---|---|---|
| | | |

**Exact output:**

```

```

**After running it:** right / wrong. If wrong, why?


## Program 5 (nested)

```java
for (int r = 1; r <= 3; r++) {
    for (int c = r; c <= 4; c++) {
        System.out.print(c);
    }
    System.out.println("!");
}
```

**Trace table** (add columns and rows as you need them)

| Variable: | Variable: | Output |
|---|---|---|
| | | |

**Exact output:**

```

```

**How many times does the inner body run?**

**After running it:** right / wrong. If wrong, why?


## Program 6 (nested)

```java
int hits = 0;
for (int i = 1; i <= 4; i++) {
    for (int j = 1; j <= 4; j++) {
        if ((i + j) % 3 == 0) {
            hits++;
        }
    }
    System.out.println(i + ":" + hits);
}
```

**Trace table** (add columns and rows as you need them)

| Variable: | Variable: | Output |
|---|---|---|
| | | |

**Exact output:**

```

```

**How many times does the inner body run?**

**After running it:** right / wrong. If wrong, why?

## My own nested-loop puzzles

### Puzzle A

```java

```

Answer:

### Puzzle B

```java

```

Answer:
