package ding.co.kentbackspring.coupon

class FixedAmountDiscountCoupon(private val discountAmount: Int) {

    fun apply(productPrice: Int): Int {
        return (productPrice - discountAmount).coerceAtLeast(0)
    }
}
