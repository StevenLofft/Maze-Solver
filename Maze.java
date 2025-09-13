package org.example;

public class Maze {
  public final static String WALL    = "+";
  public final static String START   = "S";
  public final static String PATH    = "O";
  public final static String DEADEND = "X";
  public final static String EMPTY   = " ";
  public final static String FINISH  = "!";
  private String[][] maze;
  private int startX;
  private int startY;

  Maze(String[][] input) {
    this.maze = input;
    findStartPosition();
  }

  public void solve() {
    if (!searchFrom(startX, startY)) {
      System.out.println("No solution found.");
    }
  }

  public String toString() {
    String output = "";

    for (String[] row : maze) {
      for (String cell : row) {
        output += cell;
      }
      output += "\n";
    }

    return output;
  }

  private void findStartPosition() {
    for (int i = 0; i < maze.length; i++) {
      for (int j = 0; j < maze[i].length; j++) {
        if (maze[i][j].equals(START)) {
          startX = i;
          startY = j;
        }
      }
    }
  }

  private boolean isOnEdge(int row, int col) {
    return (row == 0 || col == 0 || row == maze.length - 1 || col == maze[0].length - 1);
  }

  private boolean searchFrom(int startRow, int startCol) {
    if (maze[startRow][startCol].equals(WALL) || maze[startRow][startCol].equals(PATH)) {
      return false;
    }

    if (isOnEdge(startRow, startCol) && !maze[startRow][startCol].equals(START)) {
      maze[startRow][startCol] = FINISH;
      return true;
    }

    maze[startRow][startCol] = PATH;
    
    if (searchFrom(startRow - 1, startCol) || searchFrom(startRow + 1, startCol) || searchFrom(startRow, startCol - 1) || searchFrom(startRow, startCol + 1)) {
      return true;
    }

    maze[startRow][startCol] = DEADEND;
    
    return false;
  }
}
