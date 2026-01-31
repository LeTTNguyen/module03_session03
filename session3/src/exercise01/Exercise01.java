package exercise01;

import java.text.NumberFormat;
import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) {
        String customerName;
        String productName;
        double productPrice;
        int quantity;
        boolean isMember;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập họ tên khách hàng: ");
        customerName = sc.nextLine();
        System.out.println("Nhập tên sản phẩm: ");
        productName= sc.nextLine();
        System.out.println("Nhập giá sản phẩm: ");
        productPrice = sc.nextDouble();
        System.out.println("Nhập số lượng mua: ");
        quantity = sc.nextInt();
        System.out.println("Nhập vào có phải là thành viên hay không (true/false): ");
        isMember = sc.nextBoolean();

        double total = productPrice * quantity;
        double sale = 0;
        if(isMember){
            sale = total * 0.1;
        }
        double vat = total * 0.08;
        double payment = total - sale + vat;

        NumberFormat nf = NumberFormat.getNumberInstance();
        System.out.printf("Khách hàng: %s",customerName);
        System.out.printf("Sản phẩm: %s",productName);
        System.out.println("Giá: "+ nf.format(productPrice)+ " VND");
        System.out.printf("Số lượng: %d%n",quantity);
        System.out.println("Thành tiền: " + nf.format(total)+ " VND");
        System.out.println("Giảm giá: "+ nf.format(sale));
        System.out.println("Tiền VAT: "+ nf.format(vat));
        System.out.println("Tổng thanh toán: "+ nf.format(payment) + " VND");
    }
}


