package pl.commercelink.pim.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record StoreEntryContent(
        String pimId,
        String brand,
        String name,
        List<String> eans,
        List<String> mpns,
        List<String> imageUrls,
        List<Feature> features
) {

    public StoreEntryContent {
        eans = eans == null ? List.of() : eans;
        mpns = mpns == null ? List.of() : mpns;
        imageUrls = imageUrls == null ? List.of() : imageUrls;
        features = features == null ? List.of() : features;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Feature(String group, String name, String value) {
    }
}
