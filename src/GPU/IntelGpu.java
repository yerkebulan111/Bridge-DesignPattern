package GPU;

public class IntelGpu extends Gpu {
    private String model;

    public IntelGpu() {}

    public IntelGpu(String model) {
        this.model = model;
    }

    public void assemble() {
        System.out.println("Intel GPU has been assembled");
    }

}
