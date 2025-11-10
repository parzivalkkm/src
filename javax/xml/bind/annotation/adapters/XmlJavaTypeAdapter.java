// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlJavaTypeAdapter.java

package javax.xml.bind.annotation.adapters;

import java.lang.annotation.Annotation;

public interface XmlJavaTypeAdapter
    extends Annotation
{
    public static final class DEFAULT
    {

        public DEFAULT()
        {
        }
    }


    public abstract Class value();

    public abstract Class type();
}
