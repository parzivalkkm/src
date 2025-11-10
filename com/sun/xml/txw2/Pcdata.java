// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pcdata.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Text, ContentVisitor, Document, NamespaceResolver

final class Pcdata extends Text
{

    Pcdata(Document document, NamespaceResolver nsResolver, Object obj)
    {
        super(document, nsResolver, obj);
    }

    void accept(ContentVisitor visitor)
    {
        visitor.onPcdata(buffer);
    }
}
