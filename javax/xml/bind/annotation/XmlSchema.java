// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlSchema.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

// Referenced classes of package javax.xml.bind.annotation:
//            XmlNs, XmlNsForm

public interface XmlSchema
    extends Annotation
{

    public abstract XmlNs[] xmlns();

    public abstract String namespace();

    public abstract XmlNsForm elementFormDefault();

    public abstract XmlNsForm attributeFormDefault();

    public abstract String location();

    public static final String NO_LOCATION = "##generate";
}
