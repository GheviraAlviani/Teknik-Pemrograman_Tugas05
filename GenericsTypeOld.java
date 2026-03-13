/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasTekpro;

/**
 *
 * @author ghevira
 */
public class GenericsTypeOld {
private Object t;
public Object get() {
return t;
}
public void set(Object t) {
this.t = t;
}
public static void main(String args[]) {
GenericsTypeOld type = new GenericsTypeOld();

type.set("Java");
String str = (String) type.get(); // type casting, error prone and can cause ClassCastException
System.out.println(str);

}
}
