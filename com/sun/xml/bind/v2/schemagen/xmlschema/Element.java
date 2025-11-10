// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Element.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Annotated, ComplexTypeHost, FixedOrDefault, SimpleTypeHost

public interface Element
    extends Annotated, ComplexTypeHost, FixedOrDefault, SimpleTypeHost, TypedXmlWriter
{

    public abstract Element type(QName qname);

    public abstract Element block(String as[]);

    public abstract Element block(String s);

    public abstract Element nillable(boolean flag);
}
