// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompatibleWith.java

package com.google.errorprone.annotations;

import java.lang.annotation.Annotation;

public interface CompatibleWith
    extends Annotation
{

    public abstract String value();
}
