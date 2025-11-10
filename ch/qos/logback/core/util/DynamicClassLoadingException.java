// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicClassLoadingException.java

package ch.qos.logback.core.util;


public class DynamicClassLoadingException extends Exception
{

    public DynamicClassLoadingException(String desc, Throwable root)
    {
        super(desc, root);
    }

    private static final long serialVersionUID = 0x44dd8df54ee7da52L;
}
