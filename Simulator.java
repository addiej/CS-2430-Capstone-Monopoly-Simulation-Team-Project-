/*
 * Team Name: Monopulator
 * Team Members: [Insert all team members]
 * Course: CS 2430-502
 * Project: Programming Project 4 - Fall 2026
 * Capstone: Monopoly Simulation
 */

package monopulator;

import java.util.*;

import java.io.*;

import java.nio.file.*;

public class Simulator {

	/*
	 * Array of names for properties on board
	 * 
	 * Go Starts at Array 0
	 *
	 */
	static final String[] NAMES = { "GO", "Mediterranean Avenue", "Community Chest", "Baltic Avenue", "Income Tax",
			"Reading Railroad", "Oriental Avenue", "Chance", "Vermont Avenue", "Connecticut Avenue",
			"Jail / Just Visiting", "St. Charles Place", "Electric Company", "States Avenue", "Virginia Avenue",
			"Pennsylvania Railroad", "St. James Place", "Community Chest", "Tennessee Avenue", "New York Avenue",
			"Free Parking", "Kentucky Avenue", "Chance", "Indiana Avenue", "Illinois Avenue", "B&O Railroad",
			"Atlantic Avenue", "Ventnor Avenue", "Water Works", "Marvin Gardens", "Go to Jail", "Pacific Avenue",
			"North Carolina Avenue", "Community Chest", "Pennsylvania Avenue", "Short Line", "Chance", "Park Place",
			"Luxury Tax", "Boardwalk" };

	/*
	 * 
	 * Like names but stores the type for each value
	 *
	 * NAMES[5] is Reading Railroad. TYPES[5] is Railroad.
	 */
	static final String[] TYPES = { "GO", "Property", "Community Chest", "Property", "Tax", "Railroad", "Property",
			"Chance", "Property", "Property", "Jail", "Property", "Utility", "Property", "Property", "Railroad",
			"Property", "Community Chest", "Property", "Property", "Free Parking", "Property", "Chance", "Property",
			"Property", "Railroad", "Property", "Property", "Utility", "Property", "Go to Jail", "Property", "Property",
			"Community Chest", "Property", "Railroad", "Chance", "Property", "Tax", "Property" };

	// this is for data collection
	static final int[] CHECKPOINTS = { 1000, 10000, 100000, 1000000 };

	/*
	 * Runs, collects and exports data for simulation
	 */

	public static void main(String[] args) throws IOException {
		//changed line so code work with Java 8 in IDE
		Path out = Paths.get("output");
		Files.createDirectories(out);

		/*
		 * 2 dimensional arrays, averages collect the averages for each square in strategy
		 */
		double[][] averages = new double[2][40];
		int[][] topFive = new int[2][40];
		long[] waits = new long[2];

		PrintWriter all = new PrintWriter(out.resolve("all_datasets.csv").toFile());

		all.println("strategy,run,turns,index,square,type,count,percentage");

		
		for (Strategy s : Strategy.values()) {

		    int strategyIndex;

		    if (s == Strategy.A) {
		        strategyIndex = 0;
		    } else {
		        strategyIndex = 1;
		    }

			for (int run = 1; run <= 10; run++) {

				System.out.println("Strategy " + s + " - Run " + run);

				// Fixed seed, if random is nessicary un comment
				// long seed = System.nanoTime();
				// and comment line below
				long seed = 2026120300L + 100L * strategyIndex + run;
				Game g = new Game(s, seed);

				for (int n : CHECKPOINTS) {

					while (g.turns < n) {
						g.turn();
					}

					String filename = s + "_run" + run + "_n" + n + ".csv";

					PrintWriter one = new PrintWriter(out.resolve(filename).toFile());

					one.println("index,square,type,count,percentage");

					for (int i = 0; i < 40; i++) {

						double percentage = 100.0 * g.counts[i] / n;

						String row = String.format( "%d,%s,%s,%d,%.4f", i, NAMES[i], TYPES[i], g.counts[i],
								percentage);

						one.println(row);
						all.println(s + "," + run + "," + n + "," + row);
					}

					one.close();
				}

				// Calculate average landings
				double[] percentages = new double[40];

				for (int i = 0; i < 40; i++) {

					percentages[i] = 100.0 * g.counts[i] / g.turns;

					averages[strategyIndex][i] += percentages[i] / 10;
				}

				Integer[] order = rankSquares(percentages);

				for (int i = 0; i < 5; i++) {
					topFive[strategyIndex][order[i]]++;
				}

				waits[strategyIndex] += g.jailTurns;
			}
		}

		all.close();

		// comparisons

		PrintWriter comparison = new PrintWriter(out.resolve("comparison.csv").toFile());

		comparison.println("index,square,A_percent,B_percent,A_top5_runs,B_top5_runs");

		for (int i = 0; i < 40; i++) {

			comparison.printf("%d,%s,%.4f,%.4f,%d,%d%n", i, NAMES[i], averages[0][i], averages[1][i],
					topFive[0][i], topFive[1][i]);
		}

		comparison.close();

		PrintWriter summary = new PrintWriter(out.resolve("summary.txt").toFile());

		summary.println("MONOPOLY SIMULATION RESULTS");
		summary.println("Total turns: 20,000,000");
		summary.println("Total datasets: 80");

		// top 5
		for (Strategy s : Strategy.values()) {

			int k = s.ordinal();
			Integer[] order = rankSquares(averages[k]);

			summary.println("\nStrategy " + s + ":");

			for (int j = 0; j < 5; j++) {

				int i = order[j];

				summary.printf("%d. %s: %.4f%% (%d/10 runs)%n", j + 1, NAMES[i], averages[k][i],
						topFive[k][i]);
			}

			summary.println("Failed Jail turns: " + waits[k]);
		}


		double difference = 0;

		for (int i = 0; i < 40; i++) {
			difference += Math.abs(averages[0][i] - averages[1][i]);
		}

		difference /= 2;

		summary.println("\nDistribution comparison:");

		summary.printf("Strategy A Jail: %.4f%%%n", averages[0][10]);
		summary.printf("Strategy B Jail: %.4f%%%n", averages[1][10]);
		summary.printf("Total variation distance: %.4f%n", difference);


		summary.close();

	System.out.println(new String(Files.readAllBytes(out.resolve("summary.txt"))));
	}

	static Integer[] rankSquares(double[] percentages) {

		Integer[] order = new Integer[40];

		for (int i = 0; i < 40; i++) {
			order[i] = i;
		}

		Arrays.sort(order, (a, b) -> Double.compare(percentages[b], percentages[a]));

		return order;
	}

}
