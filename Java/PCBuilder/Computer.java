class Computer{
    Processor processor;
    RAM ram;

    Computer(String cpuBrand, int cpuCores, int ramSize, String ramGen){
        this.processor = new Processor(cpuBrand, cpuCores);
        this.ram = new RAM(ramSize, ramGen);
    }

    void displaySpecs(){
        System.out.println("Processor: " + processor.brand + processor.cores + " Core");
        System.out.println("RAM: " + ram.generation + ram.getSize() + " GB");
    }
}