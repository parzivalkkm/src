// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElementRef.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlElementRef
    extends Annotation
{
    public static final class DEFAULT
    {

        public DEFAULT()
        {
        }
    }


    public abstract Class type();

    public abstract String namespace();

    public abstract String name();

    public abstract boolean required();
}
