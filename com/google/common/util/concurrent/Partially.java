// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Partially.java

package com.google.common.util.concurrent;

import java.lang.annotation.Annotation;

final class Partially
{
    static interface GwtIncompatible
        extends Annotation
    {

        public abstract String value();
    }


    private Partially()
    {
    }
}
