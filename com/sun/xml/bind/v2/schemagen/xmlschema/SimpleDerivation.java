// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleDerivation.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            SimpleRestriction, Union, List

public interface SimpleDerivation
    extends TypedXmlWriter
{

    public abstract SimpleRestriction restriction();

    public abstract Union union();

    public abstract List list();
}
