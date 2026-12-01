# Role-Specific Interview Preparation — Microservices

> [!NOTE]
> Microservices questions appear in Full Stack, SDE, and Senior SDE interviews. Depth increases with level.

## Full Stack Developer
**Focus:** How services communicate, API design, basic resilience, frontend integration

**Most asked:**
- Monolith vs Microservices
- API Gateway role
- Service discovery
- REST vs messaging
- Basic error handling between services
- Authentication across services (JWT)

**Where people get stuck:**
- Not knowing when microservices are overkill
- Shared database anti-pattern
- Cascading failures

## SDE 1 / SDE 2
**Focus:** Design patterns, data consistency, resilience, practical implementation

**Most asked:**
- Database per service
- Saga pattern (choreography vs orchestration)
- Circuit breaker, retry, timeout
- Event-driven architecture
- Idempotency
- CAP theorem

**Where people get stuck:**
- Explaining why 2PC is bad for microservices
- Compensation logic in Saga
- Handling partial failures

## Senior SDE (SDE 3 / Staff)
**Focus:** Trade-offs, production failures, observability, boundaries, scaling

**Most asked:**
- How to split services (DDD, bounded contexts)
- Distributed tracing
- Eventual consistency and reconciliation
- Outbox pattern
- When to merge services back
- Failure modes and blast radius

**Where people get stuck:**
- Distributed monolith
- Choosing sync vs async incorrectly
- Not discussing observability

## Common Across All Levels
| Topic | Difficulty | Common Trap |
|-------|------------|-------------|
| Shared database | High | Treating it as normal |
| Circuit breaker | High | No fallback strategy |
| Saga | High | Forgetting compensation |
| Retries | Medium | Retry storms |
| Idempotency | Medium | Duplicate processing |

## Practice Recommendation
1. Draw the request flow for an order placement.
2. Explain what happens when payment fails.
3. Always mention observability and failure handling.
