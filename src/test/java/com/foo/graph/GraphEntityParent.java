package com.foo.graph;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Reference;

import java.util.Objects;

@Entity
public class GraphEntityParent extends BaseEntity {
    @Reference
    public GraphEntityChild child;
    private String name;

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GraphEntityParent)) {
            return false;
        }
        final GraphEntityParent that = (GraphEntityParent) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public String getName() {
        return name;
    }

    public GraphEntityParent setName(final String name) {
        this.name = name;
        return this;
    }

    public GraphEntityChild getChild() {
        return child;
    }

    public GraphEntityParent setChild(final GraphEntityChild child) {
        this.child = child;
        return this;
    }
}


