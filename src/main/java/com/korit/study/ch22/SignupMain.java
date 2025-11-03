// 패키지 선언 - 이 클래스가 속한 패키지 경로
package com.korit.study.ch22;

// 로그인 데이터 전송 객체(DTO) 임포트
import com.korit.study.ch22.dto.SigninDto;
// 회원가입 데이터 전송 객체(DTO) 임포트
import com.korit.study.ch22.dto.SignupDto;
// 사용자 데이터를 관리하는 Repository 임포트
import com.korit.study.ch22.repository.UserRepositoryImpl;
// 로그인 서비스 구현체 임포트
import com.korit.study.ch22.service.SigninServiceImpl;
// 회원가입 서비스 임포트
import com.korit.study.ch22.service.SignupService;

// CompositeName 임포트 (실제로 사용되지 않음 - 불필요한 import)
// 사용자 입력을 받기 위한 Scanner 클래스 임포트
import java.util.Scanner;

// 회원가입 및 로그인 기능을 제공하는 메인 클래스
public class SignupMain {
    // 프로그램의 진입점(Entry Point)인 main 메서드
    public static void main(String[] args) {
        // 회원가입 서비스의 싱글톤 인스턴스를 가져옴
        SignupService signupService = SignupService.getInstance();
        // 로그인 서비스의 싱글톤 인스턴스를 가져옴
        SigninServiceImpl signinService = SigninServiceImpl.getInstance();
        // 콘솔에서 사용자 입력을 받기 위한 Scanner 객체 생성
        Scanner scanner = new Scanner(System.in);

        // 프로그램의 메인 루프 - 사용자가 종료할 때까지 무한 반복
        while (true) {
            // 메뉴 타이틀 출력
            System.out.println("[회원가입, 로그인]");
            // 메뉴 옵션 1번 출력
            System.out.println("1. 회원가입");
            // 메뉴 옵션 2번 출력
            System.out.println("2. 로그인");
            // 메뉴 옵션 3번 출력
            System.out.println("3. 가입된 회원 전체 조회");
            // 종료 옵션 출력
            System.out.println("q. 종료");
            // 메뉴 선택 입력 프롬프트 출력
            System.out.print("선택 >> ");
            // 사용자가 입력한 메뉴 선택값을 문자열로 읽어서 저장
            String selectedMenu = scanner.nextLine();

            // 'q' 또는 'Q' 입력 시 (대소문자 구분 없이 비교)
            if ("q".equalsIgnoreCase(selectedMenu)) {
                // 프로그램 종료 안내 메시지 출력
                System.out.println("프로그램 종료 중...");
                // while 루프 탈출 (프로그램 종료로 이동)
                break;
                // '1' 입력 시 회원가입 처리
            } else if ("1".equals(selectedMenu)) {
                // 회원가입 섹션 시작 메시지 출력
                System.out.println("[ 회원가입 ]");
                // 회원가입 정보를 담을 DTO 객체 생성
                SignupDto signupDto = new SignupDto();
                // 사용자 이름 입력 및 유효성 검사 루프
                while (true) {
                    // 사용자 이름 입력 요청 출력
                    System.out.print("사용자이름: ");
                    // 입력받은 사용자 이름을 DTO에 저장
                    signupDto.setUsername(scanner.nextLine());
                    // 사용자 이름 중복 검사 (중복되지 않으면 true 반환)
                    if (signupService.isValidDuplicatedUsername(signupDto.getUsername())) {
                        // 유효한 사용자 이름이면 루프 탈출
                        break;
                    }
                    // 중복된 사용자 이름일 경우 에러 메시지 출력
                    System.out.println("이미 사용중인 사용자이름입니다.");
                }
                // 비밀번호 입력 및 유효성 검사 루프
                while (true) {
                    // 비밀번호 입력 요청 출력
                    System.out.print("비밀번호: ");
                    // 입력받은 비밀번호를 DTO에 저장
                    signupDto.setPassword(scanner.nextLine());
                    // 비밀번호 유효성 검사 (공백이 아닌지 확인)
                    if (signupService.isValidPassword(signupDto.getPassword())) {
                        // 유효한 비밀번호면 루프 탈출
                        break;
                    }
                    // 비밀번호가 공백일 경우 에러 메시지 출력
                    System.out.println("비밀번호는 공백일 수 없습니다. 다시 입력하세요.");
                }
                // 비밀번호 확인 입력 및 일치 여부 검사 루프
                while (true) {
                    // 비밀번호 확인 입력 요청 출력
                    System.out.print("비밀번호확인: ");
                    // 입력받은 확인 비밀번호를 DTO에 저장
                    signupDto.setConfirmPassword(scanner.nextLine());
                    // 비밀번호와 확인 비밀번호가 일치하는지 검사
                    if (signupService.isValidConfirmPassword(signupDto.getPassword(), signupDto.getConfirmPassword())) {
                        // 일치하면 루프 탈출
                        break;
                    }
                    // 비밀번호가 일치하지 않으면 에러 메시지 출력
                    System.out.println("비밀번호가 일치하지 않습니다. 다시 입력하세요.");
                }

                // 모든 유효성 검사를 통과한 회원가입 정보를 DB에 저장
                signupService.signup(signupDto);
                // 회원가입 성공 메시지 출력
                System.out.println("<< 회원가입 완료 >>");

                // '2' 입력 시 로그인 처리
            } else if ("2".equals(selectedMenu)) {
                // SigninDto를 생성하여 로그인 정보 입력 받음(공백확인)
                // 유효성 검사 완료 후 signin() 호출
                // 로그인 섹션 시작 메시지 출력
                System.out.println("[ 로그인 ]");
                // 로그인 정보를 담을 DTO 객체 생성
                SigninDto signinDto = new SigninDto();
                // 사용자 이름 입력 및 공백 검사 루프
                while (true) {
                    // 사용자 이름 입력 요청 출력
                    System.out.print("사용자이름: ");
                    // 입력받은 사용자 이름을 DTO에 저장
                    signinDto.setUsername(scanner.nextLine());
                    // 사용자 이름이 공백이 아닌지 검사 (!isEmpty = 비어있지 않음)
                    if (!signinService.isEmpty(signinDto.getUsername())) {
                        // 공백이 아니면 루프 탈출
                        break;
                    }
                    // 공백이면 에러 메시지 출력
                    System.out.println("사용자 이름을 입력하세요.");
                }
                // 비밀번호 입력 및 공백 검사 루프
                while (true) {
                    // 비밀번호 입력 요청 출력
                    System.out.print("비밀번호: ");
                    // 입력받은 비밀번호를 DTO에 저장
                    signinDto.setPassword(scanner.nextLine());
                    // 비밀번호가 공백이 아닌지 검사
                    if (!signinService.isEmpty(signinDto.getPassword())) {
                        // 공백이 아니면 루프 탈출
                        break;
                    }
                    // 공백이면 에러 메시지 출력
                    System.out.println("비밀번호를 입력하세요.");
                }
                // 입력받은 로그인 정보로 로그인 시도 (성공/실패 메시지는 signin 메서드 내부에서 처리)
                signinService.signin(signinDto);


                // '3' 입력 시 회원 전체 조회
            } else if ("3".equals(selectedMenu)) {
                // 회원 전체 조회 섹션 시작 메시지 출력
                System.out.println("[ 가입된 회원 전체 조회 ]");
                // UserRepository의 싱글톤 인스턴스에서 toString()을 호출하여 모든 회원 정보 출력
                System.out.println(UserRepositoryImpl.getInstance().toString());
            }
            // else가 없으므로 잘못된 입력은 무시하고 메뉴를 다시 표시
        }

        // while 루프 종료 후 (break로 탈출 시) 프로그램 종료 완료 메시지 출력
        System.out.println("프로그램 종료 완료");
    }
}