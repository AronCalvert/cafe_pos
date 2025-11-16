package com.group43.cafe_pos.data;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    private Long id;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<LineItemEntity> lineItems = new ArrayList<>();

    protected OrderEntity() {
        // for JPA
    }

    public OrderEntity(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<LineItemEntity> getLineItems() {
        return lineItems;
    }

    public void replaceLineItems(List<LineItemEntity> items) {
        clearLineItems();
        if (items != null) {
            items.forEach(this::addLineItem);
        }
    }

    public void addLineItem(LineItemEntity item) {
        item.setOrder(this);
        this.lineItems.add(item);
    }

    private void clearLineItems() {
        this.lineItems.forEach(li -> li.setOrder(null));
        this.lineItems.clear();
    }
}
