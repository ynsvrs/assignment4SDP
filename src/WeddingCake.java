class WeddingCake extends Cake {
    public WeddingCake(Flavor flavor) {
        super(flavor);
    }
    @Override
    public void bake() {
        System.out.print("Wedding Cake ");
        flavor.displayFlavor();
    }
}
