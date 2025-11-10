// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModelContainer.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            LocalElement, Any, ExplicitGroup

public interface ContentModelContainer
    extends TypedXmlWriter
{

    public abstract LocalElement element();

    public abstract Any any();

    public abstract ExplicitGroup all();

    public abstract ExplicitGroup sequence();

    public abstract ExplicitGroup choice();
}
