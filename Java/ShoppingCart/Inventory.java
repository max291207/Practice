class Inventory{
    Item[] items;

    Inventory(Item[] items){
        this.items = items;
    }
    @Override
    public String toString() {
        for(Item item : items){
            System.out.println(item.name + " - $" + item.price);
        }
        return "";
    }

}