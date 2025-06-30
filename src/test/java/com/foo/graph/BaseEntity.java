package com.foo.graph;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import dev.morphia.annotations.Id;
import dev.morphia.annotations.Index;
import dev.morphia.annotations.IndexOptions;
import dev.morphia.annotations.Indexes;
import org.bson.types.ObjectId;

import java.io.Serializable;
import java.util.UUID;

@Indexes({@Index(fields = @dev.morphia.annotations.Field(value = "id"), options = @IndexOptions(background = true, unique = true))})
public class BaseEntity implements Serializable {
    @Id
    @JsonIgnore
    private ObjectId objectId;
    private String id = UUID.randomUUID().toString();

    @JsonProperty("_id")
    public String getId() {
        return id;
    }

    @JsonProperty("_id")
    public void setId(final String id) {
        this.id = id;
    }

    public ObjectId getObjectId() {
        return objectId;
    }

    public void setObjectId(final ObjectId objectId) {
        this.objectId = objectId;
    }
}
