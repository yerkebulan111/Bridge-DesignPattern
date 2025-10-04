package Laptop;

import CPU.Cpu;
import GPU.Gpu;

public class AsusLaptop extends Laptop {

    public AsusLaptop(Cpu cpu) {
        super(cpu);
    }

    public AsusLaptop(Cpu cpu, Gpu gpu) {
        super(cpu, gpu);
    }

    @Override
    public void assemble() {
        System.out.println("Asus Laptop has been assembled");
    }

}