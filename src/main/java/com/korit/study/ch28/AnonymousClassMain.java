package com.korit.study.ch28;

import java.util.concurrent.atomic.AtomicInteger;

public class AnonymousClassMain {
    public static void main(String[] args) {
        AnonymousClass a = new AnonymousClassImpl();
        a.fx1();
        System.out.println(a.fx2());

        int num = 10;
        AtomicInteger num2 = new AtomicInteger(20);

        AnonymousClass b = new AnonymousClass() {
            @Override
            public void fx1() {
                // 이거 대단한거임
                // 지역 변수를 메서드 안에서 호출하는것
                System.out.println(num);
                // num은 읽기 전용이어야한다.
                // num += 10;
                // AtomicInteger 사용
                num2.set(num2.get()+10);
            }

            @Override
            public int fx2() {
                return 0;
            }
        };

        b.fx1();
        System.out.println(num2);

    }
}
