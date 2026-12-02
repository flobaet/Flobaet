# Software factory

`/factory run` builds every open GitHub issue labeled `factory` through
intake → spec → build → gate → review → approve, one PR per issue. State is in
`.claude/agents/factory/jobs/` (gitignored); `.claude/agents/factory/scripts/job` is its only writer. Checks:
`.claude/agents/factory/scripts/checks.sh`. Dashboard: `cd .claude/agents/factory && python3 -m http.server`, then
open http://localhost:8000/dashboard.html.

Each job works in its own git worktree, a full checkout of the repo at
`.worktrees/<job-id>` (gitignored). A tool run from the repo root that doesn't
read `.gitignore` sees those copies too; exclude `.worktrees/` in its config.
