# Driver Assignment

Solution to the Driver Assignment programming challenge: assign delivery drivers to customer orders for the RoofTop restaurant.

## Problem in short

- `N` customers each place an order at time `O`, and delivery takes `T` minutes.
- `M` drivers are available, named D1 to DM. A driver can carry one order at a time.
- Each order goes to the **lowest-numbered driver who is free** at the time it is placed.
- If every driver is busy, the customer gets `No Food :-(`.

## Input and output

The first line is `N,M`. Each of the next `N` lines is `O,T`.

```
6,2
1,10
4,20
15,5
22,20
24,10
25,10
```

Output, one line per customer:

```
C1 - D1
C2 - D2
C3 - D1
C4 - D1
C5 - D2
C6 - No Food :-(
```

## How to run

Compile and run from the project root (adjust the source path to your layout):

```bash
javac -d out src/main/java/org/example/ConsoleApplication.java
java -cp out org.example.Application < input.txt
```

Or run `Application` from your IDE and type the input into the console.

## Approach

I keep one array, `driverAvailabilityArray`, where index `j` stores the time at which driver `D(j+1)` becomes free. All drivers start at `0`.

For each order, in order of arrival:

1. Scan the drivers from D1 upwards.
2. The first driver whose availability time is `<=` the order time takes the order.
3. That driver's availability time becomes `orderTime + travelTime`.
4. If no driver qualifies, print `No Food :-(`.

A driver is "Busy" exactly while their availability time is later than the current order time, so there is no separate status to keep in sync.

### Code structure

- `main` reads and parses the input, then prints the result.
- `assignOrders` loops over the orders and collects the output lines.
- `getOrderResponse` handles one order and updates the availability array.

Keeping the logic out of `main` and returning strings instead of printing makes it easy to test.

## Assumptions

- Orders are given in increasing order of placement time.
- A driver who finishes at time `t` is free for an order placed at time `t` (this is why the check is `>=`; the sample output requires it, since C5 at time 24 goes to D2, who finishes at 24).
- Input is well formed. Spaces after commas are tolerated.
- `M = 0` gives `No Food :-(` for every order, and `N = 0` gives no output.

## Complexity

- Time: **O(N x M)**, because each order may scan all drivers.
- Space: **O(M)** for the availability array, plus **O(N)** for the output.

This is fine when `M` is small. For large inputs, keep the free drivers in a sorted set (lowest ID first) and the busy drivers in a min-heap keyed by finish time. Before each order, move every driver whose finish time is `<=` the order time from the heap to the free set. That brings the cost down to **O(N log M)**.

## Possible extensions

- Sort orders by time instead of assuming sorted input.
- Validate input (negative times, missing lines).
- Store drivers and assignments in a database and expose the logic through a REST endpoint.
 