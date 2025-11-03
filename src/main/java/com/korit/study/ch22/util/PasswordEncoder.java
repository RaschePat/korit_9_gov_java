// 패키지 선언 - util(유틸리티) 패키지에 속함
package com.korit.study.ch22.util;

// 객체 관련 유틸리티 메서드를 제공하는 Objects 클래스 임포트
import java.util.Objects;

// 비밀번호를 암호화하고 검증하는 유틸리티 클래스
public class PasswordEncoder {

    // 암호화에 사용될 비밀 키 (상수)
    // static: 클래스 레벨 변수, final: 변경 불가능
    private static final String secrete = "암호화비밀번호";

    // 평문 문자열을 암호화된 해시 문자열로 변환하는 정적 메서드
    public static String encode(String str) {
        // 입력 문자열이 null인지 확인
        if (Objects.isNull(str)) {
            // null이면 null 반환 (암호화 불가)
            return null;
        }
        // 입력 문자열의 해시코드를 생성하고 unsigned long으로 변환
        // (음수 방지를 위해 unsigned로 변환)
        long hash = Integer.toUnsignedLong(Objects.hash(str));
        // 원본 해시값에 비밀키의 해시값을 더하여 최종 암호화된 해시값 생성
        long encodedHash = hash + Objects.hash(secrete);
        // long 타입의 해시값을 16진수 문자열로 변환하여 반환
        return Long.toHexString(encodedHash);
    }

    // 평문과 암호문이 일치하는지 검증하는 정적 메서드
    public static boolean match(String 평문, String 암호문) {
        // 평문 또는 암호문이 null인지 확인
        if (Objects.isNull(평문) || Objects.isNull(암호문)) {
            // 둘 중 하나라도 null이면 false 반환 (비교 불가)
            return false;
        }
        // 평문을 암호화한 결과와 주어진 암호문이 같은지 비교하여 결과 반환
        return encode(평문).equals(암호문);
    }
}