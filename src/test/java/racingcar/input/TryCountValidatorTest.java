package racingcar.input;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.exception.ErrorMessage;

class TryCountValidatorTest {

    @Test
    void 정상적인_숫자는_통과() {
        int result = TryCountValidator.validate("5");

        assertThat(result).isEqualTo(5);
    }

    @Test
    void 숫자가_아니면_예외() {
        assertThatThrownBy(() -> TryCountValidator.validate("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_TRY_COUNT.message());
    }

    @Test
    void 시도횟수_0이면_예외() {
        assertThatThrownBy(() -> TryCountValidator.validate("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 음수면_예외() {
        assertThatThrownBy(() -> TryCountValidator.validate("-1"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
