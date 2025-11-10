// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAttribute.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlAttribute
    extends Annotation
{

    public abstract String name();

    public abstract boolean required();

    public abstract String namespace();
}
