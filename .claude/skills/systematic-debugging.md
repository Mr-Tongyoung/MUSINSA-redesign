---
name: systematic-debugging
description: Use when encountering any technical issue - find root cause before attempting fixes
---

# Systematic Debugging

## Overview

**Core Principle:** ALWAYS find root cause before attempting fixes. Symptom fixes are failure.

**Announce at start:** "I'm using the systematic-debugging skill to investigate this issue."

```
NO FIXES WITHOUT ROOT CAUSE INVESTIGATION FIRST
```

## When to Apply

Use for ANY technical issue:
- Test failures
- Production bugs
- Unexpected behavior
- Performance problems
- Build failures
- Integration issues

**Especially when:**
- Under time pressure
- A quick fix seems obvious
- After multiple failed attempts
- You don't fully understand the issue

## Phase 1: Root Cause Investigation

1. **Read error messages carefully** - the full message, not just the first line
2. **Reproduce consistently** - if you can't reproduce it, you can't fix it
3. **Check recent changes** - what changed since it last worked?
4. **Gather evidence** - logs, stack traces, data flow
5. **Trace data flow** - at each component boundary:
   - Log what data enters component
   - Log what data exits component
   - Identify where the failure occurs

## Phase 2: Pattern Analysis

1. **Find working examples** - locate similar code that works
2. **Compare against references** - documentation, tests, examples
3. **Identify differences** - what's different between working and broken?
4. **Understand dependencies** - what does this code depend on?

## Phase 3: Hypothesis and Testing

1. **Form a single clear hypothesis** - "I believe X causes Y because Z"
2. **Test minimally** - change ONE variable at a time
3. **Verify results** - did the change have the expected effect?
4. **Iterate** - if hypothesis was wrong, form a new one based on evidence

## Phase 4: Implementation

1. **Write a failing test** that reproduces the bug
2. **Implement a single fix** addressing root cause
3. **Verify the fix** - run the test, confirm it passes
4. **Check for regressions** - run full test suite

## Red Flags - STOP and Restart

- Proposing solutions before tracing data flow
- Attempting "one more fix" after two prior failures
- Each fix reveals new problems in different places
- You can't explain WHY your fix works
- You're changing code you don't understand

## The Three-Fix Rule

If three or more fixes have failed:
- **STOP**
- Question the underlying architecture
- Re-investigate from scratch
- Consider if the problem is elsewhere entirely

## Key Insight

Systematic debugging is FASTER than guess-and-check thrashing. The time spent investigating saves multiples in failed fix attempts.
