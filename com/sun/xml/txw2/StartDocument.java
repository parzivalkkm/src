// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartDocument.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Content, ContentVisitor

final class StartDocument extends Content
{

    StartDocument()
    {
    }

    boolean concludesPendingStartTag()
    {
        return true;
    }

    void accept(ContentVisitor visitor)
    {
        visitor.onStartDocument();
    }
}
