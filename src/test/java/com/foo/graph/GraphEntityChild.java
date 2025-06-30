package com.foo.graph;

import dev.morphia.annotations.Reference;

import java.io.Serializable;
import java.util.Objects;

public class GraphEntityChild implements Serializable {
    public String name;
    @Reference
    public GraphEntityParent parent;

    public GraphEntityParent getParent() {
        return parent;
    }

    public GraphEntityChild setParent(final GraphEntityParent parent) {
        this.parent = parent;
        return this;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GraphEntityChild)) {
            return false;
        }
        final GraphEntityChild that = (GraphEntityChild) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public String getName() {
        return name;
    }

    public GraphEntityChild setName(final String name) {
        this.name = name;
        return this;
    }
}
