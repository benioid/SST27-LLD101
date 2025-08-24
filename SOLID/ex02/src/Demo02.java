public class Demo02 {
    public static void main(String[] args) {
        Decoder decoder = new BasicDecoder();
        UIRenderer uiRenderer = new ConsoleUIRenderer();
        FrameCache frameCache = new SimpleFrameCache();
        
        Player player = new Player(decoder, uiRenderer, frameCache);
        player.play(new byte[]{1,2,3,4});
    }
}
