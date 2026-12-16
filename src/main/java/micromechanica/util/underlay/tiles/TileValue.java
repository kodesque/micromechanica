package micromechanica.util.underlay.tiles;

import java.util.function.Supplier;
import java.util.function.Consumer;

public class TileValue {
    private final String name;
    private final Supplier<Object> getter;
    private final Consumer<Object> setter;

    public TileValue(String name, Object snapshot) {
        this.name = name;
        this.getter = () -> snapshot;
        this.setter = value -> {};
    }

    public TileValue(String name, Supplier<Object> getter, Consumer<Object> setter) {
        this.name = name;
        this.getter = getter;
        this.setter = setter;
    }

    public String name() {
        return name;
    }

    public Object get() {
        return getter.get();
    }

    public void set(Object value) {
        setter.accept(value);
    }
}