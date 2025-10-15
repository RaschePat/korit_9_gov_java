package com.korit.study.ch18;

public class 다형성 {
    public static void main(String[] args) {
        전원[] 전원들 = new 전원[2];
        전원들[0] = new 컴퓨터(20);
        전원들[1] = new 조명(10);

        for (전원 p : 전원들){
            p.켠다();
        }

        for (전원 p : 전원들){
            p.끈다();
        }

        for (전원 p : 전원들){
            // 전자기기로 다운캐스팅
            System.out.println(((전자기기)p).get전압());
        }

        for (전원 p : 전원들){
            // instance => 생성된 객체
            // p instanceof 컴퓨터 => 컴퓨터로 생성된 객체인가?
            if (p instanceof 컴퓨터){
                ((컴퓨터)p).바이오스부팅();
            } else if (p instanceof 조명){
                ((조명)p).조명교체필요();
            }
        }
    }
}
