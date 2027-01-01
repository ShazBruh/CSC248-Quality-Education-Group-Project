public class Stack<E> {
    
    private LinkedList<E> list = new LinkedList<>();

    public void push(E value){
        list.insertAtFront(value);
    }

    public E pop(){
        return list.removeFromFront();
    }

    public E peek(){
        return list.getFirst();
    }

    public boolean isEmpty(){
         return list.isEmpty();

    }
}
