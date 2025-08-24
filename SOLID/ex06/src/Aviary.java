public class Aviary {
    public void releaseFlyingBird(Flyable flyable) {
        flyable.fly();
        System.out.println("Released flying bird");
    }
    
    public void releaseBird(Bird bird) {
        bird.makeSound();
        System.out.println("Released bird");
    }
}