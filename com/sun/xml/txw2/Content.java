// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Content.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Document, ContentVisitor

abstract class Content
{

    Content()
    {
    }

    final Content getNext()
    {
        return next;
    }

    final void setNext(Document doc, Content next)
    {
        if(!$assertionsDisabled && next == null)
            throw new AssertionError();
        if(!$assertionsDisabled && this.next != null)
        {
            throw new AssertionError((new StringBuilder()).append("next of ").append(this).append(" is already set to ").append(this.next).toString());
        } else
        {
            this.next = next;
            doc.run();
            return;
        }
    }

    boolean isReadyToCommit()
    {
        return true;
    }

    abstract boolean concludesPendingStartTag();

    abstract void accept(ContentVisitor contentvisitor);

    public void written()
    {
    }

    private Content next;
    static final boolean $assertionsDisabled = !com/sun/xml/txw2/Content.desiredAssertionStatus();

}
