// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IncompatibleClassException.java

package ch.qos.logback.core.util;


public class IncompatibleClassException extends Exception
{

    IncompatibleClassException(Class requestedClass, Class obtainedClass)
    {
        this.requestedClass = requestedClass;
        this.obtainedClass = obtainedClass;
    }

    private static final long serialVersionUID = 0xaf2f39dfda752c83L;
    Class requestedClass;
    Class obtainedClass;
}
