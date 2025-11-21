package Day25;

public class Task1 {
	public static void main(String[] args) {
		int price[] = {3,5,1,4,6};
		String day[] = {"Monday","Tuesday","Wednesday","Thursday","Friday"};

		int minPrice = price[0];
		int maxProfit = 0;

		String Investingday = day[0];
		String Sellingday = day[0];
		int sellingprice = price[0];

		for(int i = 0; i < price.length; i++ ) {
		    if(price[i] < minPrice) {
		        minPrice = price[i];
		        Investingday = day[i];
		    } else {
		        int profit = price[i] - minPrice;
		        if(profit > maxProfit) {
		            maxProfit = profit;
		            sellingprice = price[i];
		            Sellingday = day[i];
		        }
		    }
		}

		System.out.println("Investing day:" + Investingday + " (Price:" + minPrice + ")");
		System.out.println("Selling day:" + Sellingday + " (Price:" + sellingprice + ")");
		System.out.println("Profit:" + maxProfit);

	}
}
