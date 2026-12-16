package pl.commercelink.pim.api;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record StoreEntryResult(
        StoreEntryStatus status,
        String pimId,
        boolean categoryAssigned,
        Integer limit,
        Integer imageIndex,
        List<StoreEntryFieldError> errors
) {

    public StoreEntryResult {
        errors = errors == null ? List.of() : errors;
    }

    public static StoreEntryResult created(String pimId, boolean categoryAssigned) {
        return new StoreEntryResult(StoreEntryStatus.CREATED, pimId, categoryAssigned, null, null, null);
    }

    public static StoreEntryResult existing(StoreEntryStatus status, String pimId) {
        return new StoreEntryResult(status, pimId, false, null, null, null);
    }

    public static StoreEntryResult limitReached(int limit) {
        return new StoreEntryResult(StoreEntryStatus.LIMIT_REACHED, null, false, limit, null, null);
    }

    public static StoreEntryResult invalid(List<StoreEntryFieldError> errors) {
        return new StoreEntryResult(StoreEntryStatus.INVALID, null, false, null, null, errors);
    }

    public static StoreEntryResult imageRejected(int index, String code) {
        return new StoreEntryResult(StoreEntryStatus.IMAGE_REJECTED, null, false, null, index,
                List.of(new StoreEntryFieldError("images[" + index + "]", code)));
    }

    public static StoreEntryResult tooManyImages(String code) {
        return new StoreEntryResult(StoreEntryStatus.IMAGE_REJECTED, null, false, null, null,
                List.of(new StoreEntryFieldError("images", code)));
    }

    public static StoreEntryResult busy() {
        return new StoreEntryResult(StoreEntryStatus.BUSY, null, false, null, null, null);
    }
}
