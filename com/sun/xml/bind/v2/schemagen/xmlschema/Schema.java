// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Schema.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            SchemaTop, Annotation, Import

public interface Schema
    extends SchemaTop, TypedXmlWriter
{

    public abstract Annotation annotation();

    public abstract Import _import();

    public abstract Schema targetNamespace(String s);

    public abstract Schema lang(String s);

    public abstract Schema id(String s);

    public abstract Schema elementFormDefault(String s);

    public abstract Schema attributeFormDefault(String s);

    public abstract Schema blockDefault(String as[]);

    public abstract Schema blockDefault(String s);

    public abstract Schema finalDefault(String as[]);

    public abstract Schema finalDefault(String s);

    public abstract Schema version(String s);
}
