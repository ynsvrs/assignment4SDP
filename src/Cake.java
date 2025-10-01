abstract class Cake {
    protected Flavor flavor;

    public Cake(Flavor flavor) {
        this.flavor = flavor;
    }
    public abstract void bake();
}
