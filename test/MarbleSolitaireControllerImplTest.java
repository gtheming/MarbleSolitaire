import static org.junit.Assert.*;

import cs3500.marblesolitaire.controller.MarbleSolitaireController;
import cs3500.marblesolitaire.controller.MarbleSolitaireControllerImpl;
import cs3500.marblesolitaire.model.hw02.MarbleSolitaireModel;
import cs3500.marblesolitaire.view.MarbleSolitaireView;
import java.io.IOException;
import java.io.StringReader;
import org.junit.Test;


public class MarbleSolitaireControllerImplTest {

  /**
   * A mock view that captures calls to renderBoard and renderMessage.
   */
  private static class MockView implements MarbleSolitaireView {
    private final StringBuilder log = new StringBuilder();

    @Override
    public void renderBoard() throws IOException {
      // Simulate rendering the board as "BOARD"
      log.append("BOARD");
    }

    @Override
    public void renderMessage(String message) throws IOException {
      log.append(message);
    }

    //Returns everything that was "rendered".
    String getLog() {
      return log.toString();
    }
  }

  /**
   * A mock model that tracks whether the game is over, reports a score,
   * and records the move parameters.
   */
  private static class MockModel implements MarbleSolitaireModel {
    private boolean firstCheck = false;
    int score = 0;
    int[] lastMove = null;

    @Override
    public boolean isGameOver() {
      // Return false once, then true
      if (!firstCheck) {
        firstCheck = true;
        return false;
      }
      return true;
    }

    @Override
    public int getScore() {
      return score;
    }

    @Override
    public void move(int fromRow, int fromCol, int toRow, int toCol)
        throws IllegalArgumentException {
      this.lastMove = new int[] {fromRow, fromCol, toRow, toCol};
    }

    // Unused methods stubbed for interface compliance
    @Override
    public int getBoardSize() {
      return 0;
    }

    @Override
    public cs3500.marblesolitaire.model.hw02.MarbleSolitaireModelState.SlotState getSlotAt(
        int r, int c) {
      return null;
    }
  }

  //Test that inputting "q" immediately quits the game and renders the correct output.
  @Test
  public void testQuitImmediately() {
    MockModel mockModel = new MockModel();
    mockModel.score = 5;
    MockView mockView = new MockView();
    Readable input = new StringReader("q");

    MarbleSolitaireController controller =
        new MarbleSolitaireControllerImpl(mockModel, mockView, input);
    controller.playGame();

    String expected =
        "BOARD\n" +
            "Score: 5\n" +
            "Game quit!\n" +
            "State of game when quit:\n" +
            "BOARD\n" +
            "Score: 5\n";
    assertEquals(expected, mockView.getLog());
    // Ensure move was never called
    assertNull(mockModel.lastMove);
  }

   //Test that a single valid move is passed to the model and the game ends correctly.
  @Test
  public void testSingleMoveThenGameOver() {
    MockModel mockModel = new MockModel();
    mockModel.score = 10;
    MockView mockView = new MockView();
    Readable input = new StringReader("2 4 4 4");

    MarbleSolitaireController controller =
        new MarbleSolitaireControllerImpl(mockModel, mockView, input);
    controller.playGame();

    // Check that the move was called with zero-based indices
    assertArrayEquals(new int[] {1, 3, 3, 3}, mockModel.lastMove);

    String expected =
        "BOARD\n" +
            "Score: 10\n" +
            "Game over!\n" +
            "BOARD\n" +
            "Score: 10\n";
    assertEquals(expected, mockView.getLog());
  }
}
