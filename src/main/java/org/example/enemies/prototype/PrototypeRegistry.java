package org.example.enemies.prototype;

import org.example.enemies.core.Enemy;
import java.util.HashMap;
import java.util.Map;

public class PrototypeRegistry {
    private final Map<String, Enemy> templates = new HashMap<>();
    public void register(String key, Enemy template) {
        if (key == null || key.isBlank()) throw new IllegalArgumentException("Key is required");
        if (template == null) throw new IllegalArgumentException("Template cannot be null");
        templates.put(key, template);
    }
    public Enemy create(String key) {
        Enemy template = templates.get(key);
        if (template == null) throw new IllegalArgumentException("No template found for key: " + key);
        return template.clone();
    }
}
