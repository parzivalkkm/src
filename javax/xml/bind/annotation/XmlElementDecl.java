// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlElementDecl.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

public interface XmlElementDecl
    extends Annotation
{
    public static final class GLOBAL
    {

        public GLOBAL()
        {
        }
    }


    public abstract Class scope();

    public abstract String namespace();

    public abstract String name();

    public abstract String substitutionHeadNamespace();

    public abstract String substitutionHeadName();

    public abstract String defaultValue();
}
