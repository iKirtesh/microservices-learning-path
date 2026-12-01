# Resilience Patterns

## Circuit Breaker
Stops calling a failing service after a threshold of failures. Prevents cascading failures.

**States:** Closed → Open → Half-Open

## Retry
Retry transient failures with **exponential backoff + jitter**. Never retry forever.

## Timeout
Always set timeouts. A missing timeout can exhaust threads.

## Bulkhead
Isolate resources (thread pools) so one slow dependency does not starve others.

## Fallback
Return a cached value or a graceful degradation message when the circuit is open.

## Interview questions
**Why is a simple retry dangerous?**  
It can create a retry storm that overloads a recovering service.

**How do Circuit Breaker and Retry work together?**  
Retry first for transient errors. If failures continue, the circuit breaker opens and stops further calls.
