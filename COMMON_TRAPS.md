# Common Microservices Interview Traps

> [!WARNING]
> These topics eliminate the most candidates.

## 1. Shared Database
Services that read/write the same tables are not independent. This creates a distributed monolith.

## 2. Synchronous Call Chains
A → B → C → D. One slow service makes the whole request slow or fail. Prefer async where possible.

## 3. Retry Storms
Blind retries without exponential backoff and jitter can take down a recovering service.

## 4. Missing Idempotency
Retries can create duplicate orders, payments, or notifications. Always design for duplicate messages.

## 5. No Observability
Without distributed tracing (correlation ID, Zipkin/Jaeger), debugging production issues is nearly impossible.

## 6. Wrong Service Boundaries
Services that always change together or call each other constantly should probably be one service.

## 7. 2PC as Default Answer
Two-phase commit does not scale for microservices. Prefer Saga + compensation.

## Interview questions
Be ready to explain the failure mode and the correct pattern for each trap above.
