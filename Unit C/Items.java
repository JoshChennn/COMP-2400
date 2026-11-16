public class Items {
  public static void main(String[] args) {
    Item one = new IntItem(123, new IntItem(4, new IntItem(56, new IntItem(78))));
    Item two = new IntItem(0);
    Item three = new IntItem(1, new IntItem(999));

    one.print();
    System.out.println();
    two.print();
    System.out.println();
    three.print();
    System.out.println();
    
    two.add(one);
    two.print();
    System.out.println();

    three.add(two);
    three.print();
    System.out.println();
  }
}

abstract class Item {
  private Item next;
  public Item() {
    this.next = null;
  }
  public Item(Item next) {
    this.next = next;
  }
  public void add(Item next) {
    // should probably also assign this.next to something first
    this.next = next;
  }
  public void print() {
    if (next != null) {
      next.print();
    }
  }
}
