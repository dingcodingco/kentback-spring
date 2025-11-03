package ding.co.kentbackspring.coupon

import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat

class FixedAmountDiscountCouponTest {

    @Test
    fun `정액 할인 쿠폰이 상품 가격에서 할인 금액을 차감한다`() {
        // Given
        val productPrice = 10000
        val discountAmount = 1000
        val coupon = FixedAmountDiscountCoupon(discountAmount)

        // When
        val discountedPrice = coupon.apply(productPrice)

        // Then
        assertThat(discountedPrice).isEqualTo(9000)
    }

    @Test
    fun `정액 할인 금액이 상품 가격보다 크면 0원이 된다`() {
        // Given
        val productPrice = 5000
        val discountAmount = 10000
        val coupon = FixedAmountDiscountCoupon(discountAmount)

        // When
        val discountedPrice = coupon.apply(productPrice)

        // Then
        assertThat(discountedPrice).isEqualTo(0)
    }
}
