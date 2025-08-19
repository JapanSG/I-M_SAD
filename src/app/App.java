/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import history.History;
import level.Level;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author japan
 */
public class App extends JFrame{
    
    private Level level;
    private final History history;
    

    public App(String name){
        super(name);
        history = new History();
        this.setSize(new Dimension(600, 600));
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.addKeyListener(new Controller());
    }
    
    public void run(){
        this.setVisible(true);
    }
    
    public void setLevel(Level level){
        this.level = level;
        history.save(level.save());
        this.repaint();
    }
    
    @Override
    public void paint(Graphics g){
        if (level == null){
            return;
        }
        level.update((Graphics2D)g);
    }
    
    private class Controller implements KeyListener{

        @Override
        public void keyTyped(KeyEvent e) {
           
        }

        @Override
        public void keyPressed(KeyEvent e) {
            if ((e.getModifiersEx() & KeyEvent.CTRL_DOWN_MASK) != 0){
                if (e.getKeyCode() == KeyEvent.VK_Z){
                    history.restore();
                    System.out.println("Undo");
                    App.this.repaint();
//                  printM(level.curState.state);
                }
                return;
            }
            if (e.getKeyChar() == 'r'){
                level.reset();
                System.out.println("Refresh");
                App.this.repaint();
                return;
            }
            history.save(level.save());
            level.move(e);
            System.out.println(e.getKeyChar());
            App.this.repaint();
        }

        @Override
        public void keyReleased(KeyEvent e) {
            
        }
    }
}
