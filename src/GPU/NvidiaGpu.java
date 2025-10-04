package GPU;

public class NvidiaGpu extends Gpu {
    private String model;

    public NvidiaGpu() {}

    public NvidiaGpu(String model) {
        this.model = model;
    }

    @Override
    public void assemble() {
        System.out.println("NVIDIA GPU has been assembled");
    }
}
