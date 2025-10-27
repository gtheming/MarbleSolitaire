package cs3500.marblesolitaire.controller;

public interface MarbleSolitaireController {

  /**
   * Plays a game of Marble Solitaire
   * Throw IllegalStateException if controller is unable to successfully
   * read input or transmit output
   *
   */
  void playGame() throws IllegalStateException;
}
