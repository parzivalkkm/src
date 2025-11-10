// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlJavaTypeAdapters.java

package javax.xml.bind.annotation.adapters;

import java.lang.annotation.Annotation;

// Referenced classes of package javax.xml.bind.annotation.adapters:
//            XmlJavaTypeAdapter

public interface XmlJavaTypeAdapters
    extends Annotation
{

    public abstract XmlJavaTypeAdapter[] value();
}
