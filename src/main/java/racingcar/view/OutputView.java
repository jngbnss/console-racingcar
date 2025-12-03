package racingcar.view;

public class OutputView {
    public void inputRacingCarNamePrompt(){
        System.out.println("경주할 자동차 이름을 입력하세요.(쉼표로 구분)");
    }
    public void inputRacingRoundPrompt(){
        System.out.println("시도할 횟수는 몇 회인가요?");
    }
    public void podium(String result){
        System.out.println("최종 우승자 : "+result);
    }
}
