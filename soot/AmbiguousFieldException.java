// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbiguousFieldException.java

package soot;


public class AmbiguousFieldException extends RuntimeException
{

    public AmbiguousFieldException(String fieldName, String className)
    {
        super(String.format("Ambiguous field name %s in class %s", new Object[] {
            fieldName, className
        }));
    }

    private static final long serialVersionUID = 0xe8394b596e53b067L;
}
