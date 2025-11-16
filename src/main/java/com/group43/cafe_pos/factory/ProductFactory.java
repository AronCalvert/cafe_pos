package com.group43.cafe_pos.factory;

import com.group43.cafe_pos.catalog.Product;
import com.group43.cafe_pos.catalog.SimpleProduct;
import com.group43.cafe_pos.common.Money;
import com.group43.cafe_pos.decorator.ExtraShot;
import com.group43.cafe_pos.decorator.OatMilk;
import com.group43.cafe_pos.decorator.SizeLarge;
import com.group43.cafe_pos.decorator.Syrup;

import java.util.Map;
import java.util.Objects;

public final class ProductFactory {
    private final Map<String, MenuItemConfig> menuItems;

    public ProductFactory() {
        this(new MenuLoader());
    }

    ProductFactory(MenuLoader loader) {
        this.menuItems = Objects.requireNonNull(loader, "loader required").load();
    }

    public Product create(String recipe) {
        if (recipe == null || recipe.isBlank()) throw new IllegalArgumentException("recipe required");
        String[] parts = recipe.split("\\+");
        Product p = createBase(parts[0]);
        for (int i = 1; i < parts.length; i++) {
            p = applyAddon(p, parts[i]);
        }
        return p;
    }

    private Product createBase(String code) {
        MenuItemConfig config = menuItems.get(code);
        if (config == null) {
            throw new IllegalArgumentException("Unknown base: " + code);
        }
        return new SimpleProduct(config.id(), config.name(), Money.of(config.price()));
    }

    private Product applyAddon(Product current, String addonCode) {
        return switch (addonCode) {
            case "SHOT" -> new ExtraShot(current);
            case "OAT" -> new OatMilk(current);
            case "SYP" -> new Syrup(current);
            case "L" -> new SizeLarge(current);
            default -> throw new IllegalArgumentException("Unknown addon: " + addonCode);
        };
    }
}
