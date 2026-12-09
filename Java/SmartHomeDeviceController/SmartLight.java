class SmartLight extends SmartDevice implements Connectable{

    @Override
    void turnOn(){
        System.out.println("Smartlight has turned on.");
    }
    @Override
    public void connectToNetwork(String networkName){
        System.out.println("SmartDevice has connected to network " + networkName);
    }
}
