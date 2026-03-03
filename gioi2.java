import java.util.Scanner;

public class gioi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("chiều rộng: ");
        float rộng = sc.nextFloat();
        System.out.println("chiều dài: ");
        float dài = sc.nextFloat();

        float chuvi = 2 * (dài + rộng);
        float dientich = dài * rộng;

        System.out.println("Chu Vi Hình Chữ Nhật Là: "+chuvi);
        System.out.println("Diện tích Hình Chữ Nhật Là: "+dientich);
    }
}
