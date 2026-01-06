package vendingmachine.domain.machine;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ProductTest {
    @Nested
    @DisplayName("상품 생성 테스트")
    class 상품_생성_테스트 {
        @Test
        @DisplayName("상품을 생성한다.")
        void 상품을_생성한다() {
            assertDoesNotThrow(() -> new Product("사이다", 1000, 10));
        }
    }

    @Nested
    @DisplayName("상품 생성 예외 테스트")
    class 상품_생성_예외_테스트 {
        @Test
        @DisplayName("상품명이 한글이 아닌 경우, 예외가 발생한다.")
        void 상품명이_한글이_아닌_경우_예외가_발생한다() {
            assertThatThrownBy(() -> new Product("cider", 1000, 10))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 상품명은 한글만 가능합니다. 다시 입력해주세요.");
        }

        @Test
        @DisplayName("상품 가격이 10원으로 나누어떨어지지 않는 경우, 예외가 발생한다.")
        void 상품_가격이_10원으로_나누어떨어지지_않는_경우_예외가_발생한다() {
            assertThatThrownBy(() -> new Product("사이다", 1005, 10))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 상품 가격은 10으로 나누어떨어져야 합니다. 다시 입력해주세요.");
        }

        @Test
        @DisplayName("상품 가격이 100원 미만인 경우, 예외가 발생한다.")
        void 상품_가격이_100원_미만인_경우_예외가_발생한다() {
            assertThatThrownBy(() -> new Product("사이다", 10, 10))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 상품 가격은 100원부터 입력 가능합니다. 다시 입력해주세요.");
        }

        @Test
        @DisplayName("상품 수량이 0 이하인 경우, 예외가 발생한다.")
        void 상품_수량이_0_이하인_경우_예외가_발생한다() {
            assertThatThrownBy(() -> new Product("사이다", 1000, 0))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 상품 수량은 1개 이상이여야 합니다. 다시 입력해주세요.");
        }
    }
}
