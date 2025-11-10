// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractObject.java

package soot.jimple.toolkits.pointer.representations;

import soot.Type;

public interface AbstractObject
{

    public abstract Type getType();

    public abstract String toString();

    public abstract String shortString();
}
