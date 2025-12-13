package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RacingGameTest {

    @Test
    void 단독_우승자를_구한다() {
        Car a = new Car("a");
        Car b = new Car("b");

        a.move(4);
        b.move(3);

        RacingGame game = new RacingGame(List.of(a, b));

        List<Car> winners = game.findWinners();

        assertThat(winners).extracting(Car::getName)
                .containsExactly("a");
    }

    @Test
    void 공동_우승자를_구한다() {
        Car a = new Car("a");
        Car b = new Car("b");

        a.move(4);
        b.move(4);

        RacingGame game = new RacingGame(List.of(a, b));

        List<Car> winners = game.findWinners();

        assertThat(winners).extracting(Car::getName)
                .containsExactlyInAnyOrder("a", "b");
    }

    @Test
    void 모든_자동차가_정지한_경우도_우승자를_구한다() {
        Car a = new Car("a");
        Car b = new Car("b");

        RacingGame game = new RacingGame(List.of(a, b));

        List<Car> winners = game.findWinners();

        assertThat(winners).hasSize(2);
    }
}
