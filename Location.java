import java.util.Scanner;

class Location {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    // Match sample run wording exactly
    System.out.print("Enter the number of rows and columns of the array: ");
    int rows = input.nextInt();
    int cols = input.nextInt();

    double[][] array = new double[rows][cols];

    System.out.println("Enter the array:");
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < cols; j++) {
        array[i][j] = input.nextDouble();
      }
    }

    Location location = locateLargest(array);

    // Match sample output exactly
    System.out.println("The largest element is " + location.maxValue +
                       ", located at (" + location.row + ", " + location.column + ")");
  }
  
  public static Location locateLargest(double[][] a) {
    double max = a[0][0];
    int maxRow = 0;
    int maxCol = 0;

    for (int i = 0; i < a.length; i++) {
      for (int j = 0; j < a[i].length; j++) {
        if (a[i][j] > max) {
          max = a[i][j];
          maxRow = i;
          maxCol = j;
        }
      }
    }

    Location location = new Location();
    location.maxValue = max;
    location.row = maxRow;
    location.column = maxCol;

    return location;
  }
}

class Location {
  public int row;
  public int column;
  public double maxValue;
}