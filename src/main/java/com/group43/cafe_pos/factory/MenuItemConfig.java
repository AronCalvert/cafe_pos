package com.group43.cafe_pos.factory;

import java.math.BigDecimal;

/**
 * DTO representing a single menu entry loaded from JSON.
 */
public record MenuItemConfig(String code, String id, String name, BigDecimal price) { }
