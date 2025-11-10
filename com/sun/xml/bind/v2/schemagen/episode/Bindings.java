// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Bindings.java

package com.sun.xml.bind.v2.schemagen.episode;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.episode:
//            Klass, SchemaBindings

public interface Bindings
    extends TypedXmlWriter
{

    public abstract Bindings bindings();

    public abstract Klass klass();

    public abstract Klass typesafeEnumClass();

    public abstract SchemaBindings schemaBindings();

    public abstract void scd(String s);

    public abstract void version(String s);
}
