/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fatihbiricik;

public class fatihBiricikNode<T> {

    T data;
    boolean isThere;
    fatihBiricikNode<T> next;
    fatihBiricikNode<T> down;

    public fatihBiricikNode(T data) {
        this.data = data;
        isThere = false;
        this.next = null;
        this.down = null;
    }

    public fatihBiricikNode() {
    }

}
