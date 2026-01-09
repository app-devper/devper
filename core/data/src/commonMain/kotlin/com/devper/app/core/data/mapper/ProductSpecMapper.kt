package com.devper.app.core.data.mapper

import com.devper.app.core.domain.model.product.Product
import com.devper.app.core.domain.model.product.ProductPrice
import com.devper.app.core.domain.model.product.ProductStock
import com.devper.app.core.domain.model.product.ProductUnit
import com.devper.shared.product.ProductSpecResponse

fun ProductSpecResponse.toProductFromSpec(): Product {
    val unitId = "spec-unit-${id}"
    val productUnit = ProductUnit(
        id = unitId,
        productId = id,
        unit = unit ?: "",
        costPrice = 0.0,
        size = 1,
        barcode = barcode ?: "",
        volume = 0.0,
        volumeUnit = "",
    )
    val productPrice = ProductPrice(
        id = "spec-price-${id}",
        productId = id,
        unitId = unitId,
        customerType = "General",
        price = price ?: 0.0,
    )
    val productStock = ProductStock(
        id = "spec-stock-${id}",
        unitId = unitId,
        productId = id,
        receiveCode = "",
        sequence = 0,
        lotNumber = lotNumber ?: "",
        costPrice = 0.0,
        price = price ?: 0.0,
        import = 0,
        quantity = stock ?: 0,
        expireDate = expiryDate ?: "",
        importDate = "",
    )
    return Product(
        id = id,
        name = name,
        nameEn = null,
        description = null,
        status = "",
        category = category ?: "",
        createdDate = createdAt ?: "",
        units = listOf(productUnit),
        prices = listOf(productPrice),
        stocks = listOf(productStock),
    )
}

fun List<ProductSpecResponse>.toProductsFromSpec(): List<Product> = map { it.toProductFromSpec() }

