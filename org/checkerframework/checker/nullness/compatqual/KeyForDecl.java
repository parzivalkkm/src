// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyForDecl.java

package org.checkerframework.checker.nullness.compatqual;

import java.lang.annotation.Annotation;

public interface KeyForDecl
    extends Annotation
{

    public abstract String[] value();
}
