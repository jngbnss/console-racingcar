package racingcar.input;

import racingcar.exception.ErrorMessage;

public class CarNameValidator {

    private static final int MAX_NAME_LENGTH = 5;

    public static void validateName(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_CAR_NAME.message());
        }

        String[] names = input.split(",");

        for (String rawName : names) {
            String name = rawName.trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException(ErrorMessage.EMPTY_CAR_NAME.message());
            }

            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException(ErrorMessage.CAR_NAME_TOO_LONG.message());
            }
        }
        if (names.length < 2) {
            throw new IllegalArgumentException(ErrorMessage.INCLUDE_COMMA.message());
        }
    }
}
