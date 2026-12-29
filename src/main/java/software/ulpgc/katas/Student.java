package software.ulpgc.katas;

import java.time.LocalDate;

public record Student(String name, LocalDate birthday) {
    private static final double DAYS_PER_YEAR = 365.25;
    private static final int ADULT_AGE = 18;

    public int age() {
        return toYears(LocalDate.now().toEpochDay() - birthday.toEpochDay());
    }

    public boolean isAdult() {
        return age() >= ADULT_AGE;
    }

    private int toYears(long days) {
        return (int) (days / DAYS_PER_YEAR);
    }
}
