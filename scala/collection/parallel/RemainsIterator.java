// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemainsIterator.scala

package scala.collection.parallel;

import scala.collection.Iterator;

public interface RemainsIterator
    extends Iterator
{

    public abstract int remaining();

    public abstract boolean isRemainingCheap();
}
