package GPU;

public class AmdGpu extends Gpu {
    private String model;

    public AmdGpu() {}

    public AmdGpu(String model){
        this.model = model;
    }

    @Override
    public void assemble() {
        System.out.println("AMD GPU has been assembled");
    }
}
