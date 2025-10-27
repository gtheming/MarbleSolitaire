package cs3500.marblesolitaire.model.hw02;
import java.util.*;

/**
 * represents the model and gameplay of the standard English Solitaire
 */
public class EnglishSolitaireModel implements MarbleSolitaireModel {
  // Enum for board creation
  public enum RowType {ARM, BODY}

  ArrayList<ArrayList<SlotState>>  board = new ArrayList<>();
  int armLength;

  // ====================================== Constructors ======================================

  /**
   * Default constructor
   * Arm length 3
   * Start point at 3,3
   */
  public EnglishSolitaireModel() {
    this(3, 3, 3);
  }

  /**
   * Constructor with custom arm length
   * Starting point at center
   * @param armLength arm length of board
   */
  public EnglishSolitaireModel(int armLength) {
    this(armLength, (armLength + 4) / 2, (armLength + 4) / 2);
  }

  /**
   * Constructor with custom starting point
   * arm length will default to 3
   * @param sRow the row of the starting point
   * @param sCol the column of the starting point
   */
  public EnglishSolitaireModel(int sRow, int sCol) {
    this(3, sRow, sCol);
  }


  /**
   * Constructor with custom arm length and custom starting point
   * @param armLength arm length of board
   * @param sRow the row of the starting point
   * @param sCol the column of the starting point
   */
  public EnglishSolitaireModel(int armLength, int sRow, int sCol) {
    if (armLength < 2 || armLength % 2 == 0) {
      throw new IllegalArgumentException("Invalid arm length: " + armLength);
    }
    this.armLength = armLength;
    this.board = makeBody();
    int size = getBoardSize();

    // still validate both bounds *and* that you’re not on an Invalid slot
    if (sRow < 0 || sRow >= size
        || sCol < 0 || sCol >= size
        || this.board.get(sRow).get(sCol) == SlotState.Invalid) {
      throw new IllegalArgumentException("Invalid row/col: " + sRow + "/" + sCol);
    }

    // **only here** do we carve out the one empty slot
    this.board.get(sRow).set(sCol, SlotState.Empty);
  }


  // ======================================== Helper =========================================

  /**
   * Builds a 3×armLength board:
   * – total dimension = 3*armLength
   * – central square = side armLength
   * – four arms: any cell where row or col is in the central armLength‐thick band
   */
  private ArrayList<ArrayList<SlotState>> makeBody() {
    int size  = this.armLength + 4;
    int start = 2;
    int end   = this.getBoardSize() - 2;

    ArrayList<ArrayList<SlotState>> b = new ArrayList<>();
    for (int i = 0; i < size; i++) {
      ArrayList<SlotState> row = new ArrayList<>();
      for (int j = 0; j < size; j++) {
        if ((i >= start && i < end) || (j >= start && j < end)) {
          row.add(SlotState.Marble);
        } else {
          row.add(SlotState.Invalid);
        }
      }
      b.add(row);
    }
    return b;
  }

  // ======================================== Gameplay ========================================

  /**
   * moves a marble from a starting point to a ne spot
   * @param fromRow the row number of the position to be moved from
   *                (starts at 0)
   * @param fromCol the column number of the position to be moved from
   *                (starts at 0)
   * @param toRow   the row number of the position to be moved to
   *                (starts at 0)
   * @param toCol   the column number of the position to be moved to
   *                (starts at 0)
   * @throws IllegalArgumentException if move is invalid:
   *                                  diagonal or too far
   *                                  movement does not jump over a marble
   *                                  no marble at start point
   *                                  marble present at end point
   */
  public void move(int fromRow, int fromCol, int toRow, int toCol)
  throws IllegalArgumentException {

    if(!this.canMove(fromRow, fromCol, toRow, toCol))
      throw new IllegalArgumentException("Invalid row/col: " + fromRow + "/" + fromCol + ", " +
          toRow + "/" + toCol);

    int midRow = (fromRow + toRow) / 2;
    int midCol = (fromCol + toCol) / 2;

    if (this.board.get(midRow).get(midCol) != SlotState.Marble)
      throw new IllegalArgumentException("Illegal move; There must be a marble "
                                       + "between the start and end points");

    this.board.get(fromRow).set(fromCol, SlotState.Empty);
    this.board.get(toRow).set(toCol, SlotState.Marble);
    this.board.get(midRow).set(midCol, SlotState.Empty);
  }

  /**
   * determines if the movement is valid
   * @param fromRow row of starting point
   * @param fromCol column of starting point
   * @param toRow row of end point
   * @param toCol column of end point
   * @return boolean
   */
  private boolean canMove(int fromRow, int fromCol, int toRow, int toCol) {
    // Errors
    if (fromRow < 0 || fromCol < 0 || toRow < 0 || toCol < 0 || fromRow >= this.getBoardSize() ||
        toRow >= this.getBoardSize() || fromCol >= this.getBoardSize() || toCol >= this.getBoardSize())
      return false;

    if (this.board.get(fromRow).get(fromCol) != SlotState.Marble)
      return false;

    if (this.board.get(toRow).get(toCol) != SlotState.Empty)
      return false;

    if (!((fromCol == toCol && Math.abs(fromRow - toRow) == 2) ||
        (fromRow == toRow && Math.abs(fromCol - toCol) == 2)))
      return false;

    int midRow = (fromRow + toRow) / 2;
    int midCol = (fromCol + toCol) / 2;

    return this.board.get(midRow).get(midCol) == SlotState.Marble;
  }

  /**
   * Determines if there are any more moves to be made
   * @return true if no moves can be made
   */
  public boolean isGameOver() {
    for (int i = 0; i < this.board.size(); i++)
      for (int j = 0; j < this.board.size(); j++)
        if (this.canMove(i, j, i + 2, j) || this.canMove(i, j, i - 2, j) ||
            this.canMove(i, j, i, j + 2) || this.canMove(i, j, i, j - 2))
          return false;
    return true;
  }

  /**
   * finds the length of the board at its longest point
   * @return the length of the board at its longest point as an int
   */
  public int getBoardSize() {
    return this.armLength + 4;
  }

  /**
   * Gets the slot state of a specified position
   * @param row the row of the position sought, starting at 0
   * @param col the column of the position sought, starting at 0
   * @return slot state of sought position
   */
  public SlotState getSlotAt(int row, int col) {
    if (row < 0 || row >= this.board.get(row).size() ||
        col < 0 || col >= this.board.get(row).size()) {
      throw new IllegalArgumentException("Invalid row/col: " + row + "/" + col);
    }
    return this.board.get(row).get(col);
  }

  /**
   * finds the number of marbles currently on the board
   * @return the score as an int
   */
  public int getScore() {
    int score = 0;

    for(int i = 0; i < this.board.size(); i++) {
      for(int j = 0; j < this.board.get(i).size(); j++) {
        if (getSlotAt(i, j) == SlotState.Marble) {
          score++;
        }
      }
    }
    return score;
  }
}
