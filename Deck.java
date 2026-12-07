/*
 * Team Name: Monopulator
 * Team Members: [Insert all team members]
 * Course: CS 2430-502
 * Project: Programming Project 4 - Fall 2026
 * Capstone: Monopoly Simulation
 */

package monopulator;
import java.util.*;


/*
  * represents a deck of cards.
  *
  * Each game creates one Chance and Community Chest card
  */
 public class Deck {

     final Random rng;


     final ArrayDeque<Card> draw = new ArrayDeque<>();

     final ArrayList<Card> discard = new ArrayList<>();

     // get out of jail card, right now it's not held
     boolean heldFree = false;

     /*
      * 
      * Deck Constructor, if true build chance, else build community hest
      * 
      */
     Deck(Random rng, boolean chance) {

         this.rng = rng;

         if (chance) {

             discard.addAll(Arrays.asList(
                 Card.GO,
                 Card.ILLINOIS,
                 Card.CHARLES,
                 Card.READING,
                 Card.BOARDWALK,
                 Card.RAILROAD,
                 Card.RAILROAD,
                 Card.UTILITY,
                 Card.BACK_THREE,
                 Card.JAIL,
                 Card.FREE
             ));

         } else {

             discard.addAll(Arrays.asList(
                 Card.GO,
                 Card.JAIL,
                 Card.FREE
             ));
         }

         /*
          * decks contain 16 cards, money cards are nothing
          *
          */
         while (discard.size() < 16) {
             discard.add(Card.NOTHING);
         }

         refill();
     }

     /*
      * Randomize order
      * Transfer back to draw
      * Empty discard
      */

     void refill() {


         Collections.shuffle(discard, rng);

         draw.addAll(discard);

         discard.clear();
     }

     /*
      * Draw Function
      * 
      * if no cards call the refill function
      * draw the first card in draw
      * if the card is the get out of jail, switch heldFree to true. otherwise add to discard
      * 
      * @return card
      */
     Card take() {

         // If no cards remain, reshuffle the discards.
         if (draw.isEmpty()) {
             refill();
         }

         // Remove the first card from the draw pile.
         Card card = draw.removeFirst();

         if (card == Card.FREE) {

             // Keep the free card until it is used.
             // Do not put it into the discard pile.
             heldFree = true;

         } else {

             // All other cards enter the discard pile.
             discard.add(card);
         }

         return card;
     }

     /*
      * Return true or false if get out of jail is free, if true add back to draw
      */
     boolean useFree() {

         if (!heldFree) {
             return false;
         }

         // The player no longer possesses the card.
         heldFree = false;

         // Return the used card to its original deck.
         draw.addLast(Card.FREE);

         return true;
     }
 }
