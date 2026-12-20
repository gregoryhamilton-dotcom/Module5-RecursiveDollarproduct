collectDollarBills: Uses recursion to collect totalNeeded (5) double values into an array, validating each token with hasNextDouble() and discarding bad tokens with scanner.next().

multiplyDollarBillsRecursive: Recurses across bills until index == bills.length (returning 1.0), then multiplies each bill on the way back up.

main: Uses try-with-resources to close Scanner and prints the result formatted to two decimal places ($%.2f).
