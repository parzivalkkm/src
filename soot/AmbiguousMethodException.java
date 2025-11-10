// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbiguousMethodException.java

package soot;


public class AmbiguousMethodException extends RuntimeException
{

    public AmbiguousMethodException(String methodName, String className)
    {
        super(String.format("Ambiguous method name %s in class %s", new Object[] {
            methodName, className
        }));
    }

    private static final long serialVersionUID = 0xd393fc316962283dL;
}
