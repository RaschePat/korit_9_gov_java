package com.korit.study.ch02;

public class Exercise_0919_1 {
    public static void main(String[] args) {
        int baseSalary = 4000000;    // 기본급
        int workYears = 12;          // 근무년수
        int position = 3;            // 직급코드 (1:사원, 2:대리, 3:과장, 4:부장)
        int overtimeHours = 15;      // 야근시간

        // 여기에 삼항 연산자를 사용한 계산 로직을 작성하세요
        // 직급수당 계산 - 직급수당: 사원(0), 대리(50만), 과장(100만), 부장(200만)
        int positionAllowance = position == 1 ? 0 :
                                position == 2 ? 500000 :
                                position == 3 ? 1000000 :
                                position == 4 ? 2000000 : 0;

        // 연차수당 계산 (기본급 기준 %) - 연차수당: 3년 미만(0%), 3-7년(5%), 7-15년(10%), 15년 이상(20%)
        int yearARatio = workYears < 3 ? 0 : workYears < 7 ? 5 : workYears < 15 ? 10 : 20;
        int yearAllowance = (int)(baseSalary*(yearARatio*0.01));

        // 야근수당 계산 - 야근수당: 10시간 이하(시간당 1만원), 초과시(시간당 1.5만원)
        int overTen = overtimeHours > 10 ? overtimeHours-10 : 0;
        int overtimePayment = overTen > 0 ? 10 * 10000 + overTen * 15000 : overtimeHours * 10000;

        // 강사님 풀이
//        boolean isOverTime = overtimeHours - 10 > 0;
//        int baseOvertime = isOverTime ? 10 : overtimeHours;
//        int overTime = isOverTime ? overtimeHours - 10 : 0;


        // 특별보너스 계산 - 특별보너스: 부장이면서 15년 이상 근무시 50만원 추가
        int specialBonus = (position == 4) && (workYears >= 15) ? 500000 : 0;

        // 총 지급액 계산
        int totalSalary = baseSalary + positionAllowance + yearAllowance + overtimePayment + specialBonus;

        // 세금 계산 - 세금: 총급여 500만원 이하(10%), 초과시(15%)
        double taxRate = totalSalary > 5000000 ? 0.15 : 0.1;
        int tax = (int) (totalSalary*taxRate);

        // 실수령액 계산
        int finalSalary = totalSalary-tax;

        // 직급명 출력용
        String positionName = position == 1 ? "사원" : position == 2 ? "대리" : position == 3 ? "과장" : position == 4 ? "부장" : "입력 오류";

        // 결과 출력
        System.out.println("=== 급여 명세서 ===");
        System.out.println("기본급: " + String.format("%,d", baseSalary) + "원");
        System.out.println("직급: " + positionName);
        System.out.println("직급수당: " + String.format("%,d", positionAllowance) + "원");
        System.out.println("연차수당: " + String.format("%,d", yearAllowance) + "원" + "(" + yearARatio + "%)");
        System.out.printf("야근수당: %,d원(기본 %d시간 + 초과 %d시간)\n",overtimePayment, overtimeHours-overTen, overTen);
        System.out.println("특별보너스: " + String.format("%,d", specialBonus) + "원");
        System.out.println("총 지급액: " + String.format("%,d", totalSalary) + "원");
        System.out.println("세금(15%): " + String.format("%,d", tax) + "원");
        System.out.println("실수령액: " + String.format("%,d", finalSalary) + "원");
    }
}
