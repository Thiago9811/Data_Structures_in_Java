package main.Linked_List;

public class LinkedList {
   private Element first;
   private Element last;
   private int length;

   public LinkedList(){
       this.length = 0; 
   }
   public Element getFirst() {
       return first;
   }
   public void setFirst(Element first) {
       this.first = first;
   }

   public Element getLast() {
       return last;
   }
   public void setLast(Element last) {
       this.last = last;
   }

   public int getLength() {
       return length;
   }
   public void setLength(int length) {
       this.length = length;
   }

   public void add(int newvalue){
         Element newElement = new Element(newvalue);     
         if (this.first == null && this.last == null){
            this.first = newElement;
            this.last = newElement;
         }
         else{
            this.last.setNext(newElement);
            this.last = newElement;
         }     
         this.length++;
   }
   public void remove(int newvalue){

   }
   public Element get(int position){
        if (position >= this.length || position < 0){
            throw new IndexOutOfBoundsException("Invalid Position: "+position);
        }
        Element current = this.first;
        for (int i=0;i<position;i++){
            if(current.getNext() != null){
                current = current.getNext();
            }
        }
        return current;
    }
}
