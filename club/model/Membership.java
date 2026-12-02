package club.model;

public abstract class Membership {
    private static int createdCount = 0;
    private final String id;
    private final String name;
    private final int months;

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                    "Invalid duration: " + months + " (allowed 1 to 24)");
        }

        createdCount++;
        this.id = "FC" + String.format("%03d", createdCount);
        this.name = name;
        this.months = months;
    }

    public Membership(String name) {
        this(name, 1);
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months
                + " month(s) Rs. " + String.format("%.2f", totalFee());
    }

    public static int getCreated() {
        return createdCount;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getMonths() {
        return months;
    }
}
