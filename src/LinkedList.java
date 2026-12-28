//import java.util.*;

public class LinkedList <E>
{
    private Node first;//the 1st node
    private Node last;//the last node
    private Node current; //if any
   
    public LinkedList() // default constructor
    {
        first = null;//set the linked list to null
        last = null;
        current = null;  
    }
    
    public boolean isEmpty()
    {    return (first == null);    }   
    
    public void insertAtFront(E insertItem) 
    {
       Node newNode = new Node(insertItem);//create new node with value received
       
      if (isEmpty())
      {
          first = newNode;
         last = newNode;
      }
      
        else
      {
          newNode.next = first;
          first = newNode;
      }
    }
     
    public void insertAtBack(E insertItem)
    {
        Node newNode = new Node(insertItem);
        
        if(isEmpty())
        {
            first = newNode;
            last = newNode;
        }
        else
        {
            last.next = newNode;
            last = newNode;
        }
    }
     
    public E removeFromFront()
    {
        E removeItem = null;
        
        if(isEmpty())
        {
            return removeItem;
        }
        
        removeItem = (E) first.data;
        
        if(first == last)
        {
            first = null;
            last = null;
        }
        else
            first = first.next;
           
        return removeItem;
    }
    
    public E removeFromBack()
    {
        E removeItem = null;
        
        if(isEmpty())
        {
            return removeItem;
        }
        
        removeItem = (E) last.data;
          
        if (first == last)
        {
            first = null;
            last = null;
        }      
        else
        {
         current = first;
         
         while(current.next != last)
             current = current.next;
             
         last = current;
         last.next = null;
        }
        
        return removeItem;
      }
     
    public E getFirst() 
    {
        if(isEmpty())
            return null;
        else
        {
            current = first;
            return (E) current.data;
        }
    }
     
    public E getNext()
    {
        if(current == last)
            return null;
        else
        {
            current = current.next;
            return (E) current.data;
        }
    }         
}



