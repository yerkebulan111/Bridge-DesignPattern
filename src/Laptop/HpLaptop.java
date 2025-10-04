package Laptop;

import CPU.Cpu;
import GPU.Gpu;

public class HpLaptop extends Laptop {

    public HpLaptop(Cpu cpu) {
        super(cpu);
    }

    public HpLaptop(Cpu cpu, Gpu gpu) {
        super(cpu, gpu);
    }

    @Override
    public void assemble() {
        System.out.println("HP Laptop has been assembled.");
    }

}
