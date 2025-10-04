import CPU.*;
import GPU.*;
import Laptop.*;

public class Main {
    public static void main(String[] args) {
        AsusLaptop asusLaptop1 = new AsusLaptop(new IntelCpu());
        asusLaptop1.assemble();

        AsusLaptop asusLaptop2 = new AsusLaptop(new IntelCpu(), new IntelGpu());
        asusLaptop2.assemble();

        HpLaptop hpLaptop1 = new HpLaptop(new AmdCpu());
        hpLaptop1.assemble();

        HpLaptop hpLaptop2 = new HpLaptop(new AmdCpu(), new NvidiaGpu());
        hpLaptop2.assemble();

    }
}
