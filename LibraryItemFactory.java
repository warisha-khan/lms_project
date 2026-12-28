public class LibraryItemFactory {

    public static LibraryItem createLibraryItem(
            String itemType, String title, String itemId) {

        switch (itemType.toLowerCase()) {
            case "book":
                return new Book(title, itemId);

            case "dvd":
                return new DVD(title, itemId);

            case "magazine":
                return new Magazine(title, itemId);

            default:
                throw new IllegalArgumentException(
                    "Unknown item type: " + itemType
                );
        }
    }

    public static void main(String[] args) {
        LibraryItem item = createLibraryItem(
            "dvd", "The Matrix", "D-014"
        );

        System.out.println(
            item.getClass().getSimpleName()
            + " -> " + item.getLoanPeriodDays() + " days"
        );
    }
}
