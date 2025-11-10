// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionHandler.java

package org.jf.dexlib2.iface;

import org.jf.dexlib2.iface.reference.TypeReference;

public interface ExceptionHandler
    extends Comparable
{

    public abstract String getExceptionType();

    public abstract TypeReference getExceptionTypeReference();

    public abstract int getHandlerCodeAddress();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract int compareTo(ExceptionHandler exceptionhandler);

    public volatile int compareTo(Object obj)
    {
        return compareTo((ExceptionHandler)obj);
    }
}
