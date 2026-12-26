package oop.m10_object_methods;

import java.util.Objects;

/** CERTO: equals e hashCode usando os mesmos campos, e um toString legível. */
public class PointValue {

    private final int x;
    private final int y;

    public PointValue(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                         // mesmo objeto
        if (!(o instanceof PointValue other)) return false; // null ou outro tipo
        return x == other.x && y == other.y;                // compara o conteúdo
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);  // mesmos campos do equals
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
