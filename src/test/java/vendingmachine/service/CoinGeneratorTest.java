package vendingmachine.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import vendingmachine.domain.machine.Coin;

class CoinGeneratorTest {
    private CoinGenerator coinGenerator;

    @BeforeEach
    void setUp() {
        coinGenerator = new RandomCoinGenerator();
    }

    @Nested
    @DisplayName("랜덤 동전 생성 테스트")
    class 랜덤_동전_생성_테스트 {
        @Test
        @DisplayName("자판기가 보유하고 있는 금액으로 동전을 무작위로 생성한다.")
        void 자판기가_보유하고_있는_금액으로_동전을_무작위로_생성한다() {
            int randomAmount = coinGenerator.generate(Coin.getCoins());

            assertThat(randomAmount).isIn(Coin.getCoins());
        }
    }
}
