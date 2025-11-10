// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalElement.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Element, Occurs

public interface LocalElement
    extends Element, Occurs, TypedXmlWriter
{

    public abstract LocalElement form(String s);

    public abstract LocalElement name(String s);

    public abstract LocalElement ref(QName qname);
}
