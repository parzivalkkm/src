// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NativeMethodNotSupportedException.java

package soot.jimple.toolkits.pointer.nativemethods;

import soot.SootMethod;

public class NativeMethodNotSupportedException extends RuntimeException
{

    public NativeMethodNotSupportedException(SootMethod method)
    {
        String message = (new StringBuilder()).append("The following native method is not supported: \n  ").append(method.getSignature()).toString();
        msg = message;
    }

    public NativeMethodNotSupportedException(String message)
    {
        msg = message;
    }

    public NativeMethodNotSupportedException()
    {
    }

    public String toString()
    {
        return msg;
    }

    private String msg;
}
