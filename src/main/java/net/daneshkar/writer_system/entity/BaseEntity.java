package net.daneshkar.writer_system.entity;

import java.util.UUID;

public class BaseEntity {
    private final Long id;

    public BaseEntity() {
        this.id = UUID.randomUUID().getMostSignificantBits() & Integer.MAX_VALUE;
    }

    public Long getId() {
        return id;
    }
}
