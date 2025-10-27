package cs3500.marblesolitaire;

import cs3500.marblesolitaire.controller.MarbleSolitaireController;
import cs3500.marblesolitaire.controller.MarbleSolitaireControllerImpl;
import cs3500.marblesolitaire.model.hw02.EnglishSolitaireModel;
import cs3500.marblesolitaire.model.hw02.MarbleSolitaireModel;
import cs3500.marblesolitaire.model.hw04.EuropeanSolitaireModel;
import cs3500.marblesolitaire.model.hw04.TriangleSolitaireModel;
import cs3500.marblesolitaire.view.MarbleSolitaireTextView;
import cs3500.marblesolitaire.view.MarbleSolitaireView;
import cs3500.marblesolitaire.view.TriangleSolitaireTextView;
import java.io.InputStreamReader;

/**
 * Entry point for Marble Solitaire: supports english, european, or triangular,
 * optional -size N and/or -hole R C. No explicit validation for bad CLI per spec.
 */
public final class MarbleSolitaire {
  public static void main(String[] args) {
    String boardType = null;     // english | european | triangular
    Integer size = null;         // arm thickness (english/european) or dimension (triangular)
    Integer holeR = null;
    Integer holeC = null;

    // Parse arguments
    for (int i = 0; i < args.length; i++) {
      String arg = args[i].toLowerCase();
      switch (arg) {
        case "english":
        case "european":
        case "triangular":
          boardType = arg;
          break;
        case "-size":
          if (i + 1 < args.length) {
            size = Integer.parseInt(args[++i]);
          }
          break;
        case "-hole":
          if (i + 2 < args.length) {
            holeR = Integer.parseInt(args[++i]);
            holeC = Integer.parseInt(args[++i]);
          }
          break;
        default:
          // spec: no need to handle invalid commands explicitly
          break;
      }
    }

    if (boardType == null) {
      boardType = "english";
    }

    MarbleSolitaireModel model;
    if (boardType.equals("english")) {
      if (size != null && holeR != null && holeC != null) {
        model = new EnglishSolitaireModel(size, holeR, holeC);
      } else if (size != null) {
        model = new EnglishSolitaireModel(size);
      } else if (holeR != null && holeC != null) {
        model = new EnglishSolitaireModel(holeR, holeC);
      } else {
        model = new EnglishSolitaireModel();
      }
    } else if (boardType.equals("european")) {
      if (size != null && holeR != null && holeC != null) {
        model = new EuropeanSolitaireModel(size, holeR, holeC);
      } else if (size != null) {
        model = new EuropeanSolitaireModel(size);
      } else if (holeR != null && holeC != null) {
        model = new EuropeanSolitaireModel(holeR, holeC);
      } else {
        model = new EuropeanSolitaireModel();
      }
    } else { // triangular
      if (size != null && holeR != null && holeC != null) {
        model = new TriangleSolitaireModel(size, holeR, holeC);
      } else if (size != null) {
        model = new TriangleSolitaireModel(size);
      } else if (holeR != null && holeC != null) {
        model = new TriangleSolitaireModel(holeR, holeC);
      } else {
        model = new TriangleSolitaireModel();
      }
    }

    MarbleSolitaireView view;
    if (boardType.equals("triangular")) {
      view = new TriangleSolitaireTextView(model);
    } else {
      view = new MarbleSolitaireTextView(model);
    }

    Readable rd = new InputStreamReader(System.in);
    MarbleSolitaireController controller = new MarbleSolitaireControllerImpl(model, view, rd);
    controller.playGame();
  }
}
