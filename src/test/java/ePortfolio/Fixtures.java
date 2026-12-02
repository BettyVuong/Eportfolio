package ePortfolio;

final class Fixtures {
    private Fixtures() {
        // Prevent instantiation
    }

    static final double STOCK_COMMISSION = 9.99;

    static void reset() {
        Portfolio.investments.clear();
        Portfolio.keyWords.clear();
        Portfolio.compList.clear();
        Portfolio.totalGainStr = null;
    }

    static void empty(){
        reset();
    }

    static void oneInvestment() {
        reset();
        addStock("BAC", "Bank of America", 100, 150.0);
        rebuildKeywords();
    }

    static void fixture1(){
        reset();
        addStock("AAPL", "Apple Inc.", 30, 200.0); // i=0
        addMutual("SSTEX", "State Street Ultra Short Term Bond Fund", 50, 60.0); // i=1
        addStock("BAC", "Bank of America", 100, 150.0); // i=2
        addStock("BMO", "Bank of Montreal", 70, 130.0); // i=3
        rebuildKeywords();
    }

    static void duplicateSymbol(){
        fixture1();
        addStock("BAC", "Bank of America", 15, 200.0); // i=4
        rebuildKeywords();
    }

    static void forState(String c7, String c12){
        switch(c7) {
            case "Zero":
                empty();
                break;
            case "One":
                oneInvestment();
                break;
            case "MoreThanOne":
                if ("MoreThanOne".equals(c12)) {
                    duplicateSymbol();
                } else {
                    fixture1();
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid c7 value: " + c7);
        }
    }

    private static void addStock(String symbol, String name, int quantity, double price) {
        double bookValue = quantity * price + STOCK_COMMISSION;
        Portfolio.investments.add(new Stock("stock", symbol, name, quantity, price, bookValue));
    }

    private static void addMutual(String symbol, String name, int quantity, double price) {
        double bookValue = quantity * price;
        Portfolio.investments.add(new MutualFund("mutual fund", symbol, name, quantity, price, bookValue));
    }

    private static void rebuildKeywords() {
        Portfolio.keyWords.clear();
        Portfolio.updateHashMap(Portfolio.keyWords, Portfolio.investments);
    }
    
    static void setNameAt(int index, String newName) {
        Investment oldInvestment = Portfolio.investments.get(index);
        if (oldInvestment instanceof Stock) {
            Portfolio.investments.set(index, new Stock(oldInvestment.getType(), oldInvestment.getSymbol(), newName, oldInvestment.getQuantity(), oldInvestment.getPrice(), oldInvestment.getBookVal()));
        } else if (oldInvestment instanceof MutualFund) {
            Portfolio.investments.set(index, new MutualFund(oldInvestment.getType(), oldInvestment.getSymbol(), newName, oldInvestment.getQuantity(), oldInvestment.getPrice(), oldInvestment.getBookVal()));
        }
    }

    static void setPriceAt(int index, double newPrice){
        Investment oldInvestment = Portfolio.investments.get(index);
        if(oldInvestment instanceof Stock){
            Portfolio.investments.set(index, new Stock(oldInvestment.getType(), oldInvestment.getSymbol(), oldInvestment.getName(), oldInvestment.getQuantity(), newPrice, oldInvestment.getBookVal()));
        } else if(oldInvestment instanceof MutualFund){
            Portfolio.investments.set(index, new MutualFund(oldInvestment.getType(), oldInvestment.getSymbol(), oldInvestment.getName(), oldInvestment.getQuantity(), newPrice, oldInvestment.getBookVal()));
        }
    }
}
