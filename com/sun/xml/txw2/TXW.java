// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TXW.java

package com.sun.xml.txw2;

import com.sun.xml.txw2.annotation.XmlElement;
import com.sun.xml.txw2.annotation.XmlNamespace;
import com.sun.xml.txw2.output.TXWSerializer;
import com.sun.xml.txw2.output.XmlSerializer;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.txw2:
//            Document, ContainerElement, TypedXmlWriter

public abstract class TXW
{

    private TXW()
    {
    }

    static QName getTagName(Class c)
    {
        String localName = "";
        String nsUri = "##default";
        XmlElement xe = (XmlElement)c.getAnnotation(com/sun/xml/txw2/annotation/XmlElement);
        if(xe != null)
        {
            localName = xe.value();
            nsUri = xe.ns();
        }
        if(localName.length() == 0)
        {
            localName = c.getName();
            int idx = localName.lastIndexOf('.');
            if(idx >= 0)
                localName = localName.substring(idx + 1);
            localName = (new StringBuilder()).append(Character.toLowerCase(localName.charAt(0))).append(localName.substring(1)).toString();
        }
        if(nsUri.equals("##default"))
        {
            Package pkg = c.getPackage();
            if(pkg != null)
            {
                XmlNamespace xn = (XmlNamespace)pkg.getAnnotation(com/sun/xml/txw2/annotation/XmlNamespace);
                if(xn != null)
                    nsUri = xn.value();
            }
        }
        if(nsUri.equals("##default"))
            nsUri = "";
        return new QName(nsUri, localName);
    }

    public static TypedXmlWriter create(Class rootElement, XmlSerializer out)
    {
        if(out instanceof TXWSerializer)
        {
            TXWSerializer txws = (TXWSerializer)out;
            return txws.txw._element(rootElement);
        } else
        {
            Document doc = new Document(out);
            QName n = getTagName(rootElement);
            return (new ContainerElement(doc, null, n.getNamespaceURI(), n.getLocalPart()))._cast(rootElement);
        }
    }

    public static TypedXmlWriter create(QName tagName, Class rootElement, XmlSerializer out)
    {
        if(out instanceof TXWSerializer)
        {
            TXWSerializer txws = (TXWSerializer)out;
            return txws.txw._element(tagName, rootElement);
        } else
        {
            return (new ContainerElement(new Document(out), null, tagName.getNamespaceURI(), tagName.getLocalPart()))._cast(rootElement);
        }
    }
}
