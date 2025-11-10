// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashEntry.scala

package scala.collection.mutable;


public interface HashEntry
{

    public abstract Object key();

    public abstract Object next();

    public abstract void next_$eq(Object obj);
}
