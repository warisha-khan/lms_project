
public class DesignPatternsDemo {

    public static void main(String[] args) {

        // Singleton Pattern
        LibraryDatabase db1 =
                LibraryDatabase.getInstance();

        LibraryDatabase db2 =
                LibraryDatabase.getInstance();

        db1.records.put("B-001", "Clean Code");

        System.out.println(
            "Singleton: " + (db1 == db2)
        );

        System.out.println(
            "Database: " + db2.records
        );

        // Factory Pattern
        LibraryItem item =
                LibraryItemFactory.createLibraryItem(
                    "dvd", "The Matrix", "D-014"
                );

        System.out.println(
            "Factory: "
            + item.getClass().getSimpleName()
            + " -> " + item.getLoanPeriodDays()
            + " days"
        );

        // Observer Pattern
        Loan loan = new Loan(item, "Aisha Khan");

        loan.addObserver((libraryItem, memberName) ->
            System.out.println(
                "[EMAIL] " + memberName
                + ", please return '"
                + libraryItem
                + "' -- it is overdue."
            )
        );

        loan.notifyOverdue();
    }
}
