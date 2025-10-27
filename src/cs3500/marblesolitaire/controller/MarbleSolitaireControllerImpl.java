package cs3500.marblesolitaire.controller;

import cs3500.marblesolitaire.model.hw02.MarbleSolitaireModel;
import cs3500.marblesolitaire.view.MarbleSolitaireView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class MarbleSolitaireControllerImpl implements MarbleSolitaireController {
  private final MarbleSolitaireModel model;
  private final MarbleSolitaireView view;
  private final Readable input;

  public MarbleSolitaireControllerImpl(MarbleSolitaireModel model, MarbleSolitaireView view,
      Readable input) throws IllegalArgumentException {
    if (model == null || view == null || input == null) {
      throw new IllegalArgumentException("Argument cannot be null");
    }
    this.model = model;
    this.view = view;
    this.input = input;
  }

  @Override
  public void playGame() throws IllegalStateException {
    Scanner sc = new Scanner (input);
    String inp;
    String token = "";
    ArrayList<Integer> move = new ArrayList<>();

    while (!this.model.isGameOver()) {
      try {
        this.view.renderBoard();
        this.view.renderMessage("\n");
        this.view.renderMessage("Score: " + this.model.getScore() + "\n");
      } catch (IOException e) {
        throw new IllegalStateException("Failed to transmit output", e);
      }

      move.clear();
      while (move.size() < 4) {
        if (!sc.hasNext()) throw new IllegalStateException("Input ended unexpectedly");
        String tok = sc.next();
        if (tok.equalsIgnoreCase("q")) { handleQuit(); return; }

        try {
          int v = Integer.parseInt(tok);
          if (v <= 0) throw new NumberFormatException();
          move.add(v);
        } catch (NumberFormatException nfe) {
          try {
            this.view.renderMessage("Invalid input. Please enter a positive integer.\n");
          } catch (IOException e) {
            throw new IllegalStateException("Failed to render input", e);
          }
        }
      }


      try {
        this.model.move(move.get(0) - 1, move.get(1) - 1, move.get(2) - 1, move.get(3) - 1);
      } catch (IllegalArgumentException iae) {
        try {
          this.view.renderMessage("Invalid move. Play again. " + iae.getMessage() + "\n");
        } catch (IOException e) {
          throw new IllegalStateException("Failed to render input", e);
        }
        continue;
      }
    }

    try {
      this.view.renderMessage("Game over!\n");
      this.view.renderBoard();
      this.view.renderMessage("\n");
      this.view.renderMessage("Score: " + model.getScore() + "\n");
    }
    catch (IOException e) {
      throw new IllegalStateException("Failed to transmit output", e);
    }
  }

  private void handleQuit() throws IllegalStateException {
    try {
      this.view.renderMessage("Game quit!\n");
      this.view.renderMessage("State of game when quit:\n");
      this.view.renderBoard();
      this.view.renderMessage("\n");
      this.view.renderMessage("Score: " + this.model.getScore() + "\n");
    } catch (IOException ioe) {
      throw new IllegalStateException("Failed to render input", ioe);
    }
  }
}
