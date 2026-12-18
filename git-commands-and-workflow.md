# Git Fundamentals, Branching & Merging

Essential Git commands and daily workflow for collaborative Java full-stack development.

## 1. Initial Setup
```bash
git config --global user.name "Your Name"
git config --global user.email "you@example.com"
git config --global init.defaultBranch main
git config --list
```

## 2. Creating & Cloning Repositories
```bash
git init
git clone https://github.com/<username>/<repo>.git
```

## 3. Daily Staging & Committing
```bash
git status
git add <file>          # stage a specific file
git add .               # stage all changes
git commit -m "feat: add order management example"
git log --oneline --graph --decorate
```

## 4. Branching & Merging
```bash
git branch                          # list branches
git checkout -b feature/streams     # create and switch to a branch
git switch -c feature/sql-practice  # modern alternative

git switch main
git merge feature/streams           # merge feature branch into main
git branch -d feature/streams       # delete merged branch
```

## 5. Remotes & Syncing
```bash
git remote -v
git remote add origin https://github.com/<username>/<repo>.git
git push -u origin main
git pull origin main
git fetch --all
```

## 6. Undoing & Stashing Changes
```bash
git restore <file>                  # discard unstaged working-tree edits
git restore --staged <file>         # unstage a file
git stash push -m "wip: refactor"   # temporarily save uncommitted work
git stash pop                       # restore stashed work
```
