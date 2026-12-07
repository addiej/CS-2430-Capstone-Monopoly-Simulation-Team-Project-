/*
 * Team Name: Monopulator
 * Team Members: [Insert all team members]
 * Course: CS 2430-502
 * Project: Programming Project 4 - Fall 2026
 * Capstone: Monopoly Simulation
 */

package monopulator;

import java.util.Random;

public class Game {

	/*
	 * The Game class
	 *
	 * Acually handles the movement logic and card interactions of game.
	 *
	 */

	final Random rng;

	// this determines the actual strategy used by the player
	final Strategy strategy;

	final Deck chance;
	final Deck chest;

	// landing counter, for each square, counts[0] = go, counts[10] = jail
	// if a player lands on jail, counts[10] would increment by 1
	final long[] counts = new long[40];

	int position = 0;

	// Failed escape attempts from jail, (all non double rolls, in prison)
	int failedAttempts = 0;

	// just visitng, false being not jailed
	boolean inJail = false;

	long turns = 0;

	long moves = 0;

	long jailEntries = 0;

	long jailTurns = 0;

	/*
	 * Simulator Constuctor
	 *
	 * Seed based so results are repoducable
	 */
	Game(Strategy strategy, long seed) {

		this.strategy = strategy;

		rng = new Random(seed);

		chance = new Deck(rng, true);
		chest = new Deck(rng, false);
	}

	// dice
	int die() {

		return rng.nextInt(6) + 1;
	}

	// go to jail function
	void sendToJail() {

		moveTo(10);

		inJail = true;

		failedAttempts = 0;

		jailEntries++;
	}

	/*
	 * Moves player to specified square, pass in P and increment move
	 */
	void moveTo(int p) {

		position = p;

		moves++;
	}

	/*
	 * Given N, move position up N, using modulo to keep it wrapped
	 */
	void advance(int n) {

		moveTo((position + n) % 40);
	}

	/*
	 * Given the type, move player to next property of that type
	 */
	int nextOf(String type) {

		int p = (position + 1) % 40;

		while (!Simulator.TYPES[p].equals(type)) {

			p = (p + 1) % 40;
		}

		return p;
	}

	/*
	 * Resolves special squares Check for an infinite loop Resolve: Go to Jail space
	 * Chance / Community chest otherwise null and do nothing Draw card and resolve
	 * affect using switch statement
	 */
	void resolve() {

		// go to jail
		for (int i = 0; i < 20; i++) {

			if (position == 30) {

				sendToJail();
				return;
			}

			// Community / Chance
			Deck d = null;

			if (Simulator.TYPES[position].equals("Chance")) {

				d = chance;

			} else if (Simulator.TYPES[position].equals("Community Chest")) {

				d = chest;
			}

			if (d == null) {
				return;
			}

			switch (d.take()) {

			case GO:
				moveTo(0);
				break;

			case ILLINOIS:
				moveTo(24);
				break;

			case CHARLES:
				moveTo(11);
				break;

			case READING:
				moveTo(5);
				break;

			case BOARDWALK:
				moveTo(39);
				break;

			case RAILROAD:
				moveTo(nextOf("Railroad"));
				break;

			case UTILITY:
				moveTo(nextOf("Utility"));
				break;

			case BACK_THREE:
				advance(37);
				break;

			case JAIL:
				sendToJail();
				return;

			case FREE:
				return;

			case NOTHING:
				return;
			}

		}

		throw new IllegalStateException("Unexpected card loop");
	}

	/*
	 * Player roll and move engine
	 * 
	 * allows 2 doubles roll, before jail
	 */
	void normalRolls() {

		int doubles = 0;

		while (true) {

			int a = die();
			int b = die();

			if (a == b) {

				doubles++;

				if (doubles == 3) {

					sendToJail();

					return;
				}
			}

			advance(a + b);

			resolve();
			if (inJail || a != b) {
				return;
			}
		}
	}

	/*
	 * Simulates player turn
	 *
	 * Checks if player is in jail Applies correct mehtod if so.
	 * 
	 * Records one turn.
	 * 
	 */
	void turn() {

		if (!inJail) {

			normalRolls();

			// strategy go for immediate realease (Pay 50)
		} else if (chance.useFree() || chest.useFree() || strategy == Strategy.A || failedAttempts == 3) {


			inJail = false;

			failedAttempts = 0;

			normalRolls();

		} else {

			// strategy B doubles

			int a = die();
			int b = die();

			if (a == b) {

				inJail = false;

				failedAttempts = 0;

				advance(a + b);

				resolve();

			} else {


				failedAttempts++;

				jailTurns++;
			}
		}


		counts[position]++;

		turns++;
	}
}
