//// 패키지 선언 - repository 패키지에 속함
//package com.korit.study.ch22.repository;
//
//// User 엔티티 클래스 임포트
//
//import com.korit.study.ch22.entity.User;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Objects;
//
//// 사용자 데이터를 저장하고 관리하는 Repository 클래스
//public class UserRepositoryImpl2 {
//    // 싱글톤 패턴을 위한 정적 인스턴스 변수
//    private static UserRepositoryImpl2 instance;
//    // 사용자 정보를 저장하는 배열
////    private User[] users;
//    List<User> users = new ArrayList<>();
//    // 사용자 ID를 자동으로 증가시키기 위한 변수
//    private int autoIncrementId;
//
//    // private 생성자 - 외부에서 직접 인스턴스 생성 방지 (싱글톤 패턴)
//    private UserRepositoryImpl2() {
//        // 사용자 배열을 빈 배열로 초기화
//        users = new ArrayList<>();
//        // 자동 증가 ID를 1로 초기화
//        autoIncrementId = 1;
//    }
//
//    // 싱글톤 인스턴스를 반환하는 정적 메서드
//    public static UserRepositoryImpl2 getInstance() {
//        // instance가 null인지 확인 (아직 생성되지 않았는지)
//        if (Objects.isNull(instance)) {
//            // 인스턴스가 없으면 새로 생성
//            instance = new UserRepositoryImpl2();
//        }
//        // 싱글톤 인스턴스 반환
//        return instance;
//    }
//
//    // 새로운 사용자를 배열에 추가하는 메서드
//    public void insert(User user) {
//        user.setId(autoIncrementId++);
//        users.add(user);
//    }
//
//    // 사용자 이름으로 사용자를 검색하는 메서드
//    public User findByUsername(String username) {
//        // users 배열의 모든 사용자를 순회
//        for (User user : users) {
//            // 현재 사용자의 이름이 검색하려는 이름과 일치하는지 확인
//            if (user.getUsername().equals(username)) {
//                // 일치하는 사용자를 찾으면 해당 User 객체 반환
//                return user;
//            }
//        }
//        // 일치하는 사용자를 찾지 못하면 null 반환
//        return null;
//    }
//
//    // ID를 생성하는 private 메서드 (현재 사용되지 않음, 버그 있음)
//    private int generateId() {
//        // 배열의 마지막 사용자 ID + 1을 반환 (배열이 비어있으면 ArrayIndexOutOfBoundsException 발생)
//        return users[users.size()].getId() + 1;
//    }
//
//    // Object 클래스의 toString() 메서드 오버라이드
//    @Override
//    public String toString() {
//        // 문자열을 효율적으로 조합하기 위한 StringBuilder 객체 생성
//        StringBuilder stringBuilder = new StringBuilder();
//        // 시작 부분 문자열 추가
//        stringBuilder.append("User 배열: [ ");
//        // 배열의 모든 인덱스를 순회
//        for (int i = 0; i < users.size(); i++) {
//            // 현재 인덱스의 User 객체를 문자열로 변환하여 추가
//            stringBuilder.append(users.get(i).toString());
//            // 마지막 요소가 아니면
//            if (i != users.size() - 1) {
//                // 쉼표와 공백 추가 (구분자)
//                stringBuilder.append(", ");
//            }
//        }
//        // 끝 부분 문자열 추가
//        stringBuilder.append(" ]");
//
//        // 완성된 문자열 반환
//        return stringBuilder.toString();
//    }
//}