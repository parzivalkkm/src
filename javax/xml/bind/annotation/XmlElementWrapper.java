// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElementWrapper.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlElementWrapper
    extends Annotation
{

    public abstract String name();

    public abstract String namespace();

    public abstract boolean nillable();

    public abstract boolean required();
}
