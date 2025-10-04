package Laptop;

import CPU.Cpu;
import GPU.Gpu;

public abstract class Laptop {
    private Cpu cpu;
    private Gpu gpu;

    public Laptop(Cpu cpu) {
        this.cpu = cpu;
    }

    public Laptop(Cpu cpu, Gpu gpu) {
        this(cpu);
        this.gpu = gpu;
    }

    public abstract void assemble();

}
