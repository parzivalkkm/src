// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DOMOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.marshaller.SAX2DOMEx;
import com.sun.xml.bind.v2.runtime.AssociationMap;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            SAXOutput, NamespaceContextImpl

public final class DOMOutput extends SAXOutput
{

    public DOMOutput(Node node, AssociationMap assoc)
    {
        super(new SAX2DOMEx(node));
        this.assoc = assoc;
        if(!$assertionsDisabled && assoc == null)
            throw new AssertionError();
        else
            return;
    }

    private SAX2DOMEx getBuilder()
    {
        return (SAX2DOMEx)out;
    }

    public void endStartTag()
        throws SAXException
    {
        super.endStartTag();
        Object op = nsContext.getCurrent().getOuterPeer();
        if(op != null)
            assoc.addOuter(getBuilder().getCurrentElement(), op);
        Object ip = nsContext.getCurrent().getInnerPeer();
        if(ip != null)
            assoc.addInner(getBuilder().getCurrentElement(), ip);
    }

    private final AssociationMap assoc;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/output/DOMOutput.desiredAssertionStatus();

}
