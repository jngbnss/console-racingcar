package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.exception.ErrorMessage;

class CarTest {

    @Test
    void 랜덤값이_4이상이면_전진한다() {
        Car car = new Car("pobi");

        car.move(4);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 랜덤값이_4미만이면_전진하지_않는다() {
        Car car = new Car("pobi");

        car.move(3);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 여러번_전진할_수_있다() {
        Car car = new Car("pobi");

        car.move(4);
        car.move(5);
        car.move(3);

        assertThat(car.getPosition()).isEqualTo(2);
    }

    @Test
    void 이름이_5자를_초과하면_예외() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.CAR_NAME_TOO_LONG.message());
    }

    @Test
    void 이름이_공백이면_예외() {
        assertThatThrownBy(() -> new Car("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.EMPTY_CAR_NAME.message());
    }
}
