#!/usr/bin/env bash
set -euo pipefail
# Run from a copy of the public source. Signing material is never staged.
cd "$(dirname "$0")/.."
gh auth status >/dev/null
if [ ! -d .git ]; then
  git init -b main
  git add .
  git commit -m 'Implement Pulse Fit Android and Wear OS with GitHub updates'
fi
if ! git show-ref --verify --quiet refs/heads/dev; then git branch dev; fi
if ! gh repo view rafaelbazzolini/app-pulse-fit >/dev/null 2>&1; then
  gh repo create rafaelbazzolini/app-pulse-fit --public --description 'Pulse Fit for Android and Wear OS' --source=. --remote=origin
fi
if ! git remote get-url origin >/dev/null 2>&1; then
  git remote add origin https://github.com/rafaelbazzolini/app-pulse-fit.git
fi
test "$(git remote get-url origin)" = 'https://github.com/rafaelbazzolini/app-pulse-fit.git' || { echo 'Verify the origin URL before pushing.'; exit 1; }
git push -u origin main
git push -u origin dev
echo 'Branches uploaded. Publish the signed APKs and catalog.json in release v0.2.0 before testing updates.'
