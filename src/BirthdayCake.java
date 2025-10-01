class BirthdayCake extends Cake {
    public BirthdayCake(Flavor flavor) {
        super(flavor);
    }
    @Override
    public void bake() {
        System.out.print("Birthday Cake ");
        flavor.displayFlavor();
    }
}
