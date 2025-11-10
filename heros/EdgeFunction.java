// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeFunction.java

package heros;


public interface EdgeFunction
{

    public abstract Object computeTarget(Object obj);

    public abstract EdgeFunction composeWith(EdgeFunction edgefunction);

    public abstract EdgeFunction meetWith(EdgeFunction edgefunction);

    public abstract boolean equalTo(EdgeFunction edgefunction);
}
