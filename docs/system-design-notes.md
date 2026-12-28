# System design for testers

Senior SDET interviews often have a system design round, and real test strategy depends on the design: you
cannot test a cache, a queue or a load balancer well without knowing what it promises. These notes cover the
building blocks, what each one promises, and **how you would test it**. Lessons 30 to 32 cover the smaller,
class-level design (SOLID, patterns, low-level design); this page is the big picture.

## How to answer a design question

1. **Requirements.** Ask what the system must do (functional) and how well (users, requests a second, latency,
   availability, data size). Write the numbers down.
2. **Estimate.** Requests a second at peak, storage a year, read to write ratio. Rough is fine.
3. **API and data.** The main endpoints and the main tables or documents.
4. **High-level design.** Clients, load balancer, services, databases, caches, queues. Draw the boxes.
5. **Deep dive.** The one or two hard parts: hot keys, consistency, failure handling.
6. **Trade-offs.** Say what you gave up and why.
7. **Testing and monitoring.** The part testers add: what you would test, measure and alert on.

## Building blocks, and how to test each one

| Block | What it promises | How a tester checks it |
| --- | --- | --- |
| Load balancer | spreads requests over healthy servers; removes a server that fails its health check | stop one server during a load test (k6) and watch errors and latency; check the health endpoint; check sticky sessions if the app needs them |
| Horizontal scaling | more servers give more throughput | load test at 1, 2 and 4 instances; the curve should rise until the database or another shared part limits it |
| Cache (Redis, CDN) | fast reads; data may be stale for its time to live (TTL) | first read slow, second fast; change the data and check when the new value shows; test with the cache down (the app must still work, slower) |
| Database replication | reads from replicas; replicas lag a little | write then read at once: does the app read its own write? Test failover to a replica |
| Sharding | data split by a key over several databases | queries that cross shards; a hot key (one customer with most traffic); re-sharding without data loss |
| Message queue (Kafka, RabbitMQ) | decouples producer and consumer; at-least-once delivery | duplicate messages must not double-charge (idempotency); consumer down for an hour then catching up; message order per key; dead-letter queue for poison messages |
| Rate limiter | refuses requests above a rate with HTTP 429 | a burst up to the limit passes, the next is refused, and requests pass again after the window (lesson 32's `RateLimiterExample`) |
| Circuit breaker | stops calling a failing service and fails fast | make the dependency fail (WireMock delay or 500) and check the fallback answer and the recovery |
| Idempotency key | the same request twice has one effect | send the same payment request twice with one key; one charge, the same answer |
| API gateway | one entry point: auth, routing, rate limits | requests without a token, with an expired token, to an unknown route |
| Search index | eventually consistent copy of the data | a new item shows in search within the agreed time; deleted items disappear |
| Object storage and CDN | files served close to the user | upload, download, cache headers, signed URLs that expire |

## Ideas to know by name

- **CAP theorem.** When the network splits, a system chooses between consistency (everyone sees the same data)
  and availability (everyone gets an answer). Payments usually choose consistency; a social feed, availability.
- **Consistency models.** Strong, read-your-own-writes, eventual. Test the one the system claims, with a write
  followed by reads from different places.
- **Latency percentiles.** p50 is the typical user, p95 and p99 are the unhappy ones. Thresholds in k6 should be
  on p95 or p99, not the average.
- **Availability numbers.** 99.9% allows about 8.8 hours down a year; 99.99% about 53 minutes.
- **Back-pressure and timeouts.** Every call to another service needs a timeout; test what happens when it
  passes.
- **Observability.** Logs, metrics and traces. A test failure in a microservice system is found faster with a
  trace id in the test report.

## Practice: classic questions with a testing angle

| Question | The testing angle interviewers like |
| --- | --- |
| Design a URL shortener | collisions, custom aliases, expiry, redirects (301 or 302), the read-heavy load |
| Design a rate limiter | the boundaries: exactly at the limit, a burst, many servers sharing one limit |
| Design a payment system | idempotency, double submits, refunds, reconciliation, PCI data never in logs |
| Design a notification service | retries, duplicates, user preferences, quiet hours, a provider that is down |
| Design a test execution platform | parallel runs, flaky test detection, artefacts storage, results dashboard |

## Reading list

The bookmarked lists these notes started from, worth reading in full:

- [awesome-system-design-resources](https://github.com/ashishps1/awesome-system-design-resources) by
  Ashish Pratap Singh (GPL-3.0): articles, videos and books on every block above.
- [awesome-low-level-design](https://github.com/ashishps1/awesome-low-level-design) (GPL-3.0): design patterns
  and low-level design problems, the source of lessons 30 to 32's topic list.

The text and tables on this page are written for this repository; nothing is copied from those lists.
