public class Main {
    public static void main(String[] args)
            throws java.io.IOException, InterruptedException {
        HistoryService service =
                new HistoryService(new HackerRankClient());

        var history = service.getAuthorHistory("epaga");

        System.out.println("Entries: " + history.size());
        history.forEach(System.out::println);
    }
}
