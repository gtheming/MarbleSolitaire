package cs3500.marblesolitaire.view;

import cs3500.marblesolitaire.model.hw02.MarbleSolitaireModelState;
import java.io.IOException;

/**
 * Text view for Triangle Marble Solitaire.
 * Renders rows left-padded and without trailing spaces, skipping Invalid slots.
 */
public class TriangleSolitaireTextView implements MarbleSolitaireView {
  private final MarbleSolitaireModelState game;
  private final Appendable out;

  public TriangleSolitaireTextView(MarbleSolitaireModelState game) {
    if (game == null) {
      throw new IllegalArgumentException("game cannot be null");
    }
    this.game = game;
    this.out = System.out;
  }

  public TriangleSolitaireTextView(MarbleSolitaireModelState game, Appendable out) {
    if (game == null || out == null) {
      throw new IllegalArgumentException("arguments cannot be null");
    }
    this.game = game;
    this.out = out;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    int size = game.getBoardSize();
    for (int r = 0; r < size; r++) {
      // left padding: number of leading spaces is (size - r - 1)
      for (int s = 0; s < size - r - 1; s++) {
        sb.append(" ");
      }
      // print columns 0..r (valid in triangle). Avoid trailing space.
      for (int c = 0; c <= r; c++) {
        MarbleSolitaireModelState.SlotState st = game.getSlotAt(r, c);
        if (st == MarbleSolitaireModelState.SlotState.Invalid) {
          continue; // shouldn't happen in triangle rows 0..r
        }
        if (st == MarbleSolitaireModelState.SlotState.Marble) {
          sb.append("O");
        } else if (st == MarbleSolitaireModelState.SlotState.Empty) {
          sb.append("_");
        }
        if (c < r) {
          sb.append(" ");
        }
      }
      if (r < size - 1) {
        sb.append("\n");
      }
    }
    return sb.toString();
  }

  @Override
  public void renderBoard() throws IOException {
    out.append(this.toString());
  }

  @Override
  public void renderMessage(String message) throws IOException {
    if (message == null) {
      throw new IllegalArgumentException("message cannot be null");
    }
    out.append(message);
  }
}
