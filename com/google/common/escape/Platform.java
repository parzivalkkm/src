// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Platform.java

package com.google.common.escape;


final class Platform
{

    private Platform()
    {
    }

    static char[] charBufferFromThreadLocal()
    {
        return (char[])DEST_TL.get();
    }

    private static final ThreadLocal DEST_TL = new ThreadLocal() {

        protected char[] initialValue()
        {
            return new char[1024];
        }

        protected volatile Object initialValue()
        {
            return initialValue();
        }

    }
;

}
