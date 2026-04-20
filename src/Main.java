import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao ban kinh hinh tron: ");
        double r = Double.parseDouble(sc.nextLine());
        // lam tron va hien thi dung 2 chu so sau dau phay
        double area = Math.PI * r * r;
        System.out.printf("Dien tich hinh tron la: %.2f\n", area);
    }
}