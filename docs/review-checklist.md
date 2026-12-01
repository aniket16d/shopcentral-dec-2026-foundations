# Reviewing a pull request

A review has two jobs: to find what would hurt the next person who reads or runs this code, and to help the
author get better. You are not checking whether you would have written it the same way.

Plan on 10 to 15 minutes per homework pull request. Review on GitHub: **Files changed** tab, click the `+` beside a
line to comment on it, then **Review changes** at the top right to finish with *Comment*, *Approve* or *Request
changes*.

---

## The checklist

Work through it in this order. The first two take a minute and catch most problems.

### 1. Scope

- [ ] The pull request says which ticket it closes (`Closes #N`).
- [ ] Only the files the ticket's *Files you may touch* lists are changed or added. Nothing in `target/`, no IDE
      folders, no unrelated reformatting.
- [ ] The build is green. If it is red, stop here: say so and point at the first failing test.

### 2. Tests first

Read the tests before the code. The display names are the specification.

- [ ] Every acceptance criterion in the ticket has a test you can point to.
- [ ] Test names read as sentences about behaviour (`rejectsAWrongCheckDigit`, *"rejects a mistyped digit"*), not
      `test1`.
- [ ] Each test arranges, acts once and asserts (given, when, then).
- [ ] Rules with many cases are parameterised tables, and the table includes the edges: empty, the smallest and
      largest allowed, one past each.
- [ ] A test of a failure names the exception type, not just "something was thrown".

### 3. The code

- [ ] Names say what things are in ShopCentral's words (`NetQuantity`, `pricePer`), not `data`, `helper`, `util2`.
- [ ] A value object is valid from birth: it validates in its constructor or factory, and nothing else checks
      it again.
- [ ] Nothing that can be wrong fails silently: no empty `catch`, no `null` returned for "not found" unless the
      ticket asks for it.
- [ ] Exception messages name the bad value and say what was expected.
- [ ] Money is `Money`, never `double`; rounding happens once, where the ticket says.
- [ ] The class sits in the right role: `domain` imports no `api` or `infrastructure` (`LayeringTest` checks).
- [ ] No leftover `System.out.println`, commented-out code, `TODO` or unused imports.

### 4. Try it (when you are unsure)

```bash
gh pr checkout <number> --repo deesha-tech/shopcentral-dec-2026-foundations
./mvnw verify
```

Then change one thing the tests should catch (a number in the rule, a boundary) and run the tests again. If
they stay green, that is your most useful comment.

---

## Writing a comment that helps

A good comment has three parts: **what you saw, why it matters, what you suggest.** It is about the code, not
the person, and it says how important it is.

Prefix each comment so the author knows what must change before merging:

| Prefix | Meaning |
|---|---|
| **blocking:** | Must change before merging: a wrong result, a missing criterion, a red build |
| **suggestion:** | Would be better; the author decides |
| **question:** | You do not understand something; it may be fine |
| **nit:** | Tiny and optional: a name, a blank line |
| **praise:** | Something done well. Say it; it teaches as much as a correction |

Use GitHub's **suggestion** block for a one-line fix the author can apply with one click:

````markdown
```suggestion
            throw new IllegalArgumentException("A GTIN has 8, 12, 13 or 14 digits, but '" + normalised + "' has " + length);
```
````

Finish the review with a short summary: what is good, what must change, and *Approve*, *Comment* or *Request
changes*.

---

## Good and poor comments

| Poor | Why it does not help | Good |
|---|---|---|
| "This is wrong." | Wrong how? The author has to guess. | "**blocking:** `split(₹100.00, 3)` gives three times ₹33.33, so a paisa is lost. The ticket's criterion 1 says the parts add up to the total. Could the remainder go to the first parts?" |
| "Why didn't you use a switch?" | Sounds like an accusation, and may not matter. | "**question:** Was there a reason for the `if` chain over `kind()`? With the sealed `DiscountRule` an `instanceof` chain is what Java 17 allows; I am asking only because `DiscountCalculator.label` switches on `kind()`." |
| "Bad name." | Gives no direction. | "**nit:** `calc` could be `pricePer`, which reads as the label does: *₹900.00 per kg*." |
| "LGTM" (on a pull request with no tests for half the criteria) | Approves what was not checked. | "**blocking:** I could not find a test for criterion 3 (a wrong check digit names the expected digit). The rest reads well, and the CSV table for the lengths is clear." |
| "You always forget the null check." | About the person, and "always" is never true. | "**suggestion:** `of(null)` throws a `NullPointerException` without a message. `Objects.requireNonNull(raw, \"gtin\")` would name the parameter, like `Sku.of`." |
| "I would have done it differently." | Preference without a reason. | Say nothing, or: "**suggestion:** an alternative is X, which would let you drop Y. Either works." |
| (no praise at all) | The author learns only what was wrong. | "**praise:** the boundary test with 40 and 41 characters is exactly where the bug would hide." |

## Answering a review

- Reply to every comment: fix it and say "Done in <commit>", or explain why not. Do not resolve a conversation
  someone else opened without replying.
- Push fixes to the same branch; the pull request updates itself.
- Disagreeing is fine. Give the reason, and let the trainer decide if you cannot agree.
