package ePortfolio;

final class Blocks {
    private Blocks(){}

    // return matching symbol index
    static String targetSymbol(String c12, String c13) {
        if("Zero".equals(c12)){
            return "TSLA";
        }

        int size = Portfolio.investments.size();
        switch(c13) {
            case "First":
                return Portfolio.investments.get(0).getSymbol();
            case "Middle":
                return Portfolio.investments.get(size/2).getSymbol();
            case "Last":
                return Portfolio.investments.get(size-1).getSymbol();
            case "LengthOf1":
                return Portfolio.investments.get(0).getSymbol();
            default:
                throw new IllegalArgumentException("Invalid c13 value: " + c13);
        }
    }

    // return symbol formatting
    static String formatSymbol(String c2, String value) {
        switch(c2) {
            case "ValidUpper":
                return value;
            case "ValidMixed":
                return value.charAt(0) + value.substring(1).toLowerCase();
            case "Empty":
                return "";
            case "LeadTrailWS":
                return "  " + value + "  ";
            case "InnerWS":
                return value.charAt(0) + " " + value.substring(1);
            case "Null":
                return null;
            default:
                throw new IllegalArgumentException("Invalid c2 value: " + c2);
        }
    }

    // returns index based on list size
    static int index(String c6){
        int size = Portfolio.investments.size();
        switch(c6) {
            case "First":
                return 0;
            case "Middle":
                return size/2;
            case "Last":
                return size - 1;
            case "LengthOf1":
                return 0;
            case "OutOfBounds":
                return size;
            default:
                throw new IllegalArgumentException("Invalid c6 value: " + c6);
        }
    }

    // price lookups
    static String price(String c5){
        switch(c5) {
            case "PosDouble":
                return "100.0";
            case "PosInt":
                return "100";
            case "Empty":
                return "";
            case "Zero":
                return "0";
            case "Infinity":
                return "Infinity";
            case "NaN":
                return "NaN";
            case "NonNumeric":
                return "q";
            case "NegDouble":
                return "-10.0";
            case "MoreThan2DP":
                return "100.123";
            case "DoubleWithWS":
                return " 100.0 ";
            default:
                throw new IllegalArgumentException("Invalid c5 value: " + c5);
        }
    }
    
}
