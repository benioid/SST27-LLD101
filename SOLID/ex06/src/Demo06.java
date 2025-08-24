public class Demo06 {
    public static void main(String[] args) {
        Aviary aviary = new Aviary();
        
        FlyingBird flyingBird = new FlyingBird();
        aviary.releaseFlyingBird(flyingBird);
        
        Penguin penguin = new Penguin();
        aviary.releaseBird(penguin);
        penguin.swim();
    }
}
