import cs3500.marblesolitaire.model.hw04.EuropeanSolitaireModel;
import cs3500.marblesolitaire.view.MarbleSolitaireTextView;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class EuropeanSolitaireViewSmokeTest {
  @Test
  public void defaultBoardHasCenterEmpty() {
    EuropeanSolitaireModel m = new EuropeanSolitaireModel();
    MarbleSolitaireTextView v = new MarbleSolitaireTextView(m);
    String s = v.toString();
    // Just a smoke check: ensure one underscore and multiple O's, octagon-ish (has spaces and lines)
    int underscores = s.length() - s.replace("_", "").length();
    int marbles = s.length() - s.replace("O", "").length();
    assertTrue(underscores == 1 && marbles > 10 && s.contains("\n"));
  }
}
