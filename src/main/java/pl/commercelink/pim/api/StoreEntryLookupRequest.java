package pl.commercelink.pim.api;

import java.util.List;

public record StoreEntryLookupRequest(List<String> eans) {

    public StoreEntryLookupRequest {
        eans = eans == null ? List.of() : eans;
    }
}
