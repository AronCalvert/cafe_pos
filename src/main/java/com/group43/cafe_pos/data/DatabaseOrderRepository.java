package com.group43.cafe_pos.data;

import com.group43.cafe_pos.catalog.Product;
import com.group43.cafe_pos.common.Money;
import com.group43.cafe_pos.decorator.Priced;
import com.group43.cafe_pos.domain.LineItem;
import com.group43.cafe_pos.domain.Order;
import com.group43.cafe_pos.domain.OrderID;
import com.group43.cafe_pos.domain.OrderRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class DatabaseOrderRepository implements OrderRepository {

    private final SpringDataOrderJpaRepository repository;

    public DatabaseOrderRepository(SpringDataOrderJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Order order) {
        // If an OrderEntity already exists, reuse it; otherwise create a new one
        OrderEntity entity = repository.findById(order.id().value())
                .orElse(new OrderEntity(order.id().value()));

        // Replace the line items with the ones from the domain Order
        entity.replaceLineItems(
                order.items().stream()
                        .map(this::toEntity)
                        .toList()
        );

        repository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> findById(OrderID id) {
        return repository.findById(id.value())
                .map(this::toDomain);
    }

    // ---------- mapping helpers ----------

    // Domain LineItem -> JPA LineItemEntity
    private LineItemEntity toEntity(LineItem item) {
        Money unitPrice = unitPrice(item);
        Product product = item.product();

        return new LineItemEntity(
                product.id(),
                product.name(),
                unitPrice.asBigDecimal(),
                item.quantity()
        );
    }

    private Money unitPrice(LineItem item) {
        Product product = item.product();
        if (product instanceof Priced priced) {
            return priced.price();
        }
        return product.basePrice();
    }

    // JPA OrderEntity -> domain Order
    private Order toDomain(OrderEntity entity) {
        Order order = new Order(OrderID.from(entity.getId()));

        for (LineItemEntity li : entity.getLineItems()) {
            if (li.getProductName() == null || li.getUnitPrice() == null) {
                continue;
            }

            Product product = new PersistedProduct(
                    li.getProductId(),
                    li.getProductName(),
                    Money.of(li.getUnitPrice())
            );

            order.addItem(new LineItem(product, li.getQuantity()));
        }

        return order;
    }

    // Simple Product representing what was stored with the order
    private static final class PersistedProduct implements Product, Priced {
        private final String id;
        private final String name;
        private final Money price;

        private PersistedProduct(String id, String name, Money price) {
            this.id = (id == null || id.isBlank()) ? name : id;
            this.name = name;
            this.price = price;
        }

        @Override public String id()   { return id; }
        @Override public String name() { return name; }
        @Override public Money basePrice() { return price; }
        @Override public Money price()     { return price; }
    }
}
