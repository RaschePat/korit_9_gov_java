package com.korit.study.ch08;

import java.util.Scanner;

public class ProductPrices {
//    public static String[] products = new String[0];
    public static String[] products = new String[]{"아이폰 12","아이폰 13","아이폰 14","아이폰 15","아이폰 16","아이폰 17"};
//    public static int[] prices = new int[0];
    public static int[] prices = new int[]{1200000, 1300000, 1400000, 1500000, 1600000, 1700000};

    public static void main(String[] args) {
        System.out.println("[ 스마트폰 가격 ]");
        showMainMenuView();
    }

    public static void showMainMenuView() {
        Scanner scanner = new Scanner(System.in);
        boolean isExit = false;
        while (!isExit){
            System.out.println("1. 상품 추가");
            System.out.println("2. 상품 조회");
            System.out.println("3. 정보 수정");
            System.out.println("4. 상품 삭제");
            System.out.println("0. 종료");
            System.out.print("선택: ");
            int selectedNumber = scanner.nextInt();
            scanner.nextLine();

            if (selectedNumber==0){
                isExit = true;
            } else if (selectedNumber == 1){
                register();
            } else if (selectedNumber == 2){
                showProductList();
            } else if (selectedNumber == 3){

            } else if (selectedNumber == 4){

            } else {
                System.out.println("올바른 번호를 입력하세요");
            }
        }
    }
    
    public static void register(){
        Scanner scanner = new Scanner(System.in);
        String newDevice = null;
        int devicePrice = 0;
        while (true){
            System.out.println("[상품 추가 기능]");
            System.out.print("기기명: ");
            newDevice = scanner.nextLine();
            System.out.print("가격: ");
            devicePrice = scanner.nextInt();
            if (findProduct(newDevice) == null){
                break;
            }
            System.out.println("이미 등록된 기기입니다. 다시 입력하세요.");
        }
        add(newDevice, devicePrice);
        System.out.println("새 상품 추가 완료");
    }
    
    public static String findProduct(String device){
        for (String n : products){
            if (n.equals(device)){
                return n;
            }
        } return null;
    }

    public static void add(String device, int price){
        String[] newArray = new String[products.length+1];
        for(int i = 0; i < products.length; i++){
            newArray[i] = products[i];
        }
        newArray[newArray.length-1] = device;
        products = newArray;

        int[] newArray2 = new int[prices.length+1];
        for(int i = 0; i < prices.length; i++){
            newArray2[i] = prices[i];
        }
        newArray2[newArray2.length-1] = price;
        prices = newArray2;
    }

    public static void showProductList(){
        Scanner scanner = new Scanner(System.in);
        int size = 3;
        while (true){
            System.out.println("기기 가격 조회");
            System.out.println("뒤로가려면 0을 입력하세요.");
            System.out.printf("페이지 번호 입력(1 ~ %d): ",getLastPage(size));
            int selectedPage = scanner.nextInt();
            scanner.nextLine();

            if (selectedPage == 0) {
                break;
            } else if (selectedPage > getLastPage(size)) {
                System.out.println("해당 페이지는 찾을 수 없습니다.");
            } else {
                String[] namesOfPagination = pagination(products, selectedPage, size);
                int[] getPrices =  pagination(prices, selectedPage, size);
                for (int i = 0; i < namesOfPagination.length; i++){
                    System.out.printf("%d. %s : %,d원\n",i+1,namesOfPagination[i],getPrices[i]);
                }
            }
        }
    }

    public static int getLastPage(int size){
        return products.length % size == 0 ? products.length / size : products.length / size + 1;
    }

    public static String[] pagination(String[] products,int page, int size){
        int startIndex = (page - 1)*size;
        int lastPage = getLastPage(size);
        boolean isLast = page == lastPage;
        int paginationArraySize = isLast && products.length % size != 0 ? products.length % size : size;
        String[] paginationArray = new String[paginationArraySize];
        for(int i = startIndex; i < startIndex + paginationArraySize; i++){
            paginationArray[i-startIndex] = products[i];
        }
        return paginationArray;
    }

    public static int[] pagination(int[] prices, int page, int size){
        int startIndex = (page - 1)*size;
        int lastPage = getLastPage(size);
        boolean isLast = page == lastPage;
        int paginationArraySize = isLast && prices.length % size != 0 ? prices.length % size : size;
        int[] paginationArray = new int[paginationArraySize];
        for(int i = startIndex; i < startIndex + paginationArraySize; i++){
            paginationArray[i-startIndex] = prices[i];
        }
        return paginationArray;
    }

}
