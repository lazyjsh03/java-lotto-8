package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Application {
    public static void main(String[] args) {
        // 로또 구입 금액 입력
        int inputMoney = Integer.parseInt(Console.readLine());

        // 금액에 맞게 로또 구매
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < inputMoney / 1000; i++) {
            lottoList.add(buyLotto());
        }

        // 당첨 번호 입력
        StringTokenizer tokenizer = new StringTokenizer(Console.readLine());
    }

    // 로또 발행 메서드
    public static Lotto buyLotto() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    }
}
