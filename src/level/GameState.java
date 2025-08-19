/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package level;

import java.awt.event.KeyEvent;
import history.Memento;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.time.LocalTime;

/**
 *
 * @author japan
 */
public class GameState {
    private final int state[][];
    private final int pc[];
    
    public GameState(int[] pc){
        this.pc = new int[2];
        this.state = new int[10][10];
        this.pc[0] = pc[0];
        this.pc[1] = pc[1];
        state[pc[0]][pc[1]] = 1;
    }
    
    public void move(KeyEvent k){
        if (k.getKeyCode() == KeyEvent.VK_W && pc[1] != 0){
            move(pc[0], pc[1] - 1);
        }
        else if (k.getKeyCode() == KeyEvent.VK_A && pc[0] != 0){
            move(pc[0] - 1, pc[1]);
        }
        else if (k.getKeyCode() == KeyEvent.VK_S && pc[1] != 9){
            move(pc[0], pc[1] + 1);
        }
        else if (k.getKeyCode() == KeyEvent.VK_D && pc[0] != 9){
            move(pc[0] + 1, pc[1]);
        }
    }
    
    public void update(Graphics2D g2){
        for (int i = 0; i < 10; i++){
            for (int j = 0; j < 10; j++){
                if (state[i][j] == 1){
                    g2.setPaint(Color.RED);
                }
                else{
                    g2.setPaint(Color.GRAY);
                }
                Rectangle r = new Rectangle(i*60, j*60, 60, 60);
                g2.fill(r);
            }
        }
    }
    
    private void restore(ConcreteMemento snapshot){
        matrixCopy(snapshot.state, state);
        System.arraycopy(snapshot.pc, 0, pc, 0, 2);
    }
    
    public Memento save(){
        return new ConcreteMemento();
    }
    
    private void move(int x, int y){
        state[pc[0]][pc[1]] = 0;
        pc[0] = x;
        pc[1] = y;
        state[pc[0]][pc[1]] = 1;
    }

    private static void matrixCopy(int[][] src, int[][] dest){
        for (int i = 0; i < 10; i++){
           System.arraycopy(src[i], 0, dest[i], 0, 10);
        }
    }

    private class ConcreteMemento implements Memento{

        final LocalTime time;
        final int[][] state;
        final int[] pc; 

        public ConcreteMemento(){
            this.state = new int[10][10];
            matrixCopy(GameState.this.state, this.state);
            pc = new int[2];
            System.arraycopy(GameState.this.pc, 0, pc, 0, 2);
            time = LocalTime.now();
        }
        
        @Override
        public void restore(){
            GameState.this.restore(this);
        }

        @Override
        public LocalTime getSnapshotTime() {
            return time;
        }
    }
}
