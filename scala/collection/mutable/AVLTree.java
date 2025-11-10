// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVLTree.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.Tuple2;
import scala.collection.Iterator;
import scala.math.Ordering;

// Referenced classes of package scala.collection.mutable:
//            Node

public interface AVLTree
    extends Serializable
{

    public abstract int balance();

    public abstract int depth();

    public abstract Iterator iterator();

    public abstract boolean contains(Object obj, Ordering ordering);

    public abstract AVLTree insert(Object obj, Ordering ordering);

    public abstract AVLTree remove(Object obj, Ordering ordering);

    public abstract Tuple2 removeMin();

    public abstract Tuple2 removeMax();

    public abstract AVLTree rebalance();

    public abstract Node leftRotation();

    public abstract Node rightRotation();

    public abstract Node doubleLeftRotation();

    public abstract Node doubleRightRotation();
}
