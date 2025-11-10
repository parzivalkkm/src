// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Test.java

package org.junit;

import java.lang.annotation.Annotation;

public interface Test
    extends Annotation
{
    public static class None extends Throwable
    {

        private static final long serialVersionUID = 1L;

        private None()
        {
        }
    }


    public abstract Class expected();

    public abstract long timeout();
}
