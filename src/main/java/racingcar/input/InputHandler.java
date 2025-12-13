package racingcar.input;

import static racingcar.input.CarNameValidator.validateName;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import racingcar.model.Car;

public class InputHandler {

    public List<Car>readCars(){
        System.out.println("경주할 자동차 이름을 입력하세요.(쉼표로 구분)");
        String input = Console.readLine();

        validateName(input);

        return parseCars(input);
    }


    public List<Car> parseCars(String input){
        validateName(input);
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Car::new)
                .toList();
    }

    public int readTryCount(){
        System.out.println("시도할 횟수는 몇 회 인가요?");
        String input = Console.readLine();
        return TryCountValidator.validate(input);
    }
}
