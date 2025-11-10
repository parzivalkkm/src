// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Union.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.schemagen.xmlschema:
//            Annotated, SimpleTypeHost

public interface Union
    extends Annotated, SimpleTypeHost, TypedXmlWriter
{

    public abstract Union memberTypes(QName aqname[]);
}
