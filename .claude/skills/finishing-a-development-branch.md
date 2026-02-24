---
name: finishing-a-development-branch
description: Use when development work is complete and ready to be finalized - verify, present options, execute, cleanup
---

# Finishing a Development Branch

## Overview

Structured workflow for completing development work.

**Announce at start:** "I'm using the finishing-a-development-branch skill to wrap up this work."

## The Process

```
Verify tests -> Present options -> Execute choice -> Clean up
```

## Step 1: Verify Tests

- Run the FULL test suite
- ALL tests must pass before proceeding
- If tests fail: fix them first, do NOT proceed

## Step 2: Determine Base Branch

- Check what branch this work was based on
- Identify the target for merge/PR

## Step 3: Present Options

Present exactly these four options:

1. **Merge locally** - Integrate changes back to the base branch
2. **Push and create PR** - Share work for review
3. **Keep as-is** - Preserve the branch for later
4. **Discard** - Permanently delete the work (requires typed confirmation)

## Step 4: Execute Choice

### Option 1: Merge locally
- Merge branch into base branch
- Verify tests pass on merged result
- Clean up worktree

### Option 2: Push and create PR
- Push branch to remote
- Create pull request
- Keep worktree (user may need it for PR feedback)

### Option 3: Keep as-is
- Do nothing
- Keep worktree intact
- Branch available for future work

### Option 4: Discard
- Require typed confirmation ("discard")
- Delete branch
- Clean up worktree

## Critical Rules

**Never:**
- Proceed with failing tests
- Merge without verifying tests on the result
- Delete work without explicit confirmation
- Clean up worktrees when keeping branches (Options 2-3)
- Ask open-ended questions like "What should I do next?"
- Skip the four-option format

## Integration

- Called by subagent-driven-development after task completion
- Called by executing-plans after batch completion
- Pairs with verification-before-completion for final checks
