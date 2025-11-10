// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlSchemaTypes.java

package javax.xml.bind.annotation;

import java.lang.annotation.Annotation;

// Referenced classes of package javax.xml.bind.annotation:
//            XmlSchemaType

public interface XmlSchemaTypes
    extends Annotation
{

    public abstract XmlSchemaType[] value();
}
