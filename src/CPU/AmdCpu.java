package CPU;

public class AmdCpu extends Cpu{
    private String model;

    public AmdCpu(){}

    public AmdCpu(String model){
        this.model = model;
    }

    @Override
    public void assemble() {
        System.out.println("AMD CPU has been assembled");
    }
}
