package shitposting.ever.collection;

public class MyLinkedList {
    public static void main(String[] args) {
        LinkedListExample<String> linkedListExample = new LinkedListExample<>();
        linkedListExample.add("23");
        linkedListExample.add("ehkw");
        linkedListExample.add("DEADLIST");
        System.out.println(linkedListExample.toString());
        System.out.println(linkedListExample.get(0));
        System.out.println(linkedListExample.get(1));
        System.out.println(linkedListExample.get(2));
        linkedListExample.remove(2);
        System.out.println(linkedListExample.toString());
        linkedListExample.remove(0);
        System.out.println(linkedListExample.toString());

    }
}

class LinkedListExample<Element>{
    private NodeExample<Element> startPoint;
    private int size = 0;
    public void add(Element value){
        if(startPoint == null){
            startPoint = new NodeExample<>(value);
        } else{
            NodeExample<Element> temp = startPoint;
            while (temp.getNext()!=null){
                temp = temp.getNext();
            }
            temp.setNext(new NodeExample<>(value));
        }
        size++;
    }
    public Element get (int index){
        NodeExample<Element> temp = startPoint;
        int curretnIndex = 0;
        while(temp != null){
            if(curretnIndex == index){
                return temp.element;
            }
            temp = temp.getNext();
            curretnIndex++;
        }
        throw new IllegalArgumentException();
    }
    public void remove (int index){
        if(index == 0){
            startPoint = startPoint.getNext();
            size--;
        }
        int currentIndex = 0;
        NodeExample<Element> temp = startPoint;
        while (temp!=null){
           if(currentIndex == index-1){
               temp.setNext(temp.getNext().getNext());
               size--;
               return;
           } else {
               temp = temp.getNext();
               currentIndex++;
           }
        }
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        NodeExample<Element> temp = startPoint;
        while (temp != null){
            str.append(temp.getElement().toString());
            str.append("; ");
            temp = temp.getNext();
        }
        return str.toString();
    }

    private static class NodeExample<Element>{
        Element element;
        NodeExample<Element> next;

        NodeExample(Element element){
            this.element = element;
        }

        public void setElement(Element element) {
            this.element = element;
        }
        public void setNext(NodeExample<Element> next) {
            this.next = next;
        }
        public Element getElement() {
            return element;
        }
        public NodeExample<Element> getNext() {
            return next;
        }
    }
}

