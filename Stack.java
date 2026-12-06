/**
 * Implements a generic stack.  
 * 
 * @author Nathan Taylor
 * @version 12/5/2026
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here]
    public void push(E element){
        head = new Node<E>(element,head);
    }
    
    public E pop(){
        E result = null;
        if(head == null){
            return result;
        }
        E value = head.value;
        result = value;
        head = head.next;
        return result;
    }
    
    public E peek(){
        if(head == null){
            return null;
        }
        return head.value;
    }
    
    public boolean isEmpty(){
        return head == null;
    }
    
    public void clear(){
        head = null;
    }
    
    public int search(Object obj){
        int position = 1;
        Node<E> finger = head;
        int result = -1;
        while(finger != null){
            if(finger.value.equals(obj)){
                result = position;
            }
            finger = finger.next;
            position++;
        }
        return result;
    }
    
    public String toString(){
        String result = "";
        Node<E> finger = head;
        
        while(finger != null){
            if(!result.equals("")){
                result += " ";
            }
            result += finger.value;
            finger = finger.next;
        }
        return result;
    }
}
