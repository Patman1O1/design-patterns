package design_patterns.structural.fly_weight;

import java.util.HashMap;
import java.util.Map;

/** FlyweightFactory: creates and shares flyweight Character objects. */
public class GlyphFactory {
    private final Map<java.lang.Character, Character> pool = new HashMap<>();

    public Character createCharacter(char c) { return pool.computeIfAbsent(c, Character::new); }

    public int poolSize() { return pool.size(); }
}
