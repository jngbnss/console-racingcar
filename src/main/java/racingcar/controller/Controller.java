package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.model.Racing;
import racingcar.view.OutputView;

public class Controller {
    OutputView outputView = new OutputView();
    public void run(){
        //경주할 자동차 이름 입력(쉼표로 구분)
        outputView.inputRacingCarNamePrompt();
        //입력값받기
        String inputCarNames = Console.readLine();
        // 시도할 횟수 묻기
        outputView.inputRacingRoundPrompt();
        // 입력받기
        String inputRoundsStr = Console.readLine();
        int inputRounds = Integer.parseInt(inputRoundsStr);

        //검증 다하고

        // 실행결과 한 횟수마다 진행
        Racing racing = new Racing(inputCarNames, inputRounds);
        racing.race();

        //최종우승자 발표
        racing.podium();

    }
}
