import java.util.Scanner;

class MatrixHolder {
    protected int[][] matrix;

    public MatrixHolder(int[][] matrix) {
        this.matrix = matrix;
    }
}

public class MatrixParityStats extends MatrixHolder {

    public MatrixParityStats(int[][] matrix) {
        super(matrix);
    }

    // კენტი სვეტების (ინდექსი 1, 3...) ელემენტების ნახევარ-ჯამი
    public double getOddColumnHalfSum() {
        double sum = 0;
        for (int j = 1; j < matrix[0].length; j += 2) {
            for (int i = 0; i < matrix.length; i++) {
                sum += matrix[i][j];
            }
        }
        return sum / 2.0;
    }

    // ლუწი სტრიქონების (ინდექსი 0, 2...) ელემენტების ნამრავლი
    public long getEvenRowProduct() {
        long product = 1;
        boolean hasEvenRow = false;

        for (int i = 0; i < matrix.length; i += 2) {
            hasEvenRow = true;
            for (int j = 0; j < matrix[i].length; j++) {
                product *= matrix[i][j];
            }
        }
        return hasEvenRow ? product : 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[3][4];

        System.out.println("შემოიტანეთ 3x4 მატრიცის ელემენტები (12 რიცხვი):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                data[i][j] = sc.nextInt();
            }
        }

        MatrixParityStats obj = new MatrixParityStats(data);

        System.out.println("\nკენტი სვეტების ელემენტების ნახევარ-ჯამი: " + obj.getOddColumnHalfSum());
        System.out.println("ლუწი სტრიქონების ელემენტების ნამრავლი: " + obj.getEvenRowProduct());
    }
}