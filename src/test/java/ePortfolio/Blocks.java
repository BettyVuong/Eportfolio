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

    // invalid price
    static boolean invalidPrice(String c5){
        if ("NegDouble".equals(c5) || "Zero".equals(c5) || "Infinity".equals(c5) || "NaN".equals(c5) || "NonNumeric".equals(c5)) {
            return true;
        } else if ("PosDouble".equals(c5) || "PosInt".equals(c5) || "Empty".equals(c5) || "MoreThan2DP".equals(c5) || "DoubleWithWS".equals(c5)) {
            return false;
        } else {
            throw new IllegalArgumentException("Invalid c5 value: " + c5);
        }
    }

    // investment type
    static String type(String c1){
        switch(c1) {
            case "Stock":
                return "stock";
            case "MutualFund":
                return "mutual fund";
            case "Other":
                return "bond";
            default:
                throw new IllegalArgumentException("Invalid c1 value: " + c1);
        }
    }

    // investment name
    static String name(String c3) {
        switch(c3) {
            case "Empty":
                return "";
            case "OneWord":
                return "Tesla";
            case "MultiWord":
                return "Tesla Inc.";
            case "SpacesOnly":
                return "   ";
            case "MultiWordLeadTrailWS":
                return "  Tesla Inc.  ";
            case "OneWordLeadTrailWS":
                return "  Tesla  ";
            default:
                throw new IllegalArgumentException("Invalid c3 value: " + c3);
        }
    }

    // investment quantity
    static String quantity(String c4) {
        switch(c4) {
            case "PosInt":
                return "10";
            case "Zero":
                return "0";
            case "NegInt":
                return "-10";
            case "Empty":
                return "";
            case "NonNumeric":
                return "q";
            case "Decimal":
                return "19.0";
            case "IntWithWS":
                return " 10 ";
            case "IntOverflow":
                return "2147483649";
            default:
                throw new IllegalArgumentException("Invalid c4 value: " + c4);
        }
    }

    // invalid quantity
    static boolean invalidQty(String c4) {
        if ("NegInt".equals(c4) || "Zero".equals(c4) || "Empty".equals(c4) || "NonNumeric".equals(c4) || "Decimal".equals(c4) || "IntOverflow".equals(c4)) {
            return true;
        } else if ("PosInt".equals(c4) || "IntWithWS".equals(c4)) {
            return false;
        } else {
            throw new IllegalArgumentException("Invalid c4 value: " + c4);
        }
    }

    // keyword search
    static String keyword(String c11) {
        switch(c11){
            case "Empty":
                return "";
            case "OneWord":
                return "bank";
            case "MultiWord":
                return "bank america";
            case "SpacesOnly":
                return "   ";
            case "MultiWordLeadTrailWS":
                return "  bank america  ";
            case "OneWordLeadTrailWS":
                return "  bank  ";
            default:
                throw new IllegalArgumentException("Invalid c11 value: " + c11);
        }
    }

    // return min price
    static String minPrice(String c8) {
        switch(c8) {
            case "PosDouble":
                return "50.0";
            case "PosInt":
                return "50";
            case "MoreThan2DP":
                return "50.123";
            case "DoubleWithWS":
                return " 50.0 ";
            default:
                return price(c8);
        }
    }


    // return max price
    static String maxPrice(String c8) {
        switch(c8) {
            case "PosDouble":
                return "150.0";
            case "PosInt":
                return "150";
            case "MoreThan2DP":
                return "150.123";
            case "DoubleWithWS":
                return " 150.0 ";
            default:
                return price(c8);
        }
    }

}
