// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleType.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Annotated, SimpleDerivation

public interface SimpleType
    extends Annotated, SimpleDerivation, TypedXmlWriter
{

    public abstract SimpleType _final(String s);

    public abstract SimpleType _final(String as[]);

    public abstract SimpleType name(String s);
}
