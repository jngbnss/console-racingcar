package racingcar.model;

import racingcar.exception.ErrorMessage;

public class Car {
    private final String name;
    private int position;
    //기능 자동차 이름 입력받기

    public Car(String name) {
        // 검증을 진행할까?
        validate(name);
        this.name = name;
        this.position = 0;
    }

    private void validate(String name){
        if(name==null||name.isBlank()){
            throw new IllegalArgumentException(ErrorMessage.EMPTY_CAR_NAME.message());
        }
        if(name.length()>5){
            throw new IllegalArgumentException(ErrorMessage.CAR_NAME_TOO_LONG.message());
        }

    }
    public void move(int random){
        if(random>=4){
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}

    /*
    private String inputCarNames;
    private int inputRounds;
    private int maximum=0;

    private String[] cars;
    LinkedHashMap<String, String> points = new LinkedHashMap<>();
    // 이거쓰면 자동정렬되니까

    public Racing(String inputCarNames, int inputRounds) {
        this.inputCarNames = inputCarNames;
        this.inputRounds = inputRounds;
    }

    private void func() {
        cars = inputCarNames.split(",");
    }

    private void func1() {
        for (String car : cars) {
            points.put(car, "");
        }
    }

    public void race() {
        // 자동차 초기화
        cars = inputCarNames.split(",");
        for (String car : cars) {
            points.put(car, ""); // 초기 이동 기록
        }
        // 라운드 반복
        for (int i = 0; i < inputRounds; i++) {
            for (String car : cars) {
                // 랜덤 조건: 0~9 중 >4이면 전진
                if (Randoms.pickNumberInRange(0, 9) > 4) {
                    points.put(car, points.get(car) + "-");
                }
            }
            for (String car : cars) {
                System.out.println(car + " :" + points.get(car));
            }
            System.out.println();
        }
    }

    public String podium(){
        String result = "";
        for (String value : points.values()) {
            maximum = Math.max(maximum,Integer.parseInt(value));
        }
        for (Entry<String, String> entry : points.entrySet()) {
            if(entry.getValue().equals(String.valueOf(maximum))){
                result+=entry.getKey();
                result+=",";
            }
        }
        String finalResult = result.substring(0, result.length() - 1);
        return finalResult;
    }
*/