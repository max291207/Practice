class SmartAC extends SmartDevice implements Connectable{

    @Override
    void turnOn(){
        System.out.println("SmartAC has turned on.");
    }
    @Override
    public void connectToNetwork(String networkName){
        System.out.println("ac connected to network: " + networkName);
    }
}