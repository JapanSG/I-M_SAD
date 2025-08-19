/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import level.Level;

/**
 *
 * @author japan
 */
public class Main {
    public static void main(String[] args) {
        App editor = new App("JBoxPusher");
        editor.setLevel(new Level("Hello", new int[] {3,4}));
        editor.run();
//        GameState gs = new GameState(new int[]{4,9});
//        int[][] matrix = gs.getState();
//        printM(matrix);
//        GameState cur = new GameState(new int[] {1,1});
//        System.out.println("___________________________");
//        printM(cur.getState());
//        cur.copy(gs);
//        System.out.println("___________________________");
//        printM(cur.getState());
        
    }
}
