// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixMethodOrder.java

package org.junit;

import java.lang.annotation.Annotation;
import org.junit.runners.MethodSorters;

public interface FixMethodOrder
    extends Annotation
{

    public abstract MethodSorters value();
}
