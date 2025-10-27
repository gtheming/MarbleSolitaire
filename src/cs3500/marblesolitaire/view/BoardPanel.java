package cs3500.marblesolitaire.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

import cs3500.marblesolitaire.controller.ControllerFeatures;
import cs3500.marblesolitaire.model.hw02.MarbleSolitaireModelState;

/**
 * drawing panel for Marble Solitaire boards that does not rely on external images
 * draws  cells directly
 */
public class BoardPanel extends JPanel implements BoardPanelFeatures {
  private final MarbleSolitaireModelState modelState;
  private final int cellDimension;
  private int originX, originY;
  private ControllerFeatures features;

  public BoardPanel(MarbleSolitaireModelState state) throws IllegalStateException {
    super();
    this.modelState = state;
    this.setBackground(Color.WHITE);
    this.cellDimension = 50;

    // Size a bit larger than the board so it stays centered with padding
    this.setPreferredSize(
        new Dimension((this.modelState.getBoardSize() + 4) * cellDimension,
                      (this.modelState.getBoardSize() + 4) * cellDimension));
  }

  @Override
  public void addFeatures(ControllerFeatures features) {
    this.features = features;
    this.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        int col = (e.getX() - originX) / cellDimension;
        int row = (e.getY() - originY) / cellDimension;
        if (features != null) {
          features.handleCellClick(row, col);
        }
      }
    });
  }

  public int getOriginX() {
    return this.originX;
  }

  public int getOriginY() {
    return this.originY;
  }

  public int getCellDimension() {
    return this.cellDimension;
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    // Calculate origin for centering the board
    originX = (int) (this.getPreferredSize().getWidth() / 2
        - this.modelState.getBoardSize() * cellDimension / 2);
    originY = (int) (this.getPreferredSize().getHeight() / 2
        - this.modelState.getBoardSize() * cellDimension / 2);

    // Draw grid and pieces
    for (int row = 0; row < modelState.getBoardSize(); row++) {
      for (int col = 0; col < modelState.getBoardSize(); col++) {
        MarbleSolitaireModelState.SlotState slot = modelState.getSlotAt(row, col);

        int x = originX + col * cellDimension;
        int y = originY + row * cellDimension;

        // Cell background
        switch (slot) {
          case Invalid:
            g2.setColor(new Color(235, 235, 235));
            g2.fillRect(x, y, cellDimension, cellDimension);
            break;
          case Empty:
            g2.setColor(new Color(245, 245, 255));
            g2.fillRect(x, y, cellDimension, cellDimension);
            // draw hole ring
            int pad = (int)(cellDimension * 0.2);
            int d = cellDimension - 2 * pad;
            g2.setColor(new Color(120, 120, 160));
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(x + pad, y + pad, d, d);
            break;
          case Marble:
            g2.setColor(new Color(245, 245, 255));
            g2.fillRect(x, y, cellDimension, cellDimension);
            // draw marble
            int pad2 = (int)(cellDimension * 0.18);
            int d2 = cellDimension - 2 * pad2;
            g2.setColor(new Color(40, 80, 160));
            g2.fillOval(x + pad2, y + pad2, d2, d2);
            g2.setColor(new Color(255,255,255,120));
            g2.fillOval(x + pad2 + d2/4, y + pad2 + d2/4, d2/3, d2/3);
            g2.setColor(new Color(20, 40, 90));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawOval(x + pad2, y + pad2, d2, d2);
            break;
        }

        // Optional grid lines
        g2.setColor(new Color(200, 200, 200));
        g2.setStroke(new BasicStroke(1f));
        g2.drawRect(x, y, cellDimension, cellDimension);
      }
    }

    g2.dispose();
  }
}
