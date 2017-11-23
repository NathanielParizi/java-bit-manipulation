# Bit manipulation in Java

## Single Number with XOR

When one number appears once and every other number appears twice, XOR all the values. Equal values cancel because x ^ x equals zero, and x ^ 0 equals x. XOR is associative and commutative, so the pairs can occur in any order.

## Test and clear a bit

Bit indices run from 0 (least significant) through 31 (sign bit). Shifting 1 left by the index creates a mask. Testing uses AND with the mask. Clearing uses AND with its complement. For 13 (binary 1101), bit 2 is set. Clearing it gives 9 (binary 1001).

## Count set bits

The expression `value & (value - 1)` clears the lowest set bit. For 13, the successive values are 12, 8, and 0, so the count is 3. The method counts all 32 bits of a Java int, including the sign bit for negative values.

## Big O complexity

| Operation | Time | Auxiliary space |
| --- | --- | --- |
| Find the single number in n entries | O(n) | O(1) |
| Test or clear one bit | O(1) | O(1) |
| Count set bits | O(1) for a 32-bit int, with one iteration per set bit | O(1) |

## Run

```sh
javac BitManipulation.java
java BitManipulation
```

Expected output

```text
4
true
9
3
```
