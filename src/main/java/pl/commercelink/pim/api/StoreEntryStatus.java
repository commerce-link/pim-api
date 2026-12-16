package pl.commercelink.pim.api;

public enum StoreEntryStatus {
    CREATED,
    ALREADY_OWNED,
    OWN_BY_MPN,
    GLOBAL_EXISTS,
    GLOBAL_BY_MPN,
    LIMIT_REACHED,
    INVALID,
    IMAGE_REJECTED,
    BUSY
}
