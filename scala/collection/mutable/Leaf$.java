// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVLTree.scala

package scala.collection.mutable;

import scala.Product;
import scala.Tuple2;
import scala.collection.Iterator;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.collection.mutable:
//            AVLTree, Node

public final class Leaf$
    implements AVLTree, Product
{

    public Iterator iterator()
    {
        return AVLTree.class.iterator(this);
    }

    public boolean contains(Object value, Ordering ordering)
    {
        return AVLTree.class.contains(this, value, ordering);
    }

    public AVLTree insert(Object value, Ordering ordering)
    {
        return AVLTree.class.insert(this, value, ordering);
    }

    public AVLTree remove(Object value, Ordering ordering)
    {
        return AVLTree.class.remove(this, value, ordering);
    }

    public Tuple2 removeMin()
    {
        return AVLTree.class.removeMin(this);
    }

    public Tuple2 removeMax()
    {
        return AVLTree.class.removeMax(this);
    }

    public AVLTree rebalance()
    {
        return AVLTree.class.rebalance(this);
    }

    public Node leftRotation()
    {
        return AVLTree.class.leftRotation(this);
    }

    public Node rightRotation()
    {
        return AVLTree.class.rightRotation(this);
    }

    public Node doubleLeftRotation()
    {
        return AVLTree.class.doubleLeftRotation(this);
    }

    public Node doubleRightRotation()
    {
        return AVLTree.class.doubleRightRotation(this);
    }

    public int balance()
    {
        return balance;
    }

    public int depth()
    {
        return depth;
    }

    public String productPrefix()
    {
        return "Leaf";
    }

    public int productArity()
    {
        return 0;
    }

    public Object productElement(int x$1)
    {
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Leaf$;
    }

    public int hashCode()
    {
        return 0x24137e;
    }

    public String toString()
    {
        return "Leaf";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Leaf$()
    {
        AVLTree.class.$init$(this);
        scala.Product.class.$init$(this);
    }

    public static final Leaf$ MODULE$ = this;
    private final int balance = 0;
    private final int depth = -1;

    static 
    {
        new Leaf$();
    }
}
