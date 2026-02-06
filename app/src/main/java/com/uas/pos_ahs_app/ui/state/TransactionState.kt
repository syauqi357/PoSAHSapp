package com.uas.pos_ahs_app.ui.state

data class TransactionState(
    val cartItems: List<CartItem> = emptyList(),
    val paidAmount: Long = 0L
) {
    val total: Long
        get() = cartItems.sumOf { it.subtotal }

    val change: Long
        get() = if (paidAmount >= total) paidAmount - total else 0L

    val isPaymentComplete: Boolean
        get() = paidAmount >= total && cartItems.isNotEmpty()

    val itemCount: Int
        get() = cartItems.sumOf { it.quantity }
}
