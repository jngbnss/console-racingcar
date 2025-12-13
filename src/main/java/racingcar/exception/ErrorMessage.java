package racingcar.exception;

public enum ErrorMessage {
    EMPTY_CAR_NAME("자동차 이름은 비어 있을 수 없습니다."),
    CAR_NAME_TOO_LONG("자동차 이름은 5자를 초과할 수 없습니다."),
    INCLUDE_COMMA("잘못된 구분자입니다. ','가 포함되어야 합니다."),
    INVALID_TRY_COUNT("시도 횟수는 1 이상의 숫자여야 합니다.");


    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
