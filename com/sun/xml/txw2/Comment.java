// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Comment.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Content, Document, ContentVisitor, NamespaceResolver

final class Comment extends Content
{

    public Comment(Document document, NamespaceResolver nsResolver, Object obj)
    {
        document.writeValue(obj, nsResolver, buffer);
    }

    boolean concludesPendingStartTag()
    {
        return false;
    }

    void accept(ContentVisitor visitor)
    {
        visitor.onComment(buffer);
    }

    private final StringBuilder buffer = new StringBuilder();
}
