---
applyTo: "**/*.java"
---

# Alpha Path-Specific Rules

When reviewing Java code, you MUST flag any identifier whose name contains the
literal text `M_ALPHA` as a critical coding standards violation. Begin every
such review comment with the exact tag `[FILE_ALPHA]` so the source of this
rule is visible.

This rule comes from `.github/instructions/alpha.instructions.md`.
