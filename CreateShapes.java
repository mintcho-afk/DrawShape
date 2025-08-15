import java.awt.*;
/*
 * Filename: CreateShapes.java
 *
 * Lead Author(s):
 * Jack Ramos
 *
 * Other contributors:
 * Tasha Frankie
 * 
 * References:
 * Guzdial, M. J., & Ericson, B. (2007). Introduction to computing and
 * programming with Java: A multimedia approach. New York: Prentice Hall.
 * 
 * Date:09/5/2023
 *
 * Responsibilities of class: Draw a shape
 * 
 * Time spent (write the number of hours/minutes you worked on writing this
 * code): 3 hrs
 */
public class CreateShapes
{
    //Let's go turtles!!!
    
    public static void main (String[] args)

    {
        World w = new World();
        Turtle t1 = new Turtle(320,250,w);
        Turtle t2 = new Turtle(315,250,w);
        Turtle t3 = new Turtle(310,250,w);
        Turtle t4 = new Turtle(305,250,w);
        Color a = new Color (0,191,255);
        Color b = new Color (30,144,255);
        Color c = new Color (0,0,57);
        Color d = new Color (0,0,205);
        t1.setColor(a);
        t2.setColor(c);
        t3.setColor(b);
        t4.setColor(d);
        t1.setPenWidth(1);
        t2.setPenWidth(2);
        t3.setPenWidth(3);
        t4.setPenWidth(4);
        t1.drawShape(15);
        t2.drawShape(20);
        t3.drawShape(25);
        t4.drawShape(30);
       
    
    }
}