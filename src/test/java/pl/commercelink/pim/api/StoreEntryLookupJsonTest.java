package pl.commercelink.pim.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class StoreEntryLookupJsonTest {

    private final ObjectMapper json = new ObjectMapper();

    @Test
    void requestRoundTripsThroughJson() throws Exception {
        StoreEntryLookupRequest request = new StoreEntryLookupRequest(List.of("5901234567890", "4006381333931"));

        StoreEntryLookupRequest read = json.readValue(json.writeValueAsString(request), StoreEntryLookupRequest.class);

        assertThat(read).isEqualTo(request);
    }

    @Test
    void responseReadsEntriesWithFeatures() throws Exception {
        String body = """
                {"entries":[{"pimId":"p1","brand":"Brand","name":"Name","eans":["5901234567890"],
                "mpns":["MPN-1"],"imageUrls":["https://img/1.jpg"],
                "features":[{"group":"Display","name":"Diagonal","value":"27"}]}]}""";

        StoreEntryLookupResponse read = json.readValue(body, StoreEntryLookupResponse.class);

        assertThat(read.entries()).containsExactly(new StoreEntryContent(
                "p1", "Brand", "Name", List.of("5901234567890"), List.of("MPN-1"), List.of("https://img/1.jpg"),
                List.of(new StoreEntryContent.Feature("Display", "Diagonal", "27"))));
    }

    @Test
    void missingListsBecomeEmpty() throws Exception {
        StoreEntryContent content = json.readValue("{\"pimId\":\"p1\"}", StoreEntryContent.class);

        assertThat(content.eans()).isEmpty();
        assertThat(content.mpns()).isEmpty();
        assertThat(content.imageUrls()).isEmpty();
        assertThat(content.features()).isEmpty();
        assertThat(json.readValue("{}", StoreEntryLookupRequest.class).eans()).isEmpty();
        assertThat(json.readValue("{}", StoreEntryLookupResponse.class).entries()).isEmpty();
    }

    @Test
    void unknownFieldsAreIgnored() throws Exception {
        String body = "{\"addedLater\":1,\"entries\":[{\"pimId\":\"p1\",\"addedLater\":1,"
                + "\"features\":[{\"name\":\"n\",\"addedLater\":1}]}]}";

        StoreEntryLookupResponse read = json.readValue(body, StoreEntryLookupResponse.class);

        assertThat(read.entries().get(0).pimId()).isEqualTo("p1");
        assertThat(read.entries().get(0).features().get(0).name()).isEqualTo("n");
    }
}
