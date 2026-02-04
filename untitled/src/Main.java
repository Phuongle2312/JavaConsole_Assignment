import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static List<Integer> numbers = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        while(true){
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap du lieu");
            System.out.println("2. Tinh tong");
            System.out.println("3. Tim Max");
            System.out.println("4. Hien thi");
            System.out.println("5. Luu File (JSON)");
            System.out.println("0. Thoat");
            System.out.println("Chon: ");
            int chon = sc.nextInt();
        }
    }
    public static void inputData() {
        System.out.print("Nhap so luong phan tu: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            numbers.add(sc.nextInt());
        }
        System.out.println("Da them thanh cong!");
    }
    public static void calculateSum(){
        int sum = 0;
        for (int num : numbers){
            sum += num;
        }
        System.out.println("Tong cac so trong danh sach: " + sum);
    }
}