// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckParams.java

package fj.test.reflect;

import java.lang.annotation.Annotation;

public interface CheckParams
    extends Annotation
{

    public abstract int minSuccessful();

    public abstract int maxDiscarded();

    public abstract int minSize();

    public abstract int maxSize();
}
