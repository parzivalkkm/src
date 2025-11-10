// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML_DOM_FI.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.dom.DOMDocumentSerializer;
import java.io.InputStream;
import java.io.OutputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

// Referenced classes of package com.sun.xml.fastinfoset.tools:
//            TransformInputOutput

public class XML_DOM_FI extends TransformInputOutput
{

    public XML_DOM_FI()
    {
    }

    public void parse(InputStream document, OutputStream finf, String workingDirectory)
        throws Exception
    {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        DocumentBuilder db = dbf.newDocumentBuilder();
        if(workingDirectory != null)
            db.setEntityResolver(createRelativePathResolver(workingDirectory));
        org.w3c.dom.Document d = db.parse(document);
        DOMDocumentSerializer s = new DOMDocumentSerializer();
        s.setOutputStream(finf);
        s.serialize(d);
    }

    public void parse(InputStream document, OutputStream finf)
        throws Exception
    {
        parse(document, finf, null);
    }

    public static void main(String args[])
        throws Exception
    {
        XML_DOM_FI p = new XML_DOM_FI();
        p.parse(args);
    }
}
