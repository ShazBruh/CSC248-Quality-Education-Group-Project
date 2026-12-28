public class LinkedList <E> {

    private Node first;
    private Node last; 
    private Node current;

    public LinkedList(){
        first = null;
        last = null;
        current = null;
    }

    public boolean empty(){
        return (first == null);
    }

    public void insertAtFront (E insertItem){

        Node newNode = new Node(insertItem); // Create new node to store value inside

        if (empty()){
            first = newNode;
            last = newNode;
        }

        else{
            newNode.next = first;
            first = newNode;
        }
    }

    public void insertAtBack(E insertItem){
        Node newNode = new Node(insertItem);
        
        if(empty()){
            first = newNode;
            last = newNode; 
        }
        else{
            last.next = newNode;
            last = newNode;
        }
    }

    public E removeFromFront(){
        E removeItem = null;

        if(empty()){
            return removeItem;
        }

        removeItem = (E) first.data;

        if(first == last){
            first = null;
            last = null;
        }
        else
            first = first.next;

        return removeItem;
    }

    public E removeFromBack(){
        E removeItem = null;

        if(empty()){
            return removeItem;
        }

        removeItem = (E) last.data;

        if (first == last){
            first = null;
            last = null;
        }
        else{
            current = first;
            
            while (current.next != last){
                current = current.next;
            }

        last = current;
        last.next = null;
        }

        return removeItem;
    }

    public E getFirst(){
        if(empty()){
            return null;
        }
        else{
            current = current.next;
            return (E) current.data;
        }
    }

}
