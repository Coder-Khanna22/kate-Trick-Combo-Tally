# 🛹 Skate Trick Combo Tally

A minimal single-file Java Swing desktop app that lets you tally skate trick combos with live scoring and multipliers.

---

## Features

| Feature | Details |
|---|---|
| **Trick Buttons** | Ollie (100), Kickflip (250), Heelflip (250), Grind (400), 360 Flip (500), Nollie (150), Manual (200), Varial Flip (350) |
| **Multiplier** | Select `1x`, `2x`, or `3x` before hitting a trick to scale its points |
| **Live Score** | Running combo total updates instantly on every trick press |
| **Reset** | Clears score, multiplier, and status message back to zero |

---

## Requirements

- Java 8 or higher (JDK)

---

## Run

```bash
# Compile
javac TrickComboTally.java

# Run
java TrickComboTally
```

---

## File

```
TrickComboTally.java   ← single runnable file, no dependencies
```

---

## Scoring Example

| Action | Points |
|---|---|
| Kickflip | +250 pts |
| Set 3x multiplier | — |
| Grind | +1200 pts (400 × 3) |
| **Combo Total** | **1450 pts** |
