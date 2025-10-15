package com.korit.study.ch03;

import java.util.Scanner;

public class StudentInfoSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("학생 이름을 입력하세요: ");
        String name = scanner.next();
        System.out.print("나이를 입력하세요: ");
        int age = scanner.nextInt();
        System.out.print("학년을 입력하세요: ");
        int grade = scanner.nextInt();
        System.out.print("국어 점수를 입력하세요: ");
        int kscore = scanner.nextInt();
        System.out.print("영어 점수를 입력하세요: ");
        int escore = scanner.nextInt();
        System.out.print("수학 점수를 입력하세요: ");
        int mscore = scanner.nextInt();
        scanner.nextLine();
        System.out.print("자기소개를 입력하세요: ");
        String selfpr = scanner.nextLine();

        String school = age > 16 ? "고등학교" : age > 13 ? "중학교" : "초등학교";
        int totalScore = kscore+escore+mscore;
        double average = totalScore/3.0;
        String mark = average >= 95 ? "A+" :
                          average >= 90 ? "A" :
                              average >= 85 ? "B+" :
                                  average >= 80 ? "B" :
                                      average >= 75 ? "C+" :
                                          average >= 70 ? "C" :
                                              average >= 65 ? "D+" :
                                                  average >= 60 ? "D" : "F";

        System.out.println("=== 학생 정보 ===");
        System.out.println(String.format("""
                이름: %s
                나이: %d세 (%s %d학년)
                성적:
                  국어: %d점
                  영어: %d점
                  수학: %d점
                  평균: %.1f점 (학점: %s)
                자기소개: %s""",name,age,school,grade,kscore,escore,mscore,average,mark,selfpr));
        scanner.close();
    }
}
