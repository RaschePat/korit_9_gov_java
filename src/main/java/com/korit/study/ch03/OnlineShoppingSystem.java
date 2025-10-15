package com.korit.study.ch03;

import java.util.Scanner;

public class OnlineShoppingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String customerId = "";
        String pCode = "";
        String pName = "";
        int count = 0;
        int price = 0;
        int postAddress = 0;
        String address ="";
        System.out.print("고객 ID를 입력하세요: ");
        customerId = scanner.next();
        System.out.print("상품 코드를 입력하세요: ");
        pCode= scanner.next();
        scanner.nextLine();
        System.out.print("상품명을 입력하세요: ");
        pName= scanner.nextLine();
        System.out.print("수량을 입력하세요: ");
        count= scanner.nextInt();
        System.out.print("단가를 입력하세요: ");
        price= scanner.nextInt();
        System.out.print("우편번호를 입력하세요: ");
        postAddress= scanner.nextInt();
        scanner.nextLine();
        System.out.print("배송 주소를 입력하세요: ");
        address= scanner.nextLine();

        int pPrice = count * price;
        boolean freeDelivery = pPrice >= 30000;
        int deliveryService = freeDelivery ? 0 : 3000;
        String isFree = freeDelivery ? "무료 (3만원 이상 구매)" : "3,000원";
        int totalPrice = pPrice + deliveryService;

        System.out.println("=== 주문 확인서 ===");
        System.out.println(String.format("""
                고객 ID: %s
                상품 정보:
                  - 상품 코드: %s
                  - 상품명: %s
                  - 단가: %,d원 x %d개 = %,d원
                배송 정보:
                  - 우편번호: %s
                  - 주소: %s
                  - 배송비: %s
                총 결제 금액: %,d원""",
                customerId,pCode,pName,price,count,pPrice,
                postAddress,address,isFree,totalPrice));
        scanner.close();
    }
}
