package pl.commercelink.pim.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class StoreEntryRequestJsonTest {

    private final ObjectMapper json = new ObjectMapper();

    @Test
    void requestRoundTripsThroughJson() throws Exception {
        ContentOriginDto descriptionOrigin = new ContentOriginDto("allegro", "https://allegro.pl/oferta/1");
        StoreEntryRequest request = new StoreEntryRequest(
                "Brand", "Name", List.of("5901234567890"), List.of("MPN-1"), "Monitors",
                "short", "**long**", List.of("bullet"),
                List.of(new StoreEntryRequest.Feature("Display", "Diagonal", "27", "in", descriptionOrigin)),
                descriptionOrigin, List.of(new ContentOriginDto("allegro", null)),
                1000, 1500, "black", "label", "https://example.com", true);

        StoreEntryRequest read = json.readValue(json.writeValueAsString(request), StoreEntryRequest.class);

        assertThat(read).isEqualTo(request);
    }

    @Test
    void missingListsBecomeEmpty() throws Exception {
        StoreEntryRequest read = json.readValue("{\"brand\":\"X\"}", StoreEntryRequest.class);

        assertThat(read.eans()).isEmpty();
        assertThat(read.mpns()).isEmpty();
        assertThat(read.features()).isEmpty();
        assertThat(read.imageOrigins()).isEmpty();
        assertThat(read.bulletPoints()).isEmpty();
    }

    @Test
    void resultOmitsNullFields() throws Exception {
        String serialized = json.writeValueAsString(StoreEntryResult.busy());

        assertThat(serialized).doesNotContain("pimId", "limit", "imageIndex");
        assertThat(serialized).contains("BUSY");
    }

    @Test
    void resultFactoriesFillTheMatchingFields() {
        assertThat(StoreEntryResult.created("p", true).status()).isEqualTo(StoreEntryStatus.CREATED);
        assertThat(StoreEntryResult.existing(StoreEntryStatus.ALREADY_OWNED, "p").pimId()).isEqualTo("p");
        assertThat(StoreEntryResult.limitReached(5).limit()).isEqualTo(5);
        assertThat(StoreEntryResult.imageRejected(2, "too_big").imageIndex()).isEqualTo(2);
        assertThat(StoreEntryResult.invalid(null).errors()).isEmpty();
    }

    @Test
    void imageRejectedPointsAtTheImagesPart() {
        StoreEntryResult result = StoreEntryResult.imageRejected(2, "too_big");

        assertThat(result.errors()).containsExactly(new StoreEntryFieldError("images[2]", "too_big"));
    }

    @Test
    void tooManyImagesHasNoIndex() {
        StoreEntryResult result = StoreEntryResult.tooManyImages("too_many");

        assertThat(result.status()).isEqualTo(StoreEntryStatus.IMAGE_REJECTED);
        assertThat(result.imageIndex()).isNull();
        assertThat(result.errors()).containsExactly(new StoreEntryFieldError("images", "too_many"));
    }
}
