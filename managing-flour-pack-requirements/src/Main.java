public class Main {
    static void main(String[] args) {
        System.out.println(canPack(1,0,5));
    }
    public static boolean canPack(int bigCount, int smallCount, int goal){

                if (bigCount < 0 || smallCount < 0 || goal < 0) {
                    return false;
                }

                int bigBagsToUse = Math.min(bigCount, goal / 5);

                int remaining = goal - (bigBagsToUse * 5);

                return smallCount >= remaining;
            }
        }
        /*
        * # Managing Flour Pack Requirements With Limited Bucket Sizes

## Problem Description
Write a method named `canPack` that determines whether it is possible to create a package containing exactly the required amount of flour (`goal`) using two types of bags:

- **Big Bags:** Each bag contains 5 kg.
- **Small Bags:** Each bag contains 1 kg.

The method should return `true` if the required amount can be achieved using full bags only, otherwise return `false`.

## Solution Approach

1. Check if any parameter is negative. If so, return false.
2. Use `Math.min()` to determine the maximum number of big bags that can be used without exceeding the goal.
3. Calculate the remaining kilos after using the big bags.
4. Check whether the available small bags are enough to cover the remaining amount.

## Java Concepts Used
- Methods and Parameters
- Conditional Statements (if)
- Boolean Return Values
- Math.min()
- Integer Division (/)
- Comparison Operators (>=)

## Example

**Input:**
java
canPack(2, 2, 11);


**Output:**
java
true


**Explanation:**

- 2 big bags = 10 kg.
- 1 small bag = 1 kg.
- Total = 11 kg.

Therefore, the required amount can be achieved using full bags.
        * */