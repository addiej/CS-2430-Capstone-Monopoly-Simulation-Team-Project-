# Monopulator – Test Plan

## Objective

Verify that the Monopoly simulator correctly implements movement, card effects, jail strategies, landing probabilities, and data collection.

## Functional Tests

| Test | Expected Result |
|---|---|
| Dice rolling | Each die produces values between 1 and 6. |
| Board movement | Player position remains between 0 and 39. |
| Board wraparound | Movement beyond square 39 returns to the beginning of the board. |
| Three consecutive doubles | Player is sent to Jail. |
| Go to Jail | Player moves to square 10. |
| Movement cards | Player moves to the appropriate destination. |
| Empty deck | Discarded cards are shuffled into the draw pile. |
| Get Out of Jail Free | Card is held until used and returned to its deck. |
| Strategy A | Player leaves Jail immediately on the next turn. |
| Strategy B | Player attempts doubles for up to three turns before leaving on the fourth turn. |

## Data Verification

- Confirm that 20 independent simulations are completed.
- Confirm that 80 datasets are generated.
- Verify that each dataset contains 40 board squares.
- Verify that landing counts sum to the number of simulated turns.
- Verify that landing percentages total approximately 100%.
- Confirm that Go to Jail has zero final landings.
- Compare landing distributions between both strategies.
- Examine whether results stabilize as the number of turns increases.

## Observed Results

The program successfully completed 20 million simulated turns and reported 80 datasets. Strategy A recorded zero failed jail turns, while Strategy B recorded 607,935 failed jail turns.

Both strategies consistently identified the same five most frequently occupied squares across their ten largest simulation runs.

Individual functional edge cases require additional isolated testing.
