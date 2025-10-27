package cs3500.marblesolitaire.view;

import cs3500.marblesolitaire.controller.ControllerFeatures;

/**
 * This interface represents a GUI view for the game of marble solitaire.
 */
public interface MarbleSolitaireGuiView {
  /**
   * Refresh the screen. Redraws screen whenever something is updated
   */
  void refresh();

  /**
   * Display a message in an area of the GUI.
   * @param message the message to be displayed
   */
  void renderMessage(String message);

  /**
   * Set the controller features that will handle user interactions.
   * @param features the controller features
   */
  void setFeatures(ControllerFeatures features);
}
