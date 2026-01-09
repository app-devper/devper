package com.devper.app.feature.main.product.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import business.domain.main.Category
import com.devper.app.core.design.state.NetworkState
import com.devper.app.core.design.state.ProgressBarState
import com.devper.app.core.design.state.Queue
import com.devper.app.core.design.state.UIComponent
import com.devper.app.core.domain.constants.CUSTOM_TAG
import com.devper.app.core.domain.usecases.GetProductsUseCase
import kotlinx.coroutines.launch

class ProductViewModel(
    private val getProductsUseCase: GetProductsUseCase,
) : ViewModel() {
    val state: MutableState<ProductState> = mutableStateOf(ProductState())

    fun onTriggerEvent(event: ProductEvent) {
        when (event) {
            is ProductEvent.LoadProducts -> loadProducts()
            is ProductEvent.LikeProduct -> likeProduct(id = event.id)
            is ProductEvent.GetNextPage -> getNextPage()
            is ProductEvent.OnUpdateSelectedCategory -> onUpdateSelectedCategory(category = event.category)
            is ProductEvent.OnRemoveHeadFromQueue -> removeHeadMessage()
            is ProductEvent.Error -> appendToMessageQueue(event.uiComponent)
            is ProductEvent.OnRetryNetwork -> onRetryNetwork()
            is ProductEvent.OnUpdateNetworkState -> onUpdateNetworkState(event.networkState)
        }
    }

    init {
        onTriggerEvent(ProductEvent.LoadProducts)
    }

    private fun likeProduct(id: Int) { /* placeholder */ }

    private fun loadProducts() {
        viewModelScope.launch {
            state.value = state.value.copy(progressBarState = ProgressBarState.ButtonLoading)
            val result = getProductsUseCase(Unit)
            result.fold(
                onSuccess = { products ->
                    state.value = state.value.copy(
                        products = products,
                        progressBarState = ProgressBarState.Idle,
                    )
                },
                onFailure = { error ->
                    appendToMessageQueue(UIComponent.Dialog(title = "Error", description = error.message ?: "Unknown error"))
                    state.value = state.value.copy(progressBarState = ProgressBarState.Idle)
                },
            )
        }
    }

    private fun getNextPage() {
        state.value = state.value.copy(page = state.value.page + 1)
    }

    private fun onUpdateSelectedCategory(category: Category) {
        state.value = state.value.copy(selectedCategory = category)
        // Could refilter state.products later based on category
    }

    private fun appendToMessageQueue(uiComponent: UIComponent) {
        if (uiComponent is UIComponent.None) {
            println("${CUSTOM_TAG}: onTriggerEvent:  ${uiComponent.message}")
            return
        }
        val queue = state.value.errorQueue
        queue.add(uiComponent)
        state.value = state.value.copy(errorQueue = Queue(mutableListOf())) // force recompose
        state.value = state.value.copy(errorQueue = queue)
    }

    private fun removeHeadMessage() {
        try {
            val queue = state.value.errorQueue
            queue.remove()
            state.value = state.value.copy(errorQueue = Queue(mutableListOf()))
            state.value = state.value.copy(errorQueue = queue)
        } catch (e: Exception) {
            println("${CUSTOM_TAG}: removeHeadMessage: Nothing to remove from DialogQueue")
        }
    }

    private fun onRetryNetwork() {
        loadProducts()
    }

    private fun onUpdateNetworkState(networkState: NetworkState) {
        state.value = state.value.copy(networkState = networkState)
    }
}
