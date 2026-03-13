/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasTekpro;

/**
 *
 * @author ghevira
 */

public class GenericsType<T> {
private T t;
public T get() {
return this.t;
}
public void set(T t1) {
this.t = t1;
}
public static void main(String args[]) {
GenericsType<String>type = new GenericsType<>();
type.set("Java"); // valid
System.out.println("Value dari type: " + type.get());


GenericsType type1 = new GenericsType(); // raw type
type1.set("Java"); // valid
type1.set(10); // valid and autoboxing support
System.out.println("Value dari type1: " + type1.get());
}

}
