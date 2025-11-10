// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FI_SAX_XML.java

package com.sun.xml.fastinfoset.tools;

import java.io.InputStream;
import java.io.OutputStream;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import org.jvnet.fastinfoset.FastInfosetSource;

// Referenced classes of package com.sun.xml.fastinfoset.tools:
//            TransformInputOutput

public class FI_SAX_XML extends TransformInputOutput
{

    public FI_SAX_XML()
    {
    }

    public void parse(InputStream finf, OutputStream xml)
        throws Exception
    {
        Transformer tx = TransformerFactory.newInstance().newTransformer();
        tx.transform(new FastInfosetSource(finf), new StreamResult(xml));
    }

    public static void main(String args[])
        throws Exception
    {
        FI_SAX_XML p = new FI_SAX_XML();
        p.parse(args);
    }
}
