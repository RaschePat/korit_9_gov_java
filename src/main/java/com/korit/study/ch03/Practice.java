package com.korit.study.ch03;

import java.util.Scanner;

public class Practice {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String customerId = "";
        String pCode = "";
        String pName = "";
        int stock = 0;
        int price = 0;
        int zipcode = 0;
        String address = "";

        System.out.print("고객 ID를 입력하세요: ");
        customerId = scanner.nextLine();
        System.out.print("상품 코드를 입력하세요: ");
        pCode = scanner.nextLine();
        System.out.print("상품명을 입력하세요: ");
        pName = scanner.nextLine();
        System.out.print("수량을 입력하세요");
        stock = scanner.nextInt();

    }
}
