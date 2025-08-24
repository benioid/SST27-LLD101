public class Player {
    private Decoder decoder;
    private UIRenderer uiRenderer;
    private FrameCache frameCache;

    public Player(Decoder decoder, UIRenderer uiRenderer, FrameCache frameCache) {
        this.decoder = decoder;
        this.uiRenderer = uiRenderer;
        this.frameCache = frameCache;
    }

    void play(byte[] fileBytes) {
        Frame frame = decoder.decode(fileBytes);
        frameCache.cache(frame);
        uiRenderer.render(fileBytes.length);
        System.out.println("Cached last frame? " + frameCache.hasCache());
    }
}