// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributeSink.java

package org.graphstream.stream;


public interface AttributeSink
{

    public abstract void graphAttributeAdded(String s, long l, String s1, Object obj);

    public abstract void graphAttributeChanged(String s, long l, String s1, Object obj, Object obj1);

    public abstract void graphAttributeRemoved(String s, long l, String s1);

    public abstract void nodeAttributeAdded(String s, long l, String s1, String s2, Object obj);

    public abstract void nodeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1);

    public abstract void nodeAttributeRemoved(String s, long l, String s1, String s2);

    public abstract void edgeAttributeAdded(String s, long l, String s1, String s2, Object obj);

    public abstract void edgeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1);

    public abstract void edgeAttributeRemoved(String s, long l, String s1, String s2);
}
