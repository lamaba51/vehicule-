package sn.lama.l2gl.app.model;

@FunctionalInterface
public interface Comparaison<T> {
    int comparer(T a, T b);
}
