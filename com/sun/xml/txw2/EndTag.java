// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EndTag.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Content, ContentVisitor

final class EndTag extends Content
{

    EndTag()
    {
    }

    boolean concludesPendingStartTag()
    {
        return true;
    }

    void accept(ContentVisitor visitor)
    {
        visitor.onEndTag();
    }
}
