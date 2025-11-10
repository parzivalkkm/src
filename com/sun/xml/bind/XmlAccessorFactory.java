// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAccessorFactory.java

package com.sun.xml.bind;

import java.lang.annotation.Annotation;

public interface XmlAccessorFactory
    extends Annotation
{

    public abstract Class value();
}
