// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Theory.java

package org.junit.experimental.theories;

import java.lang.annotation.Annotation;

public interface Theory
    extends Annotation
{

    public abstract boolean nullsAccepted();
}
