// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlNs.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlNs
    extends Annotation
{

    public abstract String prefix();

    public abstract String namespaceURI();
}
