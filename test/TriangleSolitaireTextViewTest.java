import cs3500.marblesolitaire.model.hw04.TriangleSolitaireModel;
import cs3500.marblesolitaire.view.TriangleSolitaireTextView;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TriangleSolitaireTextViewTest {
  @Test
  public void rendersDefaultFiveRows() {
    TriangleSolitaireModel m = new TriangleSolitaireModel(); // 5 rows, hole (0,0)
    TriangleSolitaireTextView v = new TriangleSolitaireTextView(m);
    String expected =
        "    _\n" +
        "   O O\n" +
        "  O O O\n" +
        " O O O O\n" +
        "O O O O O";
    assertEquals(expected, v.toString());
  }
}
