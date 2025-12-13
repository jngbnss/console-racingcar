package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;

    public RacingGame(List<Car> cars) {
        this.cars = cars;
    }

    public void race(List<Integer>randomValues){
        for (int i = 0; i < cars.size(); i++) {
            cars.get(i).move(randomValues.get(i));
        }
    }

    public List<Car>findWinners(){
        int max = cars.stream().mapToInt(Car::getPosition).max().orElse(0);
        return cars.stream().filter(car->car.getPosition()==max).toList();
    }
}
