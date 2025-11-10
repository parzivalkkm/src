// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedBy.java

package heros;

import java.lang.annotation.Annotation;

public interface SynchronizedBy
    extends Annotation
{

    public abstract String value();
}
