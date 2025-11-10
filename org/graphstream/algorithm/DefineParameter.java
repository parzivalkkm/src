// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefineParameter.java

package org.graphstream.algorithm;

import java.lang.annotation.Annotation;

public interface DefineParameter
    extends Annotation
{

    public abstract String name();

    public abstract String description();

    public abstract double min();

    public abstract double max();

    public abstract Class type();

    public abstract String[] strings();

    public abstract String beforeSet();

    public abstract String afterSet();

    public abstract String setter();

    public abstract int priority();

    public abstract boolean optional();
}
