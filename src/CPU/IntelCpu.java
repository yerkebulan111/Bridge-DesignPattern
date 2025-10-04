package CPU;

public class IntelCpu extends Cpu {
    private String model;

    public IntelCpu() {}

    public IntelCpu(String model) {
        this.model = model;
    }

    @Override
    public void assemble() {
        System.out.println("Intel CPU has been assembled");
    }

}
