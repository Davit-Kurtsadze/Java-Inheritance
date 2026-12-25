import java.util.Scanner;
import java.util.Arrays;

class MatrixStore {
    protected int[][] a;

    public MatrixStore(int[][] inputMatrix) {
        this.a = inputMatrix;
    }
}

public class MatrixMaxRowSquareSum extends MatrixStore {

    public MatrixMaxRowSquareSum(int[][] inputMatrix) {
        super(inputMatrix);
    }

    public void printBestRow() {
        int n = a.length;
        long[] rowSums = new long[n];

        for (int i = 0; i < n; i++) {
            long currentSum = 0;
            for (int j = 0; j < n; j++) {
                currentSum += (long) a[i][j] * a[i][j];
            }
            rowSums[i] = currentSum;
            System.out.println((i + 1) + "-ე სტრიქონის კვადრატების ჯამი: " + currentSum);
        }

        int maxRowIndex = 0;
        for (int i = 1; i < n; i++) {
            if (rowSums[i] > rowSums[maxRowIndex]) {
                maxRowIndex = i;
            }
        }

        System.out.println("\nსტრიქონი უდიდესი კვადრატების ჯამით (ინდექსი " + maxRowIndex + "):");
        System.out.println(Arrays.toString(a[maxRowIndex]));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrixData = new int[4][4];

        System.out.println("შემოიტანეთ 4x4 მატრიცის ელემენტები (16 რიცხვი):");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matrixData[i][j] = sc.nextInt();
            }
        }

        MatrixMaxRowSquareSum processor = new MatrixMaxRowSquareSum(matrixData);
        processor.printBestRow();
    }
}