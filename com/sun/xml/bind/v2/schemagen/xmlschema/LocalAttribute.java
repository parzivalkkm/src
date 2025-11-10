// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalAttribute.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Annotated, AttributeType, FixedOrDefault

public interface LocalAttribute
    extends Annotated, AttributeType, FixedOrDefault, TypedXmlWriter
{

    public abstract LocalAttribute form(String s);

    public abstract LocalAttribute name(String s);

    public abstract LocalAttribute ref(QName qname);

    public abstract LocalAttribute use(String s);
}
