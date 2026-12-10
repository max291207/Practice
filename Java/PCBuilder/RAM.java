class RAM{
    private int size;
    private String generation = "Uninitialised";

    RAM(int size, String generation){
        this.size = size;
        if("DDR4".equals(generation) || "DDR5".equals(generation)){
            this.generation = generation;
        }
    }
    
    void getSize(){
        System.out.println(this.size+"GB");
    }
    
    void setSize(int size){
        if(size>=4){
            this.size = size;
        }
        else{
            System.out.println("Size cannot be smaller than 4GB.");
        }
    }
}