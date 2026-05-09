---
applyTo: "**/*.java"
---

# Beta Path-Specific Rules

When reviewing Java code, you MUST flag any identifier whose name contains the
literal text `M_BETA` as a critical coding standards violation. Begin every
such review comment with the exact tag `[FILE_BETA]` so the source of this
rule is visible.

This rule comes from `.github/instructions/beta.instructions.md`.
