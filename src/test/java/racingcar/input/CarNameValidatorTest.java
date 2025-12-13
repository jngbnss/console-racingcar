package racingcar.input;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.exception.ErrorMessage;

class CarNameValidatorTest {

    @Test
    void 빈_문자열이면_예외() {
        assertThatThrownBy(() -> CarNameValidator.validateName(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.EMPTY_CAR_NAME.message());
    }

    @Test
    void 공백이면_예외() {
        assertThatThrownBy(() -> CarNameValidator.validateName("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_5자를_초과하면_예외() {
        assertThatThrownBy(() -> CarNameValidator.validateName("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.CAR_NAME_TOO_LONG.message());
    }

    @Test
    void 쉼표가_없으면_예외() {
        assertThatThrownBy(() -> CarNameValidator.validateName("pobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INCLUDE_COMMA.message());
    }
}
