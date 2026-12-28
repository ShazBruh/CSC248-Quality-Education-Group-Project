public class Queue <E> extends LinkedList{
    
    public Queue() {

    }

    public void enqueue(E element){
        insertAtBack(element);
    } 

    public E dequeue(){
        return (E) removeFromFront();
    }

    public E getFront(){
        return (E) getFirst();
    }

    public E getEnd(){
        E O = (E) removeFromBack();
        insertAtBack(O);
        return O;
    }

}
