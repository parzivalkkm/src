// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataPoint.java

package org.junit.experimental.theories;

import java.lang.annotation.Annotation;

public interface DataPoint
    extends Annotation
{

    public abstract String[] value();

    public abstract Class[] ignoredExceptions();
}
