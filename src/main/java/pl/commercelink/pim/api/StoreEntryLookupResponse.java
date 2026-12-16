package pl.commercelink.pim.api;

import java.util.List;

public record StoreEntryLookupResponse(List<StoreEntryContent> entries) {

    public StoreEntryLookupResponse {
        entries = entries == null ? List.of() : entries;
    }
}
