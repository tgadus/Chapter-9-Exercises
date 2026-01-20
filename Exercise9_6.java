public class Exercise9_6 {
  public static void main(String[] args) {

    // Create stopwatch
    StopWatch stopwatch = new StopWatch();

    // Generate array of 100,000 random numbers
    int[] list = new int[100000];
    for (int i = 0; i < list.length; i++) {
      list[i] = (int)(Math.random() * 100000);
    }

    // Start timing
    stopwatch.start();

    // Perform selection sort
    selectionSort(list);

    // Stop timing
    stopwatch.stop();

    // Display elapsed time
    System.out.println("Elapsed time for sorting 100,000 numbers: " 
                       + stopwatch.getElapsedTime() + " milliseconds");
  }

  // Selection sort method
  public static void selectionSort(int[] list) {
    for (int i = 0; i < list.length - 1; i++) {
      int minIndex = i;
      for (int j = i + 1; j < list.length; j++) {
        if (list[j] < list[minIndex]) {
          minIndex = j;
        }
      }
      int temp = list[minIndex];
      list[minIndex] = list[i];
      list[i] = temp;
    }
  }
}

class StopWatch {
  private long startTime;
  private long endTime;

  // No-arg constructor
  public StopWatch() {
    startTime = System.currentTimeMillis();
  }

  public long getStartTime() {
    return startTime;
  }

  public long getEndTime() {
    return endTime;
  }

  public void start() {
    startTime = System.currentTimeMillis();
  }

  public void stop() {
    endTime = System.currentTimeMillis();
  }

  public long getElapsedTime() {
    return endTime - startTime;
  }
}