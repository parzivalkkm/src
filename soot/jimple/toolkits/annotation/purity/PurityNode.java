// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityNode.java

package soot.jimple.toolkits.annotation.purity;


public interface PurityNode
{

    public abstract boolean isInside();

    public abstract boolean isLoad();

    public abstract boolean isParam();
}
