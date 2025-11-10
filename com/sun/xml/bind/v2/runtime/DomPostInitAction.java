// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DomPostInitAction.java

package com.sun.xml.bind.v2.runtime;

import java.util.HashSet;
import java.util.Set;
import javax.xml.XMLConstants;
import org.w3c.dom.*;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            XMLSerializer

final class DomPostInitAction
    implements Runnable
{

    DomPostInitAction(Node node, XMLSerializer serializer)
    {
        this.node = node;
        this.serializer = serializer;
    }

    public void run()
    {
        Set declaredPrefixes = new HashSet();
        for(Node n = node; n != null && n.getNodeType() == 1; n = n.getParentNode())
        {
            NamedNodeMap atts = n.getAttributes();
            if(atts == null)
                continue;
            for(int i = 0; i < atts.getLength(); i++)
            {
                Attr a = (Attr)atts.item(i);
                String nsUri = a.getNamespaceURI();
                if(nsUri == null || !nsUri.equals("http://www.w3.org/2000/xmlns/"))
                    continue;
                String prefix = a.getLocalName();
                if(prefix == null)
                    continue;
                if(prefix.equals("xmlns"))
                    prefix = "";
                String value = a.getValue();
                if(value != null && declaredPrefixes.add(prefix))
                    serializer.addInscopeBinding(value, prefix);
            }

        }

    }

    private final Node node;
    private final XMLSerializer serializer;
}
