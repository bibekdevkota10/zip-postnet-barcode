/**
 * ZipBarcode.java
 * Student: Bibek Devkota
 */
public class ZipBarcode {

    // the 9-digit zip code entered by the user
    private String zipCode;

    // POSTNET barcode table for digits 0-9
    // each digit has 5 bars: 1 = full bar "|", 0 = short bar ":"
    private int[][] barcodeTable = {
        {1, 1, 0, 0, 0},  // 0
        {0, 0, 0, 1, 1},  // 1
        {0, 0, 1, 0, 1},  // 2
        {0, 0, 1, 1, 0},  // 3
        {0, 1, 0, 0, 1},  // 4
        {0, 1, 0, 1, 0},  // 5
        {0, 1, 1, 0, 0},  // 6
        {1, 0, 0, 0, 1},  // 7
        {1, 0, 0, 1, 0},  // 8
        {1, 0, 1, 0, 0}   // 9
    };

    // constructor
    public ZipBarcode(String zipCode) {
        this.zipCode = zipCode;
    }

    // returns the zip code
    public String getZipCode() {
        return zipCode;
    }

    // takes one digit and returns its bar pattern
    // 1 becomes "|" and 0 becomes ":"
    public String digitToBars(int digit) {
        String bars = "";
        for (int i = 0; i < 5; i++) {
            if (barcodeTable[digit][i] == 1) {
                bars = bars + "|";
            } else {
                bars = bars + ":";
            }
        }
        return bars;
    }

    // adds up all 9 digits and finds the check digit
    public int getCheckDigit() {
        int sum = 0;
        for (int i = 0; i < zipCode.length(); i++) {
            sum = sum + Character.getNumericValue(zipCode.charAt(i));
        }
        int checkDigit = (10 - (sum % 10)) % 10;
        return checkDigit;
    }

    // builds and returns the full barcode string
    public String getBarcode() {
        String barcode = "|"; // start with frame bar

        // add bars for each digit in the zip code
        for (int i = 0; i < zipCode.length(); i++) {
            int digit = Character.getNumericValue(zipCode.charAt(i));
            barcode = barcode + digitToBars(digit);
        }

        // add bars for the check digit
        barcode = barcode + digitToBars(getCheckDigit());

        barcode = barcode + "|"; // end with frame bar
        return barcode;
    }
}