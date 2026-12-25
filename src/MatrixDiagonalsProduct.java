import java.util.Scanner;

class MatrixData {
    protected int[][] a;

    public MatrixData(int[][] a) {
        this.a = a;
    }
}

public class MatrixDiagonalsProduct extends MatrixData {

    public MatrixDiagonalsProduct(int[][] a) {
        super(a);
    }

    // მთავარი დიაგონალის ელემენტების ნამრავლი
    public long getMainDiagonalProduct() {
        long product = 1;
        for (int i = 0; i < a.length; i++) {
            product *= a[i][i];
        }
        return product;
    }

    // მეორეხარისხოვანი დიაგონალის ელემენტების ნამრავლი
    public long getSecondaryDiagonalProduct() {
        long product = 1;
        int n = a.length;
        for (int i = 0; i < n; i++) {
            product *= a[i][n - 1 - i];
        }
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] inputData = new int[4][4];

        System.out.println("შემოიტანეთ 4x4 მატრიცის ელემენტები:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("a[" + i + "][" + j + "]: ");
                inputData[i][j] = sc.nextInt();
            }
        }

        MatrixDiagonalsProduct obj = new MatrixDiagonalsProduct(inputData);

        System.out.println("\nმთავარი დიაგონალის ელემენტების ნამრავლი: " + obj.getMainDiagonalProduct());
        System.out.println("არამთავარი დიაგონალის ელემენტების ნამრავლი: " + obj.getSecondaryDiagonalProduct());
    }
}