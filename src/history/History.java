/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package history;

import java.util.Stack;
/**
 *
 * @author japan
 */
public class History {
    
    private final Stack<Memento> history;
    
    public History(){
        history = new Stack();
    }
    
    public void save(Memento snapshot){
        history.push(snapshot);
    }

    public void restore(){
        if (history.isEmpty()){
            return;
        }
        history.pop().restore();
    }
}
