// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IncompatibleModifiers.java

package com.google.errorprone.annotations;

import java.lang.annotation.Annotation;
import javax.lang.model.element.Modifier;

public interface IncompatibleModifiers
    extends Annotation
{

    public abstract Modifier[] value();
}
