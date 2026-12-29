package ch07;

//입력받은 원(month)의 마지막 날짜를 출력하세요 / 코드 줄의 절략 가독성이 좋은 코드가 좋은 코드
public class SwitchTest {
    public static void main(String[] args) {
        int month = 9;

        //vo3 리팩토리
        switch (month){
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            default:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
        }

        //vo2 리팩토리
        switch (month){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
        }

        // v01
        switch (month){
            case 1:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switcj문 구문 멈춤
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break; // switcj문 구문 멈춤
            case 3:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switcj문 구문 멈춤
            case 4:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break; // switcj문 구문 멈춤
            case 5:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switcj문 구문 멈춤
            case 6:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break; // switcj문 구문 멈춤
            case 7:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switcj문 구문 멈춤
            case 8:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switcj문 구문 멈춤
            case 9:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break; // switcj문 구문 멈춤
            case 10:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switcj문 구문 멈춤
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break; // switcj문 구문 멈춤
            case 12:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break; // switcj문 구문 멈춤

        }

    }
}
