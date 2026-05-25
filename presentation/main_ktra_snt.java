package presentation;

import java.util.Scanner;

public class main_ktra_snt {
    static void main() {
        int a = 0;
        Scanner input = new Scanner(System.in);


        while (true) {
            System.out.print("Nhập vào một số nguyên: ");
            try{
            a = input.nextInt();
            if(a <= 0)
                System.out.println("số nhập vào không hợp lệ để kiểm tra số nguyên tố");
            else
                break;
            }
            catch (Exception e){
                System.out.println("Vui lòng nhập số nguyên.");
                input.nextLine();
            }
        }
        boolean isPrime = true;
        for(int i = 2; i <= Math.sqrt(a); i++){
            if(a % i == 0){
                isPrime = false;
                break;
            }
        }
        if(isPrime){
            System.out.println(a + " là số nguyên tố");
        }else
            System.out.println(a + " không là số nguyên tố");
    }
}
