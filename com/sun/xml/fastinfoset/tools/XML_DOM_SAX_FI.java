// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML_DOM_SAX_FI.java

package com.sun.xml.fastinfoset.tools;

import java.io.InputStream;
import java.io.OutputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import org.jvnet.fastinfoset.FastInfosetResult;

// Referenced classes of package com.sun.xml.fastinfoset.tools:
//            TransformInputOutput

public class XML_DOM_SAX_FI extends TransformInputOutput
{

    public XML_DOM_SAX_FI()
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
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer t = tf.newTransformer();
        t.transform(new DOMSource(d), new FastInfosetResult(finf));
    }

    public void parse(InputStream document, OutputStream finf)
        throws Exception
    {
        parse(document, finf, null);
    }

    public static void main(String args[])
        throws Exception
    {
        XML_DOM_SAX_FI p = new XML_DOM_SAX_FI();
        p.parse(args);
    }
}
