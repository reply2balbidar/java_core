package com.zensar.assignment3;

public class CurrencyConverter {

	private static int INRTOUSD	 = 60;  
    private static int INRTOEURO = 70;  
    public static int convertINRToUSD(int INRAmt) {  
        int usdAmount = INRAmt * INRTOUSD;
		return usdAmount;  
    }  
    public static int convertINRToEUR(int INRAmt) {  
        int euroAmount = INRAmt * INRTOEURO;
		return euroAmount;  
    }
}