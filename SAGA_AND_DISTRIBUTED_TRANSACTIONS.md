# Distributed Transactions & Saga Pattern

> [!NOTE]
> You cannot use a normal ACID transaction across services that have separate databases.

## Why 2PC is avoided
- Locks are held for a long time
- Coordinator is a single point of failure
- Many external services do not support prepare/commit

## Saga Pattern
A sequence of **local transactions**. If one step fails, run **compensating transactions** to undo previous steps.

### Example — Order Placement
1. Reserve inventory (Inventory service)
2. Charge payment (Payment service)
3. Create shipment (Shipping service)

If step 3 fails → refund payment + release inventory.

## Choreography vs Orchestration
| Style | How it works | When to use |
|-------|--------------|-------------|
| Choreography | Services publish events; others react | Simple flows |
| Orchestration | Central orchestrator coordinates steps | Complex flows with many conditions |

## Interview questions
**What happens if compensation itself fails?**  
You need retries, dead-letter queues, and manual reconciliation processes.

## Practice
Draw the full Saga for an e-commerce checkout and list every compensation.
