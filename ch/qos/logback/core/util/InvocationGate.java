// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvocationGate.java

package ch.qos.logback.core.util;


public interface InvocationGate
{

    public abstract boolean isTooSoon(long l);

    public static final long TIME_UNAVAILABLE = -1L;
}
