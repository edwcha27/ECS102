public class MonitorRunner {
    public static void main(String[] args) throws Exception {
        PriceFeed feed = new PriceFeed("AAPL");
        MarketMonitor market = new MarketMonitor();

        String line = feed.readLine();
        while (line != null) {
            market.processTick(line);
            System.out.println(market);
            line = feed.readLine();
        }
    }
}