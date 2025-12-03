package racingcar.model;

import static java.lang.Integer.parseInt;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Racing {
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
}