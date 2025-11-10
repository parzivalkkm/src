// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAttribute.java

package com.sun.xml.txw2.annotation;

import java.lang.annotation.Annotation;

public interface XmlAttribute
    extends Annotation
{

    public abstract String value();

    public abstract String ns();
}
