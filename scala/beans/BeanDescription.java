// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanDescription.scala

package scala.beans;

import scala.annotation.Annotation;

public class BeanDescription extends Annotation
{

    public String description()
    {
        return description;
    }

    public BeanDescription(String description)
    {
        this.description = description;
        super();
    }

    private final String description;
}
