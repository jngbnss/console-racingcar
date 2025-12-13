package racingcar.controller;


import java.util.List;
import racingcar.input.InputHandler;
import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.util.RandomNumberGenerator;
import racingcar.view.OutputView;

public class Controller {
    private final InputHandler inputHandler;
    private final RandomNumberGenerator randomNumberGenerator;
    private final OutputView outputView;

    public Controller(InputHandler inputHandler, RandomNumberGenerator randomNumberGenerator, OutputView outputView) {
        this.inputHandler = inputHandler;
        this.randomNumberGenerator = randomNumberGenerator;
        this.outputView = outputView;
    }

    public void run(){
        List<Car> cars = inputHandler.readCars();
        int tryCount = inputHandler.readTryCount();

        RacingGame game = new RacingGame(cars);
        
        outputView.printResultHeader();

        for (int i = 0; i < tryCount; i++) {
            List<Integer> randomValues = cars.stream().map(car -> randomNumberGenerator.generate()).toList();

            game.race(randomValues);
            outputView.printRound(cars);

        }
        outputView.printWinners(game.findWinners());
    }
}
