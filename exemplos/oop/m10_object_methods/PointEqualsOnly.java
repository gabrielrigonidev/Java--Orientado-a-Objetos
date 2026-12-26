package oop.m10_object_methods;

/** ERRADO: sobrescreve equals, mas esquece hashCode. Quebra HashSet e HashMap. */
public class PointEqualsOnly {

    final int x;
    final int y;

    public PointEqualsOnly(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PointEqualsOnly other)) return false;
        return x == other.x && y == other.y;
    }
}
