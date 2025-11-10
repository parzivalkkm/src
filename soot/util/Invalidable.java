// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Invalidable.java

package soot.util;


public interface Invalidable
{

    public abstract boolean isInvalid();

    public abstract void invalidate();
}
