package com.korit.study.ch28;

class HomeButtonClickListener implements ClickListener{
    @Override
    public void onClick() {
        System.out.println("홈으로 이동합니다.");
    }
}

class LoginButtonClickListener implements ClickListener{
    @Override
    public void onClick() {
        System.out.println("홈으로 이동합니다.");
    }
}



public class ButtonMain extends Button {
    public static void main(String[] args) {
        Button button = new Button();

        ClickListener clickListener = new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("버튼을 클릭하였습니다.");
            }
        };
        button.setClickListener(clickListener);

        Button homeButton = new Button();
        HomeButtonClickListener homeButtonClickListener = new HomeButtonClickListener();
        homeButton.setClickListener(homeButtonClickListener);
        homeButton.click();

        Button loginButton = new Button();
        LoginButtonClickListener loginButtonClickListener = new LoginButtonClickListener();
        loginButton.setClickListener(loginButtonClickListener);
        loginButton.click();
        
        // 람다
        Button shopButton = new Button();
        shopButton.setClickListener(()-> System.out.println("상점으로 이동합니다."));
        shopButton.click();
//        button.setClickListener(new ClickListener() {
//            @Override
//            public void onClick() {
//                System.out.println("\"버튼이 클릭되었습니다!\"");
//            }
//        });


        button.click();
    }
}
