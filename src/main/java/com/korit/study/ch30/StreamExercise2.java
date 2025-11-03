package com.korit.study.ch30;

import java.time.LocalDate;
import java.util.*;

import static java.time.DayOfWeek.SATURDAY;

public class StreamExercise2 {
    public static void main(String[] args) {
        // 문제 1: 짝수만 필터링
        System.out.print("문제 1.\t");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNum = numbers.stream()
                .filter(num -> num % 2 == 0).toList();
        System.out.println(evenNum);

        // 문제 2: 특정 길이 이상인 문자열 필터링
        System.out.print("문제 2.\t");
        List<String> words = Arrays.asList("cat", "elephant", "dog", "butterfly", "ant", "tiger");
        List<String> lWords = words.stream()
                .filter(word -> word.length()>=5).toList();
        System.out.println(lWords);

        // 문제 3: 특정 문자로 시작하는 이름 필터링
        System.out.print("문제 3.\t");
        List<String> names = Arrays.asList("Alice", "Bob", "Anna", "Charlie", "Andrew", "David");
        List<String> fNames = names.stream()
                .filter(name -> name.startsWith("A")).toList();
        System.out.println(fNames);

        // 문제 4: 음수 제거
        System.out.print("문제 4.\t");
        List<Integer> mixedNumbers = Arrays.asList(-5, 3, -2, 8, -1, 0, 7, -9, 4);
        List<Integer> positiveNum = mixedNumbers.stream()
                .filter(num -> num >= 0).toList();
        System.out.println(positiveNum);

        // 문제 5: 가격 범위로 상품 필터링
        System.out.print("문제 5.\t");
        class Product {
            String name;
            int price;

            public Product(String name, int price) {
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

        List<Product> products = Arrays.asList(
                new Product("노트북", 1500000),
                new Product("마우스", 30000),
                new Product("키보드", 80000),
                new Product("모니터", 300000),
                new Product("USB", 15000)
        );

        List<String> prod = products.stream()
                .filter(product -> product.getPrice() >= 50000 && product.getPrice() <= 500000)
                .map(Product::getName)
                .toList();
        System.out.println(prod);

        // 문제 6: 이메일 도메인으로 필터링
        System.out.print("문제 6.\t");
        List<String> emails = Arrays.asList(
                "user1@gmail.com",
                "admin@company.com",
                "support@gmail.com",
                "info@naver.com",
                "hello@gmail.com",
                "test@daum.net"
        );
        List<String> filteredEmail = emails.stream()
                .filter(email -> email.contains("gmail"))
                .toList();
        System.out.println(filteredEmail);

        // 문제 7: 성인만 필터링
        System.out.print("문제 7.\t");
        class Person {
            String name;
            int age;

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
                new Person("김철수", 25),
                new Person("이영희", 17),
                new Person("박민수", 30),
                new Person("정지원", 16),
                new Person("최수현", 22)
        );

        List<String> adult = people.stream()
                .filter(person -> person.getAge()>=19)
                .map(person -> person.getName()+"("+person.getAge()+")")
                .toList();
        System.out.println(adult);

        // 문제 8: 합격자 필터링
        System.out.print("문제 8.\t");
        class Student {
            String name;
            int mathScore;
            int englishScore;

            public Student(String name, int mathScore, int englishScore) {
                this.name = name;
                this.mathScore = mathScore;
                this.englishScore = englishScore;
            }

            public String getName() {
                return name;
            }

            public int getMathScore() {
                return mathScore;
            }

            public int getEnglishScore() {
                return englishScore;
            }
        }

        List<Student> students = Arrays.asList(
                new Student("김철수", 85, 90),
                new Student("이영희", 92, 88),
                new Student("박민수", 65, 70),
                new Student("정지원", 78, 85),
                new Student("최수현", 95, 92)
        );

        List<String> smartStudents = students.stream()
                .filter(student -> student.getMathScore() >= 80 && student.getEnglishScore() >= 80)
                .map(Student::getName)
                .toList();
        System.out.println(smartStudents);

        // 문제 9: 특정 키워드 포함 여부로 필터링
        System.out.print("문제 9.\t");
        List<String> articles = Arrays.asList(
                "Java 프로그래밍 기초",
                "Python으로 배우는 머신러닝",
                "Java Stream API 완벽 가이드",
                "JavaScript 최신 기능",
                "Java Spring Boot 실전",
                "React 입문 강좌"
        );
        List<String> javaClass = articles.stream()
                .filter(article -> article.contains("Java "))
                .toList();
        System.out.println(javaClass);

        // 문제 10: 재고가 있고 할인 중인 상품 필터링
        System.out.print("문제 10.\t");
        class Item {
            String name;
            int stock;
            boolean onSale;
            int price;

            public Item(String name, int stock, boolean onSale, int price) {
                this.name = name;
                this.stock = stock;
                this.onSale = onSale;
                this.price = price;
            }

            public String getName() {
                return name;
            }

            public int getStock() {
                return stock;
            }

            public boolean isOnSale() {
                return onSale;
            }

            public int getPrice() {
                return price;
            }
        }

        List<Item> items = Arrays.asList(
                new Item("노트북", 5, true, 1000000),
                new Item("마우스", 0, true, 30000),
                new Item("키보드", 10, false, 50000),
                new Item("헤드셋", 3, true, 80000),
                new Item("웹캠", 0, false, 60000)
        );

        List<String> filteredItem = items.stream()
                .filter(item -> item.getStock()>=1 && item.isOnSale())
                .map(Item::getName)
                .toList();
        System.out.println(filteredItem);

        // 보너스 1: null이 아닌 값만 필터링
        System.out.print("보너스 1.\t");
        List<String> data = Arrays.asList("apple", null, "banana", "", null, "cherry", "");
        List<String> isData = data.stream()
                .filter(noData -> noData != null && !noData.isEmpty())
                .toList();
        System.out.println(isData);

        // 보너스 2: 중복되지 않은 숫자 필터링
        System.out.print("보너스 2.\t");
        List<Integer> newNumbers = Arrays.asList(1, 2, 3, 2, 4, 5, 3, 6, 7, 5, 8);
        List<Integer> onlyNum = newNumbers.stream()
//                .filter(num -> Collections.frequency(newNumbers,num)<2)
                .filter(num -> newNumbers.stream().filter(num2 -> num2 == num).count() == 1)
                .toList();
        System.out.println(onlyNum);

        List<Integer> onlyNum2 = new ArrayList<>();
        for (Integer num : newNumbers){
            int count = 0;
            for (Integer num2 : newNumbers){
                if (num2 == num){
                    count++;
                }
            }
            if (count == 1){
                onlyNum2.add(num);
            }
        }
        System.out.println(onlyNum2);

        // 보너스 3: 주말 날짜만 필터링
        System.out.print("보너스 3.\t");
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2024, 1, 1),  // 월요일
                LocalDate.of(2024, 1, 6),  // 토요일
                LocalDate.of(2024, 1, 7),  // 일요일
                LocalDate.of(2024, 1, 10), // 수요일
                LocalDate.of(2024, 1, 13), // 토요일
                LocalDate.of(2024, 1, 14)  // 일요일
        );

        List<String> sat = dates.stream()
                .filter(date -> date.getDayOfWeek().getValue()==6 || date.getDayOfWeek().getValue()==7)
                .map(LocalDate::toString)
                .toList();
        System.out.println(sat);


    }
}
