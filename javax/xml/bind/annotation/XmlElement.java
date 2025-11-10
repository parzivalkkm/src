// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElement.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlElement
    extends Annotation
{
    public static final class DEFAULT
    {

        public DEFAULT()
        {
        }
    }


    public abstract String name();

    public abstract boolean nillable();

    public abstract boolean required();

    public abstract String namespace();

    public abstract String defaultValue();

    public abstract Class type();
}
