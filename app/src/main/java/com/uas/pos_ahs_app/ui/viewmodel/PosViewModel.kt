package com.uas.pos_ahs_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uas.pos_ahs_app.data.entity.Product
import com.uas.pos_ahs_app.data.entity.Transaction
import com.uas.pos_ahs_app.data.entity.TransactionItem
import com.uas.pos_ahs_app.data.repository.PosRepository
import com.uas.pos_ahs_app.ui.state.CartItem
import com.uas.pos_ahs_app.ui.state.TransactionState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PosViewModel @Inject constructor(
    private val repository: PosRepository
) : ViewModel() {

    val products: StateFlow<List<Product>> = repository.getAllActiveProducts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _transactionState = MutableStateFlow(TransactionState())
    val transactionState: StateFlow<TransactionState> = _transactionState.asStateFlow()

    private val _checkoutSuccess = MutableStateFlow<Long?>(null)
    val checkoutSuccess: StateFlow<Long?> = _checkoutSuccess.asStateFlow()

    fun addToCart(product: Product) {
        _transactionState.update { state ->
            val existingItem = state.cartItems.find { it.product.id == product.id }
            if (existingItem != null) {
                val updatedItems = state.cartItems.map {
                    if (it.product.id == product.id) {
                        it.copy(quantity = it.quantity + 1)
                    } else it
                }
                state.copy(cartItems = updatedItems)
            } else {
                state.copy(cartItems = state.cartItems + CartItem(product, 1))
            }
        }
    }

    fun removeFromCart(product: Product) {
        _transactionState.update { state ->
            val existingItem = state.cartItems.find { it.product.id == product.id }
            if (existingItem != null) {
                if (existingItem.quantity > 1) {
                    val updatedItems = state.cartItems.map {
                        if (it.product.id == product.id) {
                            it.copy(quantity = it.quantity - 1)
                        } else it
                    }
                    state.copy(cartItems = updatedItems)
                } else {
                    state.copy(cartItems = state.cartItems.filter { it.product.id != product.id })
                }
            } else state
        }
    }

    fun removeItemCompletely(product: Product) {
        _transactionState.update { state ->
            state.copy(cartItems = state.cartItems.filter { it.product.id != product.id })
        }
    }

    fun updateQuantity(product: Product, quantity: Int) {
        if (quantity <= 0) {
            removeItemCompletely(product)
            return
        }
        _transactionState.update { state ->
            val updatedItems = state.cartItems.map {
                if (it.product.id == product.id) {
                    it.copy(quantity = quantity)
                } else it
            }
            state.copy(cartItems = updatedItems)
        }
    }

    fun setPaidAmount(amount: Long) {
        _transactionState.update { state ->
            state.copy(paidAmount = amount)
        }
    }

    fun setCustomerName(name: String) {
        _transactionState.update { state ->
            state.copy(customerName = name)
        }
    }

    fun checkout() {
        val state = _transactionState.value
        if (!state.isPaymentComplete) return

        viewModelScope.launch {
            val items = state.cartItems.map { cartItem ->
                TransactionItem(
                    transactionId = 0, // Will be set by repository
                    productId = cartItem.product.id,
                    quantity = cartItem.quantity,
                    priceAtThatTime = cartItem.product.price,
                    subtotal = cartItem.subtotal
                )
            }

            val transactionId = repository.saveTransaction(
                totalAmount = state.total,
                paidAmount = state.paidAmount,
                changeAmount = state.change,
                customerName = state.customerName,
                items = items
            )

            _checkoutSuccess.value = transactionId
            clearCart()
        }
    }

    fun clearCart() {
        _transactionState.value = TransactionState()
    }

    fun clearCheckoutSuccess() {
        _checkoutSuccess.value = null
    }

    fun addProduct(name: String, price: Long) {
        viewModelScope.launch {
            repository.insertProduct(Product(name = name, price = price))
        }
    }

    fun editProduct(product: Product) {
        viewModelScope.launch {
            repository.updateProduct(product)
        }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            repository.setProductActive(product.id, false)
        }
    }

    // Transaction History
    val allProducts: StateFlow<List<Product>> = repository.getAllProducts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val transactions: StateFlow<List<Transaction>> = repository.getAllTransactions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getTransactionItems(transactionId: Long): Flow<List<TransactionItem>> {
        return repository.getTransactionItems(transactionId)
    }

    fun deleteTransaction(transactionId: Long) {
        viewModelScope.launch {
            repository.deleteTransaction(transactionId)
        }
    }
}
