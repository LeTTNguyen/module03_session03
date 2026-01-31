package exercise02;

import java.util.Scanner;

public class Exercise02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        int totalStudents = 0;
        float mark = 0;
        float totalMark = 0;
        float markMax = 0;
        float markMin = 10;

        while(true){
            System.out.println("***************MENU NHẬP ĐIỂM***************");
            System.out.println("1.  Nhập điểm học viên");
            System.out.println("2.  Hiển thị thống kê");
            System.out.println("3.  Thoát");
            choice = sc.nextInt();
            switch (choice){
                case 1:
                        while(true){
                            System.out.println("--- Nhập điểm học viên (nhập -1 để dừng) ---");
                            mark = sc.nextFloat();
                            if (mark == -1){
                                break;
                            }
                            if (mark < 0 || mark > 10){
                                System.out.println("Điểm không hợp lệ. Nhập lại.");
                                continue;
                            }
                            totalStudents++;
                            totalMark += mark;
                            if (totalStudents == 0){
                                markMin = markMax = mark;
                            }else{
                                if (mark > markMax){
                                    markMax = mark;
                                }
                                if (mark < markMin){
                                    markMin = mark;
                                }
                            }

                            if (mark >= 9 && mark <= 10){
                                System.out.println("Xuất sắc");
                            }else if(mark >= 8 && mark < 9){
                                System.out.println("Giỏi");
                            }else if(mark >= 7 && mark < 8){
                                System.out.println("Khá");
                            }else if(mark >= 5 && mark < 7){
                                System.out.println("Trung Bình");
                            }else {
                                System.out.println("Yếu");
                            }
                        }
                    break;
                case 2:
                    if (totalStudents == 0){
                        System.out.println("Chưa có dữ liệu");
                    }else{
                        System.out.println("Số học viên đã nhập: "+ totalStudents);
                        System.out.printf("Điểm trung binh: %.2f%n",totalMark/totalStudents);
                        System.out.println("Điểm cao nhất: "+ markMax);
                        System.out.println("Điểm thấp nhất: "+ markMin);
                    }
                    break;
                case 3:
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
