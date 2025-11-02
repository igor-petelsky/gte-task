package enums;

public enum SortType {

    CHEAP("cheap"),
    EXPENSIVE("expensive"),
    NOVELTY("novelty"),
    RANK("rank");

    private final String value;

    SortType(String promoLabel) {
        this.value = promoLabel;
    }

    public String getValue() {
        return value;
    }
}
