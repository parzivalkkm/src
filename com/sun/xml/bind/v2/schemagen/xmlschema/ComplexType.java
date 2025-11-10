// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComplexType.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Annotated, ComplexTypeModel

public interface ComplexType
    extends Annotated, ComplexTypeModel, TypedXmlWriter
{

    public abstract ComplexType _final(String as[]);

    public abstract ComplexType _final(String s);

    public abstract ComplexType block(String as[]);

    public abstract ComplexType block(String s);

    public abstract ComplexType _abstract(boolean flag);

    public abstract ComplexType name(String s);
}
