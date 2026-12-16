package pl.commercelink.pim.api;

import java.util.List;

public record StoreEntryRequest(
        String brand,
        String name,
        List<String> eans,
        List<String> mpns,
        String sourceCategory,
        String description,
        String longDescription,
        List<String> bulletPoints,
        List<Feature> features,
        ContentOriginDto descriptionOrigin,
        List<ContentOriginDto> imageOrigins,
        Integer netWeightInGrams,
        Integer grossWeightInGrams,
        String color,
        String label,
        String productPage,
        boolean confirmDifferentProduct
) {

    // Absent JSON arrays deserialize to null; callers iterate the lists without null checks
    public StoreEntryRequest {
        eans = eans == null ? List.of() : eans;
        mpns = mpns == null ? List.of() : mpns;
        bulletPoints = bulletPoints == null ? List.of() : bulletPoints;
        features = features == null ? List.of() : features;
        imageOrigins = imageOrigins == null ? List.of() : imageOrigins;
    }

    public record Feature(String group, String name, String value, String unit, ContentOriginDto origin) {
    }
}
