// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopLevelElement.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Element

public interface TopLevelElement
    extends Element, TypedXmlWriter
{

    public abstract TopLevelElement _final(String as[]);

    public abstract TopLevelElement _final(String s);

    public abstract TopLevelElement _abstract(boolean flag);

    public abstract TopLevelElement substitutionGroup(QName qname);

    public abstract TopLevelElement name(String s);
}
