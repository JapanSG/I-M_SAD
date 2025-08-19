/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package level;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import history.Memento;

/**
 *
 * @author japan
 */
public class Level {
    private final String name;
    private final GameState curState;
    private final Memento oriState;
    
    public Level (String name, int[] playerPos){
        this.name = name;
        curState = new GameState(playerPos);
        oriState = curState.save();
    }
    
    public String getName(){
        return name;
    }
    
    public void reset(){
        oriState.restore();
    }
    
    public void update(Graphics2D g2){
        curState.update(g2);
    }
    
    public void move(KeyEvent e){
        curState.move(e);
    }
    
    public Memento save(){
        return curState.save();
    }
}
