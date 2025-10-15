package com.korit.study.ch09;

public class ProductMain {

    public static void main(String[] args) {
        Product p1 = new Product();
        p1.name = "아이폰17";
        p1.price = 1200000;
//        int p1DiscountPrice = p1.discount();
        System.out.printf("""
                상품명: %s
                원가: %,d원
                할인가: %,d원
                """,p1.name,p1.price,p1.discount());
    }
}
