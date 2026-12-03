# Design Rules (Version 1)

1. The total is the first thing on the Home screen.
2. Adding a debt takes two fields and one tap to save.
3. Paid debts leave the list.
4. A debt is never removed by accident — it only leaves when marked paid.

# Validation Rules

- Name: required, trimmed, max 40 characters.
- Amount: required, greater than 0, entered as decimal, stored as cents.
- Invalid input shows an inline error and does not save.

# Screens

- Home: total card (USD + KHR totals) at top, list of unpaid debts, FAB (+).
- Add Debt: name field, amount field, currency toggle (USD/KHR), Save button.

# Color Palette (fintech)

- Navy `#0F172A` — background
- Navy light `#1E293B` — cards
- Emerald `#10B981` — primary accent / amounts / FAB
- Royal blue `#2563EB` — secondary accent (KHR total)
- White `#FFFFFF` — primary text
- Muted `#94A3B8` — secondary text
