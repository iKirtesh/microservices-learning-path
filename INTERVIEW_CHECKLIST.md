# Interview Checklist — Microservices (All Levels)

## Fundamentals
- [ ] Monolith vs Microservices (pros/cons)
- [ ] When NOT to use microservices
- [ ] Service boundaries and bounded contexts
- [ ] Database per service

## Communication
- [ ] Sync (REST/gRPC) vs Async (events)
- [ ] API Gateway
- [ ] Service Discovery
- [ ] Event-driven architecture

## Data & Consistency
- [ ] Why shared DB is bad
- [ ] Saga (choreography vs orchestration)
- [ ] Compensation transactions
- [ ] Outbox pattern
- [ ] Eventual consistency
- [ ] Idempotency

## Resilience
- [ ] Circuit breaker
- [ ] Retry with exponential backoff + jitter
- [ ] Timeout
- [ ] Bulkhead
- [ ] Fallback

## Observability & Production
- [ ] Distributed tracing
- [ ] Centralized logging
- [ ] Health checks
- [ ] Correlation ID

## Senior Topics
- [ ] CAP theorem in practice
- [ ] CQRS and Event Sourcing
- [ ] Service mesh (optional)
- [ ] How to debug a failing request across 5 services

## Practice
Design an e-commerce checkout flow and explain every failure case.
