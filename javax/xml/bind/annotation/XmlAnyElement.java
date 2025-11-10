// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAnyElement.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlAnyElement
    extends Annotation
{

    public abstract boolean lax();

    public abstract Class value();
}
