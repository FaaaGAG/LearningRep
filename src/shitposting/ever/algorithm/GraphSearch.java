package shitposting.ever.algorithm;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;

public class GraphSearch {
    public static void main(String[] args) {
        //на данном этапе происходит создание графа на основе хэш мэпа
        HashMap<String, String[]> listOfPersons = new HashMap<>();
        listOfPersons.put("Alice", new String[]{"Bob", "Tom"});
        listOfPersons.put("Bob", new String[]{"Cat", "Vera"});
        listOfPersons.put("Tom", null);
        listOfPersons.put("Cat", null);
        listOfPersons.put("Vera", null);
        String[] friends = {"Alice"};
        //здесь вызывается метод для поиска
        Find find = new Find(friends);
        System.out.println(find.find(listOfPersons, "Vera"));
    }
}
//класс для поиска человека с подходищим именем в графе
class Find {
    String[] friends;
    Deque<String> dequeOfPersons = new LinkedList<>();
    Find(String[] friends){
        this.friends = friends;
        for(String person  : friends){
            dequeOfPersons.add(person);
        }
    }
    public String find( HashMap<String, String[]> listOfPersons, String goalName){
        while (!dequeOfPersons.isEmpty()){
            String temp = dequeOfPersons.removeFirst();
            if(temp.equals(goalName)){
                return "Person " + goalName + " is founded";
            }
            if (listOfPersons.containsKey(temp)&&listOfPersons.get(temp)!= null){
                for (String person : listOfPersons.get(temp)){
                    dequeOfPersons.add(person);
                }
            }
        }
        return "Person not found";
    }
}