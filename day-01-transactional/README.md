# Day 1 - @Transactional

## Topic
Spring Boot @Transactional

## What I learned

`@Transactional` is used to execute multiple database operations as a single transaction.

If an unchecked exception occurs, Spring rolls back the transaction.

## Example

I created a simple banking application.

The operation:

1. Withdraw ₹100 from one account.
2. Deposit ₹100 into another account.

Both operations should succeed together.

## Rollback Example

Initial state:

Account 1 = ₹1000  
Account 2 = ₹500

If withdrawal happens but an exception occurs before deposit:

Account 1 = ₹1000  
Account 2 = ₹500

The withdrawal is rolled back because of `@Transactional`.

## API

```text
POST /api/bank/deposit?from=1&to=2