package app;

public class Main {

    public static void main(String[] args) {
        Corrector Corrector = new Corrector();

        getOutput(Corrector.handleData(
                new DataProvider().getData()
        ));
    }

    private static void getOutput(String output) {
        System.out.println(output);
    }
}
