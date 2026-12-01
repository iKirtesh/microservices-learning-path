# Most Asked Microservices Interview Questions

## Beginner / Full Stack
1. What is the difference between monolith and microservices?
2. What is an API Gateway?
3. How do services discover each other?
4. What is service registry (Eureka)?

## Intermediate / SDE
5. Explain the Saga pattern with an order example.
6. What is a circuit breaker and when do you use it?
7. How do you handle a distributed transaction?
8. What is eventual consistency?
9. How do you make an API idempotent?

## Senior / SDE 3
10. How do you decide service boundaries?
11. What is the outbox pattern and why is it needed?
12. How would you debug a request that failed across multiple services?
13. When would you merge two microservices?
14. Explain choreography vs orchestration in Saga.
15. What are the main failure modes of microservices?

## Answers (Key Points)
- **Saga:** Local transactions + compensating actions. No 2PC.
- **Circuit breaker:** Stops calling a failing service to prevent cascade.
- **Outbox:** Write event to DB in same transaction, then publish reliably.
- **Idempotency:** Same request processed multiple times gives the same result.
