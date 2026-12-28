
public class Node <E>
{
    E data;         //data is an object type
    Node<E> next;   //the pointer points to the next node
   
    Node(E obj)     //constructor to initialize the first node
    {  data = obj;    }
}