// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogTarget.java

package org.jfree.util;


public interface LogTarget
{

    public abstract void log(int i, Object obj);

    public abstract void log(int i, Object obj, Exception exception);

    public static final int ERROR = 0;
    public static final int WARN = 1;
    public static final int INFO = 2;
    public static final int DEBUG = 3;
    public static final String LEVELS[] = {
        "ERROR: ", "WARN:  ", "INFO:  ", "DEBUG: "
    };

}
