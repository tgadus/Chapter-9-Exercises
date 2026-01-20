public class Exercise9_2 {
  public static void main(String[] args) {
    // Create a Stock object
    Stock stock = new Stock("ORCL", "Oracle Corporation");

    // Set previous and current prices
    stock.previousClosingPrice = 34.5;
    stock.currentPrice = 34.35;

    // Display the price-change percentage
    System.out.println("Stock Symbol: " + stock.symbol);
    System.out.println("Stock Name: " + stock.name);
    System.out.println("Previous Closing Price: " + stock.previousClosingPrice);
    System.out.println("Current Price: " + stock.currentPrice);
    System.out.println("Price Change Percentage: " + stock.getChangePercent() + "%");
  }
}

class Stock {
  String symbol;
  String name;
  double previousClosingPrice;
  double currentPrice;

  // Constructor
  public Stock(String symbol, String name) {
    this.symbol = symbol;
    this.name = name;
  }

  // Return percentage change from previousClosingPrice to currentPrice
  public double getChangePercent() {
    return ((currentPrice - previousClosingPrice) / previousClosingPrice) * 100;
  }
}