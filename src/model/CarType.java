package model;

public enum CarType {
    SEDAN("Седан"),
    SUV("Внедорожник"),
    ELECTRIC("Электромобиль"),
    HATCHBACK("Хэтчбек");

    private final String description;

    CarType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }
}