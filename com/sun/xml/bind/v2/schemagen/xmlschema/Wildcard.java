// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Wildcard.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Annotated

public interface Wildcard
    extends Annotated, TypedXmlWriter
{

    public abstract Wildcard processContents(String s);

    public abstract Wildcard namespace(String as[]);

    public abstract Wildcard namespace(String s);
}
