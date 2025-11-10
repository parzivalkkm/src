// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Transformation.java

package polyglot.util;


public interface Transformation
{

    public abstract Object transform(Object obj);

    public static final Object NOTHING = new Object();

}
