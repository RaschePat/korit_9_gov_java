package com.korit.study.ch27;

public class BuilderMain {
    public static void main(String[] args) {
        BuilderStudy builderStudy = new BuilderStudy("김준일",32);
        BuilderStudy builderStudy1 = BuilderStudy.builder()
                .value1("김준일")
                .value2(22)
                .build();


        Product product = Product.builder().name("상품1").price(1000).size("L").build();
        Product product2 = Product.builder().name("상품2").price(12000).size("s").build();
        System.out.println(product);
        System.out.println(product2);

        ComputerBuilder computerBuilder = Computer.builder();
        computerBuilder.setCpu("i7");
        computerBuilder.setRam(8);
        Computer computer = computerBuilder.build();

        // 위 과정을 간소화
        ComputerBuilder computerBuilder2 = Computer.builder().cpu("i5").ram(16);
        Computer computer2 = computerBuilder2.build();

        // 위 과정을 한번 더 간소화
        // computerBuilder3.build()를 한번에 호출 가능
        // computerBuilder3 = Computer.builder().cpu("i5").ram(16)임
        // 그렇게 되면 ComputerBuilder로 생성할 필요 X
        Computer computer3 = Computer.builder().cpu("i5").ram(16).build();


    }

}
