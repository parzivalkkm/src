// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComplexTypeModel.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            AttrDecls, TypeDefParticle, SimpleContent, ComplexContent

public interface ComplexTypeModel
    extends AttrDecls, TypeDefParticle, TypedXmlWriter
{

    public abstract SimpleContent simpleContent();

    public abstract ComplexContent complexContent();

    public abstract ComplexTypeModel mixed(boolean flag);
}
