package sn.lama.l2gl.app.model;

@FunctionalInterface
public interface Transformation<T, R> {
    R appliquer(T t);
}
