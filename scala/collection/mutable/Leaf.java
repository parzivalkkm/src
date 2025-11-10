// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVLTree.scala

package scala.collection.mutable;

import scala.Tuple2;
import scala.collection.Iterator;
import scala.math.Ordering;

// Referenced classes of package scala.collection.mutable:
//            Leaf$, Node, AVLTree

public final class Leaf
{

    public static Node doubleRightRotation()
    {
        return Leaf$.MODULE$.doubleRightRotation();
    }

    public static Node doubleLeftRotation()
    {
        return Leaf$.MODULE$.doubleLeftRotation();
    }

    public static Node rightRotation()
    {
        return Leaf$.MODULE$.rightRotation();
    }

    public static Node leftRotation()
    {
        return Leaf$.MODULE$.leftRotation();
    }

    public static AVLTree rebalance()
    {
        return Leaf$.MODULE$.rebalance();
    }

    public static Tuple2 removeMax()
    {
        return Leaf$.MODULE$.removeMax();
    }

    public static Tuple2 removeMin()
    {
        return Leaf$.MODULE$.removeMin();
    }

    public static AVLTree remove(Object obj, Ordering ordering)
    {
        return Leaf$.MODULE$.remove(obj, ordering);
    }

    public static AVLTree insert(Object obj, Ordering ordering)
    {
        return Leaf$.MODULE$.insert(obj, ordering);
    }

    public static boolean contains(Object obj, Ordering ordering)
    {
        return Leaf$.MODULE$.contains(obj, ordering);
    }

    public static Iterator iterator()
    {
        return Leaf$.MODULE$.iterator();
    }

    public static String toString()
    {
        return Leaf$.MODULE$.toString();
    }

    public static int hashCode()
    {
        return Leaf$.MODULE$.hashCode();
    }

    public static boolean canEqual(Object obj)
    {
        return Leaf$.MODULE$.canEqual(obj);
    }

    public static Iterator productIterator()
    {
        return Leaf$.MODULE$.productIterator();
    }

    public static Object productElement(int i)
    {
        return Leaf$.MODULE$.productElement(i);
    }

    public static int productArity()
    {
        return Leaf$.MODULE$.productArity();
    }

    public static String productPrefix()
    {
        return Leaf$.MODULE$.productPrefix();
    }

    public static int depth()
    {
        return Leaf$.MODULE$.depth();
    }

    public static int balance()
    {
        return Leaf$.MODULE$.balance();
    }
}
