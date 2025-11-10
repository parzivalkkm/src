// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanDisplayName.scala

package scala.beans;

import scala.annotation.Annotation;

public class BeanDisplayName extends Annotation
{

    public String name()
    {
        return name;
    }

    public BeanDisplayName(String name)
    {
        this.name = name;
        super();
    }

    private final String name;
}
