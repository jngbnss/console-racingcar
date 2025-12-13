package racingcar.view;

import java.util.stream.Collectors;
import racingcar.model.Car;
import java.util.List;

public class OutputView {

    public void printResultHeader() {
        System.out.println("\n실행 결과");
    }

    public void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<Car> winners) {
        String result = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : " + result);
    }
}
