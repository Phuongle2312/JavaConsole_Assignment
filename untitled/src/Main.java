import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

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
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:inputData(); break;
                case 2:calculateSum(); break;
                case 3:findMax(); break;
                case 4:displayData(); break;
                case 5:saveToJson(); break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    return;
                default:
                    System.out.println("Chon sai, vui long chon lai!");
            }
        }
    }
    // Chức năng 1
    public static void inputData() {
        System.out.print("Nhap so luong phan tu: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            numbers.add(sc.nextInt());
        }
        System.out.println("Da them thanh cong!");
    }
    //Chức năng 2
    public static void calculateSum(){
        int sum = 0;
        for (int num : numbers){
            sum += num;
        }
        System.out.println("Tong cac so trong danh sach: " + sum);
    }
    //Chức năng 3
    public static void findMax(){
        if (numbers.isEmpty()){
            System.out.println("Danh sach rong!");
            return;
        }
        int max = numbers.get(0);
        for (int num : numbers){
            if (num > max) max = num;
        }
        System.out.println("Gia tri lon nhat la: "+ max);
    }
    // Chức năng 4
    public static void displayData(){
        System.out.println("--- Danh sach du lieu ---");
        for (int i = 0; i < numbers.size(); i++){
            System.out.println("Vi tri " + i + ": " + numbers.get(i));
        }
    }
    // Chức năng 5
    public static void saveToJson(){
        try{
            FileWriter writer = new FileWriter("data.json");
            writer.write("{\n");
            writer.write(" \"numbers\": " + numbers.toString() + "\n" );
            writer.write("}");
            writer.close();
            System.out.println("Da luu file data.json thanh cong!");
        }catch (IOException e){
            System.out.println("Loi ghi file: "+ e.getMessage());
        }
    }
}