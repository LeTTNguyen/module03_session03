package exercise03;

import java.text.NumberFormat;
import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double salary = 0;
        int countEmployees = 0;
        double totalSalary = 0;
        double min = 500000000;
        double max = 0;
        double bonus = 0;
        NumberFormat nf = NumberFormat.getNumberInstance();
        while(true){
            System.out.println("***************MENU NHẬP LƯƠNG***************");
            System.out.println("1.  Nhập lương nhân viên");
            System.out.println("2.  Hiển thị thống kê");
            System.out.println("3.  Tính tổng số tiền thưởng cho nhân viên");
            System.out.println("4.  Thoát");
            choice = sc.nextInt();
            switch (choice){
                case 1:
                    while (true){
                        System.out.println("--- Nhập lương nhân viên (nhập -1 để kết thúc) ---");
                        salary = sc.nextDouble();
                        if(salary == -1){
                            break;
                        }
                        if(salary < 0 || salary > 500000000){
                            System.out.println("Lương phải có giá trị từ 0 đến 500 triệu");
                            continue;
                        }
                        countEmployees++;
                        totalSalary += salary;
                        if(salary == 0){
                            min = max = salary;
                        }else{
                            if(salary > max) max = salary;
                            if(salary < min) min = salary;
                        }
                        if(salary >=0 && salary < 5000000){
                            System.out.println("Phân loại: Thu nhập thấp");
                            bonus += salary * 0.05;
                        }else if(salary >= 5000000 && salary < 15000000){
                            System.out.println("Phân loại: Thu nhập trung bình");
                            bonus += salary * 0.1;
                        }else if(salary >= 15000000 && salary < 50000000){
                            System.out.println("Phân loại: Thu nhập khá");
                            bonus += salary * 0.15;
                        }else if(salary >= 50000000 && salary < 100000000){
                            System.out.println("Phân loại: Thu nhập cao");
                            bonus += salary * 0.2;
                        } else {
                            System.out.println("Phân loại: Thu nhập cao");
                            bonus += salary * 0.25;
                        }
                    }

                    break;
                case 2:
                    System.out.println("--- Thống kê ---");
                    System.out.println("Số nhân viên: " + countEmployees);
                    System.out.println("Tổng lương: " + nf.format(totalSalary) + " VND");
                    System.out.println("Lương trung bình: "+nf.format(totalSalary/countEmployees) + " VND");
                    System.out.println("Lương cao nhất: " + nf.format(max) + " VND");
                    System.out.println("Lương thấp nhất: " + nf.format(min) + " VND");
                    break;
                case 3:
                    System.out.println("--- Tính tổng số tiền thưởng nhân viên ---");
                    System.out.println("Tổng tiền thưởng nhân viên: " + nf.format(bonus) + " VND");
                    break;
                case 4:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Nhập sai lựa chọn!");
                    break;
            }

        }
    }
}
