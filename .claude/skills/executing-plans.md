---
name: executing-plans
description: Use when implementing a written development plan through batched task execution with review checkpoints
---

# Executing Plans

## Overview

Execute pre-written development plans through structured batch execution with review checkpoints.

**Announce at start:** "I'm using the executing-plans skill to implement this plan."

## The Process

### Step 1: Load and Review

- Read the plan fully before starting
- Identify any concerns or ambiguities
- Raise issues BEFORE starting implementation
- Never start if you have unresolved questions

### Step 2: Execute Batch

- Work through tasks in batches (default: 3 tasks per batch)
- For each task:
  1. Mark task as in-progress
  2. Follow the plan's steps exactly
  3. Run all verification commands specified
  4. Verify tests pass before moving on
  5. Commit after each task
- Track progress explicitly

### Step 3: Report

- After each batch, share results
- Include: what was done, what passed, any issues found
- Wait for feedback before continuing

### Step 4: Continue

- Apply any feedback from review
- Execute next batch
- Repeat until all tasks complete

### Step 5: Complete

- Verify all tasks are done
- Run full test suite
- Use finishing-a-development-branch skill to wrap up

## Critical Rules

**STOP immediately when hitting blockers:**
- Missing dependency
- Test fails unexpectedly
- Instruction unclear
- Architecture concern

**Never:**
- Guess when blocked - ask for clarification
- Skip verification steps
- Implement on main/master without explicit user consent
- Continue past failing tests
- Deviate from the plan without discussion

## Integration

**Required skills:**
- verification-before-completion: Verify all work before claiming done
- test-driven-development: Follow TDD for each task
- finishing-a-development-branch: Complete the work properly
