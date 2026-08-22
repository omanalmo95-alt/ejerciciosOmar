
package com.mycompany.omar_project1;

import javax.swing.JOptionPane;


public class Ejercicio3 {
    
    public void capturadatos(){
     
  String nombre1= JOptionPane.showInputDialog(null, "ingrese su nombre");
  JOptionPane.showInternalMessageDialog(null,"su nombrees:" + nombre1);
     
      int edad = Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese su edad"));
     JOptionPane.showMessageDialog(null,"su nombre es: " + edad);
             
     double estatura = Double.parseDouble(JOptionPane.showInputDialog(null, "ingrese su estatura"));
     JOptionPane.showMessageDialog(null,"su nombre es:" + estatura);
    }
          
}
