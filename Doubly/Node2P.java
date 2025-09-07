package Doubly;
public class Node2P {
    int data; //data
    Node2P next; //pointer next
    Node2P previous; //pointer prev

    Node2P(){}

    Node2P(int theData){
        data=theData;
    }

    Node2P(int theData, Node2P thePrevious, Node2P theNext){
        data=theData;
        previous=thePrevious;
        next=theNext;
    }
}
