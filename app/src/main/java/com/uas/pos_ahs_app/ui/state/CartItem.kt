package com.uas.pos_ahs_app.ui.state

import com.uas.pos_ahs_app.data.entity.Product

data class CartItem(
    val product: Product,
    val quantity: Int
) {
    val subtotal: Long
        get() = product.price * quantity
}
