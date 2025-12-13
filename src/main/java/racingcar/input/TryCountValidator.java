package racingcar.input;

import racingcar.exception.ErrorMessage;

public class TryCountValidator {
    public static int validate(String input){
        try{
            int count = Integer.parseInt(input);
            if(count<=0){
                throw new IllegalArgumentException(ErrorMessage.INVALID_TRY_COUNT.message());
            }
            return count;
        }catch (NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.INVALID_TRY_COUNT.message());
        }
    }
}
