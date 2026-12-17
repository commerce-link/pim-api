package pl.commercelink.pim.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record StoreEntryLookupResponse(List<StoreEntryContent> entries) {

    public StoreEntryLookupResponse {
        entries = entries == null ? List.of() : entries;
    }
}
