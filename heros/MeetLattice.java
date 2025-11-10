// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MeetLattice.java

package heros;


public interface MeetLattice
{

    public abstract Object topElement();

    public abstract Object bottomElement();

    public abstract Object meet(Object obj, Object obj1);
}
