# ShopCentral · batch of December 2026 · sessions 1 to 8, free and public

This is the team repository of the December 2026 batch of the **ShopCentral Full-Stack Java Engineering
Pathway**. It holds one thing: the ShopCentral backend as this batch builds it, session by session, the way a
product team builds software. Every change arrives through a ticket, a branch, a pull request, a review and a
green build, including the trainer's.

> **This repository is public.** Anyone can read it and fork it; you need no invitation. You work in
> your own fork and open pull requests from it. Only the trainer merges.

---

## The batch's repositories

The pathway is split across repositories, so each participant has the ones they joined, and nothing ahead.

| Repository | Sessions | Access |
|---|---|---|
| [`shopcentral-dec-2026-foundations`](https://github.com/deesha-tech/shopcentral-dec-2026-foundations) | CJ-01 to CJ-08: the first eight sessions | Public |
| `shopcentral-dec-2026-core` | Stage 1, ShopCentral Core: CJ-09 to CJ-20 | Private, participants of Stage 1 |
| `shopcentral-dec-2026-api` | Stage 2, ShopCentral API | Private, participants of Stage 2 |
| `shopcentral-dec-2026-services` | Stage 3, ShopCentral Services | Private, participants of Stage 3 |
| `shopcentral-dec-2026-storefront` | Stage 4, ShopCentral Storefront | Private, participants of Stage 4 |
| `shopcentral-dec-2026-production` | Stage 5, ShopCentral Production | Private, participants of Stage 5 |
| `shopcentral-dec-2026-cloud` | Stage 6, ShopCentral Cloud | Private, participants of Stage 6 |

Each repository starts from where the batch finished the one before it: its first commit is that code, with no
history. A private repository is opened to you by invitation when you join its stage.

---

## What is in here

| Path | What it is | Who changes it |
|---|---|---|
| `pom.xml`, `mvnw`, `.mvn/`, `src/`, `http/` | The backend: the course starter of the current session, grown live, lab by lab | The trainer, live; you, through homework |
| `SETUP.md` | Set up your machine: Git, Java 17, an editor, and the first build | The trainer |
| `participants/` | One file per participant, written in your first pull request | You, your own file only |
| `docs/review-checklist.md` | What a reviewer checks, and how to write a review comment | The trainer |
| `.github/` | Ticket templates, the pull-request template, the build, the code owners | The trainer |

`main` always builds. It is exactly where the course is: after session CJ-03, `main` is CJ-03 finished, plus the
homework the batch chose to merge.

**Where the course material is.** The session guides are on the Deesha learning portal, under your batch. The
code you start each session from is this repository's `main`: the trainer brings every session's starting point
in before the session (a pull request labelled `setup`), so you update your fork and continue. This repository
is where the team's work lands.

---

## How we work

### 1. Every change starts as a ticket

A ticket is a GitHub issue made from one of three templates:

- **Lab ticket** (label `lab`): one per lab. The trainer opens it on the projector at the start of the lab. It
  says who wants what and why, and lists the acceptance criteria the lab's tests check.
- **Homework ticket** (label `homework`): one or two per session. Each says what to build, the acceptance
  criteria, the definition of done and the files you may touch.
- **Bug report** (label `bug`): something on `main` does not work as the ticket promised.

### 2. Every change is made on a branch

Nobody commits to `main`: you have read access, and the trainer too goes through a pull request. Branch names say the session, the ticket and, for homework, who:

| Work | Branch | Example |
|---|---|---|
| A live lab (trainer) | `<session>/lab-<n>-<topic>` | `cj-01/lab-4-sku` |
| Bringing in the next session's starter (trainer) | `<session>/setup` | `cj-02/setup` |
| Homework | `<session>/hw-<n>-<topic>-<your-github-username>` | `cj-01/hw-2-gtin-asharao` |
| Your participant file | `cj-01/hw-1-participant-<your-github-username>` | `cj-01/hw-1-participant-asharao` |

Lower case, words joined with hyphens, no spaces.

### 3. Commit messages

```text
CJ-01 Lab 4: add a Sku value object that rejects bad input

A SKU arrives trimmed, upper case and in the agreed format, or not at all, so no
other class checks it again. SkuTest is enabled and green.

Closes #4
```

- **Subject line:** the session and lab or homework (`CJ-02 HW 1:`), then what the commit does, in the
  imperative ("add", "fix", "refuse"), at most 72 characters, no full stop.
- **Body (optional for small commits):** why, not how. The diff already shows how.
- **`Closes #<issue>`** on the last line, so merging closes the ticket.

### 4. Every change is a pull request

Push your branch and open a pull request into `main`. The template asks four things: what changed, which ticket,
how you tested it, and a short checklist. A pull request needs:

1. **A green build.** GitHub Actions runs `./mvnw -B verify` on Java 17 for every pull request and every push to
   `main` (`.github/workflows/build.yml`). The team's rule: a red build is never merged.
2. **Reviews.** Homework pull requests get **two peer reviews** from the batch (see below) and the trainer's
   approval. The trainer's live pull requests are reviewed by the room, out loud.
3. **No unresolved conversations.**

### 5. Reviews

Read [`docs/review-checklist.md`](docs/review-checklist.md) before your first review. In short: check the
acceptance criteria, read the tests first, run the build if you are unsure, and write comments that say what
you saw, why it matters and what you suggest. Be kind and be specific.

**Who reviews your homework:** the authors of the **next two** homework pull requests for the same ticket, by
pull-request number (the last two wrap round to the first). If the next author has not opened one yet, take the
one after. Approve when every checklist item holds; otherwise choose *Comment* and say what is missing.

### 6. Who merges

**Only the trainer merges.** This is the team's rule, kept by the trainer: a pull request needs the trainer's approval (the trainer is the
code owner) and a green build.

- **Live lab pull requests** are merged by the trainer during the session, once the build is green.
- **Your participant file** (CJ-01 homework 1) is merged for everyone, because every file is different.
- **Feature homework** is merged **once per ticket**: the trainer shortlists two or three pull requests, the
  batch discusses them in the next session's opening ("why this one?"), the best is merged with the label
  `merged-solution`, and the others are closed with a thank-you and one review comment each. A closed pull
  request is not a failed one; it was reviewed, discussed and learned from.

### 7. Keeping your fork in step

`main` here grows every session. Before you start a homework, bring your fork's `main` up to date.

**In the browser:** open your fork on GitHub, click **Sync fork** above the file list, then **Update branch**.

**On the command line** (once: `git remote add upstream https://github.com/deesha-tech/shopcentral-dec-2026-foundations.git`):

```bash
git switch main
git fetch upstream
git merge --ff-only upstream/main
git push origin main
git switch -c cj-02/hw-1-net-quantity-<your-github-username>
```

If `merge --ff-only` refuses, you committed on `main` by mistake. Move the work to a branch first:
`git switch -c my-work`, then `git switch main && git reset --hard upstream/main`.

---

## First time here?

1. Set up your machine with [`SETUP.md`](SETUP.md) before the first session: a checklist, about 30 minutes.
2. Read [`CONTRIBUTING.md`](CONTRIBUTING.md): your first pull request, step by step, in the browser or on the
   command line.
3. Open your participant-file pull request (CJ-01 homework 1). It is the first thing that lands in this
   repository with your name on it.

## Build it yourself

```bash
./mvnw verify            # Windows: mvnw.cmd verify
```

JDK 17 or newer. From session CJ-13 the build also needs PostgreSQL: `docker compose up -d --wait` first, as the
session guide explains. The build in GitHub Actions does that step for you.
