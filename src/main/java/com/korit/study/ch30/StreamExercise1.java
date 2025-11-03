package com.korit.study.ch30;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExercise1 {
    public static void main(String[] args) {
        // 문제 1 대문자 출력
        System.out.print("문제 1\t");
        List<String> names = Arrays.asList("alice", "bob", "charlie", "david");
        List<String> capNames = names.stream()
                .map(name -> name.toUpperCase())
                .collect(Collectors.toList());
        System.out.println(capNames);

        // 문제 2 제곱 출력
        System.out.print("문제 2.\t");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> powNumbers = numbers.stream()
                .map(number -> number*number)
                .collect(Collectors.toList());
        System.out.println(powNumbers);

        // 문제 3 문자열 길이 출력
        System.out.print("문제 3\t");
        List<String> words = Arrays.asList("Java", "Stream", "API", "Programming");
        List<Integer> wordsLength = words.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println(wordsLength);

        // 문제 4 가격에 세금 추가
        System.out.print("문제 4\t");
        List<Double> prices = Arrays.asList(100.0, 200.0, 150.0, 300.0);
        List<Double> taxPrices = prices.stream()
                .map(price -> price+price*0.1)
                .collect(Collectors.toList());
        System.out.println(taxPrices);

        // 문제 5 객체에서 특정 필드 추출
        System.out.print("문제 5\t");
        class Person {
            private String name;
            private int age;

            public Person(String name, int age) {
                this.name = name;
                this.age = age;
            }

            public String getName() {
                return name;
            }

            public int getAge() {
                return age;
            }
        }

        List<Person> people = Arrays.asList(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 35)
        );

        List<String> peopleName = people.stream()
                .map(Person::getName)
                .collect(Collectors.toList());
        System.out.println(peopleName);


        // 문제 6 문자열 포맷팅
        System.out.print("문제 6\t");
        List<String> usernames = Arrays.asList("john", "mary", "steve");
        List<String> usernames2 = usernames.stream()
                .map(username -> "USER: "+username)
                .collect(Collectors.toList());
        System.out.println(usernames2);

        // 문제 7 여러 필드를 조합한 새 객체 생성
        System.out.print("문제 7\t");
        class Employee {
            String name;
            double salary;

            public Employee(String name, double salary) {
                this.name = name;
                this.salary = salary;
            }

            public String getName() {
                return name;
            }

            public double getSalary() {
                return salary;
            }
        }

        class EmployeeDTO {
            String displayName;
            String salaryInfo;

            public EmployeeDTO(String displayName, String salaryInfo) {
                this.displayName = displayName;
                this.salaryInfo = salaryInfo;
            }

            public String getDisplayName() {
                return displayName;
            }

            public String getSalaryInfo() {
                return salaryInfo;
            }

            @Override
            public String toString() {
                return "EmployeeDTO(" + displayName + ", " + salaryInfo + ")";
            }
        }

        List<Employee> employees = Arrays.asList(
                new Employee("Kim", 50000),
                new Employee("Lee", 60000)
        );

        List<EmployeeDTO> employeeString = employees.stream()
                .map(employee -> new EmployeeDTO(
                    "Mr./Ms. "+ employee.getName(),
                    "Salary" + employee.getSalary()
                )).collect(Collectors.toList());
        System.out.println(employeeString);

        // 추가 문제 1 문자열 첫 글자 추출
        System.out.print("추가 문제 1\t");
        List<String> cities = Arrays.asList("Seoul", "Busan", "Incheon", "Daegu", "Gwangju");
        List<String> cityFirst = cities.stream()
                .map(city -> city.substring(0,1))
                .toList();
        System.out.println(cityFirst);

        // 추가 문제 2 불린 값 반전
        System.out.print("추가 문제 2\t");
        List<Boolean> flags = Arrays.asList(true, false, true, true, false);
        List<Boolean> rFlags = flags.stream()
                .map(flag -> !flag)
                .toList();
        System.out.println(rFlags);

        // 추가 문제 3 온도 단위 변환 (섭씨 → 화씨)
        System.out.print("추가 문제 3\t");
        List<Double> celsius = Arrays.asList(0.0, 25.0, 100.0, -10.0);
        List<Double> fahrenheit = celsius.stream()
                .map(c -> (c * 9/5) + 32)
                .toList();
        System.out.println(fahrenheit);

        // 추가 문제 4 문자열 앞뒤 공백 제거
        System.out.print("추가 문제 4\t");
        List<String> messyData = Arrays.asList("  hello  ", "world   ", "  java", "   stream   ");
        List<String> organizedData = messyData.stream()
                .map(String::trim)
                .toList();
        System.out.println(organizedData);

        // 추가 문제 5 이메일 도메인 추출
        System.out.print("추가 문제 5\t");
        List<String> emails = Arrays.asList(
                "user1@gmail.com",
                "admin@company.co.kr",
                "support@naver.com",
                "info@daum.net"
        );
        List<String> domain = emails.stream()
                .map(email -> email.substring(email.indexOf("@")+1))
                .toList();
        System.out.println(domain);

        // 추가 문제 6 나이를 출생연도로 변환
        System.out.print("추가 문제 6\t");
        List<Integer> ages = Arrays.asList(25, 30, 35, 20, 45);
        int currentYear = 2024;
        List<Integer> birthYear = ages.stream()
                .map(a -> currentYear - a)
                .toList();
        System.out.println(birthYear);

        // 추가 문제 7 상품명과 가격 결합
        System.out.print("추가 문제 7\t");
        class Item {
            String name;
            int price;

            public Item(String name, int price) {
                this.name = name;
                this.price = price;
            }

            public String getName() {
                return name;
            }

            public int getPrice() {
                return price;
            }

        }

        List<Item> items = Arrays.asList(
                new Item("사과", 3000),
                new Item("바나나", 2000),
                new Item("오렌지", 5000)
        );

        List<String> itemList = items.stream()
               .map(item -> item.getName()+"("+item.getPrice()+"원)")
               .toList();
        System.out.println(itemList);

        // 추가 문제 8 학생 성적 등급 변환
        System.out.print("추가 문제 8\t");
        class Student {
            String name;
            int score;

            public Student(String name, int score) {
                this.name = name;
                this.score = score;
            }

            public String getName() {
                return name;
            }

            public int getScore() {
                return score;
            }

            public void setScore(int score) {
                this.score = score;
            }
        }

        List<Student> students = Arrays.asList(
                new Student("김철수", 95),
                new Student("이영희", 82),
                new Student("박민수", 76),
                new Student("정지원", 68)
        );

        List<String> studentInfo = students.stream()
                .map(student -> {
                    int score = student.getScore();
                    String grade = null;
                    if (score>=90){
                        grade = "A";
                    } else if (score>=80){
                        grade = "B";
                    }else if (score>=70){
                        grade = "C";
                    }else{
                        grade = "D";
                    }
                    return student.getName()+": "+grade;
                })
                .toList();
        System.out.println(studentInfo);

        // 추가 문제 9 파일 경로에서 파일명 추출
        System.out.print("추가 문제 9\t");
        List<String> filePaths = Arrays.asList(
                "/home/user/documents/report.pdf",
                "/var/log/system.log",
                "C:\\Users\\Admin\\Desktop\\image.jpg",
                "/downloads/music.mp3"
        );

        List<String> fileNames = filePaths.stream()
                .map(filePath -> filePath.replaceAll("\\\\","/"))
                .map(filePath -> filePath.substring(filePath.lastIndexOf("/")+1))
                .toList();
        System.out.println(fileNames);

        // 추가 문제 10: 전화번호 포맷팅
        System.out.print("추가 문제 10\t");
        List<String> phoneNumbers = Arrays.asList(
                "01012345678",
                "01098765432",
                "01055556666",
                "01011112222"
        );

        List<String> formatNumbers = phoneNumbers.stream()
                .map(number -> number.substring(0,3)+"-"+number.substring(3,7)+"-"+number.substring(7))
                .toList();
        System.out.println(formatNumbers);
    }
}

