# Best Time to Buy and Sell Stock II

This project implements an efficient algorithm to compute the **maximum profit** from buying and selling stocks **multiple times**, given an array of daily stock prices. The solution adheres to the constraint that you must **sell before buying again** (i.e., you cannot hold more than one transaction at a time).

## 📌 Problem Overview

You are given an integer array `prices` where `prices[i]` is the price of a given stock on the `i`-th day.

- You may complete **as many transactions as you like** (i.e., buy one and sell one share multiple times).
- **You must sell the stock before you buy again.**
- The goal is to **maximize your total profit**.

> **Note**: This is the classic "Best Time to Buy and Sell Stock II" problem from LeetCode.

## 💡 Approach

The algorithm uses a **greedy strategy**:
- Traverse the price array from left to right.
- Whenever today’s price is higher than yesterday’s, **add the difference to the total profit**.
- This effectively captures **every profitable upward price movement**, which collectively yields the maximum possible profit.

**Time Complexity**: `O(n)`  
**Space Complexity**: `O(1)`

## 🧪 Example

```java
Input: prices = [7, 1, 5, 3, 6, 4]
Output: 7
Explanation:
- Buy on day 2 (price = 1), sell on day 3 (price = 5) → profit = 4
- Buy on day 4 (price = 3), sell on day 5 (price = 6) → profit = 3
- Total profit = 4 + 3 = 7