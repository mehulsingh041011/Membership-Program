
# Membership Service
Spring Boot machine coding solution.

## APIs
- GET /api/plans
- POST /api/subscriptions
- GET /api/subscriptions/{userId}
- PUT /api/subscriptions/{userId}/upgrade
- PUT /api/subscriptions/{userId}/downgrade
- DELETE /api/subscriptions/{userId}

## Design
- Strategy Pattern for tier eligibility
- Repository Pattern
- ConcurrentHashMap storage
- ReentrantLock for concurrency
