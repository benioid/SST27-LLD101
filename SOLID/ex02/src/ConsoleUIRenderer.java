public class ConsoleUIRenderer implements UIRenderer {
    @Override
    public void render(int dataLength) {
        System.out.println("\u25B6 Playing " + dataLength + " bytes");
    }
}