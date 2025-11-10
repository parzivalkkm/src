// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementSink.java

package org.graphstream.stream;


public interface ElementSink
{

    public abstract void nodeAdded(String s, long l, String s1);

    public abstract void nodeRemoved(String s, long l, String s1);

    public abstract void edgeAdded(String s, long l, String s1, String s2, String s3, boolean flag);

    public abstract void edgeRemoved(String s, long l, String s1);

    public abstract void graphCleared(String s, long l);

    public abstract void stepBegins(String s, long l, double d);
}
