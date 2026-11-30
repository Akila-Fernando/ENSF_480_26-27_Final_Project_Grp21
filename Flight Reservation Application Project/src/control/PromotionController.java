package control;

import entity.Promotion;

import java.time.LocalDate;
import java.util.ArrayList;

public class PromotionController {
    private static final int RELEASE_DAY = 1;
    private static boolean shownForSession = false;

    // Check whether to show the monthly notification
    public boolean isPromotionReleaseDay() {
        return !shownForSession && LocalDate.now().getDayOfMonth() == RELEASE_DAY;
    }

    // Get this month's offers
    public ArrayList<Promotion> getMonthlyPromotion() {
        ArrayList<Promotion> promotions = new ArrayList<>();
        LocalDate releaseDate = LocalDate.now().withDayOfMonth(RELEASE_DAY);

        switch (releaseDate.getMonth()) {
            case JANUARY -> promotions.add(new Promotion(
                    "New Year's Express", "Save on flights booked in the first week of January.", releaseDate));

            case FEBRUARY -> promotions.add(new Promotion(
                    "Valentine's Special", "Explore offers for two travelers.", releaseDate));

            case MARCH -> promotions.add(new Promotion(
                    "Spring Break Escape", "Explore spring break flight offers.", releaseDate));

            case APRIL -> promotions.add(new Promotion(
                    "Easter Express", "Explore offers for the Easter weekend.", releaseDate));

            case MAY -> promotions.add(new Promotion(
                        "Spring Fever", "Explore offers for the first week of May.", releaseDate));
            
            case JUNE -> promotions.add(new Promotion(
                    "Early Summer Getaway", "Explore early summer flight offers.", releaseDate));

            case JULY -> promotions.add(new Promotion(
                    "Summer Bash", "Explore July flight offers.", releaseDate));

            case AUGUST -> promotions.add(new Promotion(
                    "Late Summer Getaway", "Explore August flight offers.", releaseDate));

            case SEPTEMBER -> promotions.add(new Promotion(
                    "Back to School", "Explore student flight offers.", releaseDate));

            case OCTOBER -> promotions.add(new Promotion(
                    "Fall Escape", "Explore autumn flight offers.", releaseDate));

            case NOVEMBER -> promotions.add(new Promotion(
                    "Pre-Holiday Special", "Explore offers for family trips.", releaseDate));

            case DECEMBER -> promotions.add(new Promotion(
                    "Christmas Express", "Explore holiday flight offers.", releaseDate));
        }

        return promotions;
    }

    // Mark the notification as shown
    public void setShownForSession() {
        shownForSession = true;
    }
}