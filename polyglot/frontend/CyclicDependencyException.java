// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CyclicDependencyException.java

package polyglot.frontend;


public class CyclicDependencyException extends Exception
{

    public CyclicDependencyException()
    {
    }

    public CyclicDependencyException(String m)
    {
        super(m);
    }
}
