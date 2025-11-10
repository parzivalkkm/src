// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   macroImpl.scala

package scala.reflect.macros.internal;

import scala.annotation.Annotation;
import scala.annotation.StaticAnnotation;

public class macroImpl extends Annotation
    implements StaticAnnotation
{

    public Object referenceToMacroImpl()
    {
        return referenceToMacroImpl;
    }

    public macroImpl(Object referenceToMacroImpl)
    {
        this.referenceToMacroImpl = referenceToMacroImpl;
        super();
    }

    private final Object referenceToMacroImpl;
}
