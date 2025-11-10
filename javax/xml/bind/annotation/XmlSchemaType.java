// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlSchemaType.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlSchemaType
    extends Annotation
{
    public static final class DEFAULT
    {

        public DEFAULT()
        {
        }
    }


    public abstract String name();

    public abstract String namespace();

    public abstract Class type();
}
