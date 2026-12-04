package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {
    default String getSearchTerm() {
        return getName() + " - " + getContentType();
    }

    String getContentType();

    String getName();

    UUID getId();
}
