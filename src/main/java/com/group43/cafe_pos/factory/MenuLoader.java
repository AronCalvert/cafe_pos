package com.group43.cafe_pos.factory;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


public final class MenuLoader {
    private final ObjectMapper mapper;
    private final String resourcePath;
    private Map<String, MenuItemConfig> cache;

    public MenuLoader() {
        this(new ObjectMapper(), "/menu.json");
    }

    MenuLoader(ObjectMapper mapper, String resourcePath) {
        this.mapper = Objects.requireNonNull(mapper, "mapper required");
        this.resourcePath = Objects.requireNonNull(resourcePath, "resourcePath required");
    }



    public synchronized Map<String, MenuItemConfig> load() {
        if (cache == null) {
            cache = readAndIndex();
        }
        return cache;
    }

    private Map<String, MenuItemConfig> readAndIndex() {
        try (InputStream in = MenuLoader.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalStateException("Menu resource not found: " + resourcePath);
            }
            List<MenuItemConfig> items = mapper.readValue(in, new TypeReference<>() {});
            return items.stream()
                    .collect(Collectors.toUnmodifiableMap(MenuItemConfig::code, item -> item));
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load menu configuration", e);
        }
    }
}
