public class SimpleFrameCache implements FrameCache {
    private Frame lastFrame;

    @Override
    public void cache(Frame frame) {
        this.lastFrame = frame;
    }

    @Override
    public boolean hasCache() {
        return lastFrame != null;
    }
}