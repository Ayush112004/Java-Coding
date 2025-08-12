import java.util.*;
class Node{
    int data;
    Node prev,next;

    public Node(int data){
        this.data=data;
        this.prev=this.next=null;
    }
}
public class DLL {
    private Node head,tail;

    public void insertAtStart(int data){
        Node newNode = new Node(data);
        if(head==null){
            head=tail=newNode;
        }
        else{
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
    }

    public void inseetAtEnd(int data){
        Node newNode = new Node(data);
        if(tail==null){
            head=tail=newNode;
        }
        else{
            tail.next=newNode;
            newNode.prev=tail;
            tail=newNode;
        }
    }

    public void deleteByValue(int data){
        if(head==null){
            return;
        }   
        
    }
}
