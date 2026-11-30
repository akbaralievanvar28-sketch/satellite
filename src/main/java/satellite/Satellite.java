package satellite;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Satellite {

    static int[][] oldImage;
    static int[][] newImage;
    static int noOfRows, noOfCols;

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "input.txt";
        processFile(fileName);
    }

    public static void processFile(String fileName) {
        try (Scanner sc = new Scanner(new File(fileName))) {
            readDimensions(sc);
            oldImage = readImage(sc);
            newImage = readImage(sc);
            printResult();
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        }
    }

    public static void readDimensions(Scanner sc) {
        noOfRows = sc.nextInt();
        noOfCols = sc.nextInt();
    }

    public static int[][] readImage(Scanner sc) {
        int[][] img = new int[noOfRows][noOfCols];
        for (int row = 0; row < noOfRows; row++) {
            readRow(sc, img[row]);
        }
        return img;
    }

    public static void readRow(Scanner sc, int[] targetRow) {
        for (int col = 0; col < noOfCols; col++) {
            targetRow[col] = sc.nextInt();
        }
    }

    public static int findBound(int start, int end, int step, boolean isRow) {
        int idx = start;
        while (idx != end && isLineEqual(idx, isRow)) {
            idx += step;
        }
        return idx;
    }

    public static boolean isLineEqual(int idx, boolean isRow) {
        return isRow ? equalRows(idx) : equalCols(idx);
    }

    public static void printResult() {
        int x1 = findBound(0, noOfRows, 1, true);
        int y1 = findBound(0, noOfCols, 1, false);
        int x2 = findBound(noOfRows - 1, -1, -1, true);
        int y2 = findBound(noOfCols - 1, -1, -1, false);
        formatOutput(x1, y1, x2, y2);
    }

    public static void formatOutput(int x1, int y1, int x2, int y2) {
        if (x1 > x2 || y1 > y2) {
            System.out.println("The two images are the same");
        } else {
            System.out.println((x1 + 1) + " " + (y1 + 1) + " " + (x2 + 1) + " " + (y2 + 1));
        }
    }

    public static boolean equalRows(int row) {
        for (int col = 0; col < noOfCols; col++) {
            if (oldImage[row][col] != newImage[row][col]) return false;
        }
        return true;
    }

    public static boolean equalCols(int col) {
        for (int row = 0; row < noOfRows; row++) {
            if (oldImage[row][col] != newImage[row][col]) return false;
        }
        return true;
    }
}
