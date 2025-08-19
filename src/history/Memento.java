/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package history;

import java.time.LocalTime;
/**
 *
 * @author japan
 */
public interface Memento {
    public LocalTime getSnapshotTime();
    public void restore();
}
