# Monopulator – Pseudocode

## Main Simulation

- Define the 40 Monopoly board squares and their types.
- Define checkpoints: 1,000, 10,000, 100,000, and 1,000,000 turns.
- FOR each jail strategy:
  - FOR each of the 10 independent runs:
    - Initialize game, random seed, decks, and landing counters.
    - FOR each checkpoint:
      - Simulate turns until the checkpoint is reached.
      - Calculate landing percentages for all 40 squares.
      - Export results to CSV files.
    - Calculate final landing percentages and rankings.
- Compare the average results of both strategies.
- Export comparison data and summary.

## Turn Engine

- IF the player is in Jail:
  - Apply the selected jail strategy.
- ELSE:
  - Roll two six-sided dice.
  - Track consecutive doubles.
  - IF three consecutive doubles occur:
    - Send player to Jail.
    - End movement.
  - OTHERWISE:
    - Advance player and wrap around the board.
    - Resolve square and card effects.
    - Roll again if doubles occurred and the player is not jailed.
- Increment the final square's landing counter.
- Increment the total turn counter.

## Jail Strategies

Strategy A:
- Use a Get Out of Jail Free card if available.
- Otherwise, leave Jail immediately.
- Resume normal movement.

Strategy B:
- Use a Get Out of Jail Free card if available.
- Otherwise, attempt to roll doubles.
- If successful, leave Jail and move.
- If unsuccessful, increment failed attempts.
- After three failed attempts, leave Jail on the fourth turn.

## Card Decks

- Initialize two decks containing 16 cards each.
- Shuffle each deck.
- Draw cards when landing on corresponding squares.
- Resolve movement effects.
- Discard used cards unless they are Get Out of Jail Free cards.
- Reshuffle discarded cards when the draw pile is empty.
- Return Get Out of Jail Free cards to their original deck after use.
