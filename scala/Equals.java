// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Equals.scala

package scala;


public interface Equals
{

    public abstract boolean canEqual(Object obj);

    public abstract boolean equals(Object obj);
}
