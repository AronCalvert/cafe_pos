package com.group43.cafe_pos.domain;

import com.group43.cafe_pos.catalog.Product;
import com.group43.cafe_pos.common.Money;
import com.group43.cafe_pos.decorator.Priced;

public final class LineItem {
    private final Product product;
    private final int quantity;

    public LineItem(Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("product required");
        if (quantity <= 0) throw new IllegalArgumentException("quantity > 0 required");
        this.product = product; this.quantity = quantity;
    }

    public Product product() { return product; }
    public int quantity() { return quantity; }

    public Money lineTotal() {
        var unit = (product instanceof Priced p) ? p.price() : product.basePrice();
        return unit.multiply(quantity);
    }
}
