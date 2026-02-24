---
name: test-driven-development
description: Use when writing code - write tests before implementation, watch them fail, then make them pass
---

# Test-Driven Development (TDD)

## Overview

TDD emphasizes writing tests before implementation code.

**Announce at start:** "I'm using the test-driven-development skill."

## The Iron Law

```
NO PRODUCTION CODE WITHOUT A FAILING TEST FIRST
```

If you didn't watch the test fail, you don't know if it tests the right thing.
If code was written before tests, delete it and reimplement from scratch.

## The Red-Green-Refactor Cycle

### 1. RED: Write a minimal failing test
- One behavior per test
- Clear, descriptive test name
- Shows desired API/behavior

### 2. Verify RED: Confirm test fails
- Run the test
- Confirm it fails for the RIGHT reason
- Wrong failure reason = wrong test

### 3. GREEN: Write simplest code to pass
- Minimal implementation only
- No extra features
- No premature optimization

### 4. Verify GREEN: Confirm test passes
- Run the test
- Confirm it passes
- Confirm no other tests broke

### 5. REFACTOR: Clean up while green
- Improve code quality
- Remove duplication
- Keep tests passing throughout

## Good Test Characteristics

- **Minimal:** One behavior per test
- **Clear:** Descriptive names indicating what's being tested
- **Intent-showing:** Demonstrates desired API using real code
- **Independent:** Tests don't depend on each other
- **Fast:** Quick execution for rapid feedback

## Common Rationalizations to Reject

| Excuse | Reality |
|--------|---------|
| "I'll write tests after" | You won't, and they'll be worse |
| "Already manually tested" | Manual testing isn't repeatable |
| "Too simple to test" | Simple code still breaks |
| "Just a refactor" | Refactors need test safety nets |
| "Tests slow me down" | Tests speed you up long-term |
| "Deadline pressure" | Bugs from no tests cost more time |

## Verification Checklist

Before completing work:
- [ ] Every new function has a test
- [ ] Each test was watched failing first
- [ ] Failures occurred for expected reasons
- [ ] Minimal code was written to pass tests
- [ ] All tests pass with clean output

## Testing Anti-Patterns to Avoid

- **Testing mock behavior instead of real code:** Verify actual component functionality, not that mocks exist
- **Test-only methods in production code:** Keep test utilities separate from production classes
- **Incomplete mock data:** Mock the COMPLETE data structure as it exists in reality
- **Neglecting integration tests:** Unit tests alone are insufficient
- **Misunderstood mocking:** Understand dependencies before mocking them

**Bottom Line:** Production code -> test exists and failed first. Otherwise -> not TDD.
