// Answer in complete sentences in a comment block at the top of MarketMonitor.java.
// You found the highest, lowest, and average price of a stream that never ends, without an array. Explain how that is possible.
// A classmate initializes lowestPrice = 0 in the constructor and has no first-tick case. What will their program print for Low, and why?
// What happens if you forget to read the next line at the bottom of the loop in MonitorRunner?
// Why are currentPrice, highestPrice, and the others instance variables instead of local variables inside processTick?
// Could you find the median price this way, with only tracking variables? Why or why not?


public class MarketMonitor
{
    private double currentPrice;
    private double tickChange;
    private double highestPrice;
    private double lowestPrice;
    private int totalTicks;
    private double priceSum;

    public MarketMonitor()
    {
        currentPrice = 0;
        tickChange = 0;
        highestPrice = 0;
        lowestPrice = 0;
        totalTicks = 0;
        priceSum = 0;
    }

    public void processTick(String line)
    {
        int space = line.indexOf(" ");
        String priceText = line.substring(0, space);
        String changeText = line.substring(space + 1);

        currentPrice = Double.parseDouble(priceText);
        tickChange = Double.parseDouble(changeText);

        totalTicks = totalTicks + 1;
        priceSum = priceSum + currentPrice;

        if (totalTicks == 1)
        {
            highestPrice = currentPrice;
            lowestPrice = currentPrice;
        }
        else if (currentPrice > highestPrice)
        {
            highestPrice = currentPrice;
        }
        else if (currentPrice < lowestPrice)
        {
            lowestPrice = currentPrice;
        }
    }

    public double getCurrentPrice()
    {
        return currentPrice;
    }

    public double getHighestPrice()
    {
        return highestPrice;
    }

    public double getLowestPrice()
    {
        return lowestPrice;
    }

    public int getTotalTicks()
    {
        return totalTicks;
    }

    public double getAveragePrice()
    {
        if (totalTicks == 0)
        {
            return 0.0;
        }
        return priceSum / totalTicks;
    }

    public String toString()
    {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}