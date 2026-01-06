package vendingmachine.domain.machine;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class MoneyTest {
    @Nested
    @DisplayName("자판기 보유 금액 생성 테스트")
    class 자판기_보유_금액_생성_테스트 {
        @Test
        @DisplayName("자판기가 보유하고 있는 금액을 생성한다.")
        void 정상_케이스() {
            assertDoesNotThrow(() -> new Money(100));
        }
    }

    @Nested
    @DisplayName("자판기 보유 금액 생성 예외 테스트")
    class 자판기_보유_금액_생성_예외_테스트 {
        @Test
        @DisplayName("금액이 10원으로 나누어떨어지지 않는 경우, 예외가 발생한다.")
        void 금액이_10원으로_나누어떨어지지_않는_경우_예외가_발생한다() {
            assertThatThrownBy(() -> new Money(5))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 금액은 10으로 나누어떨어져야 합니다. 다시 입력해주세요.");
        }

        @Test
        @DisplayName("금액이 100원 미만인 경우, 예외가 발생한다.")
        void 금액이_100원_미만인_경우_예외가_발생한다() {
            assertThatThrownBy(() -> new Money(10))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 금액은 100원부터 입력 가능합니다. 다시 입력해주세요.");
        }
    }
}
