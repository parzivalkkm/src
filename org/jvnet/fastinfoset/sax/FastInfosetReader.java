// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetReader.java

package org.jvnet.fastinfoset.sax;

import java.io.IOException;
import java.io.InputStream;
import org.jvnet.fastinfoset.FastInfosetException;
import org.jvnet.fastinfoset.FastInfosetParser;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;

// Referenced classes of package org.jvnet.fastinfoset.sax:
//            EncodingAlgorithmContentHandler, PrimitiveTypeContentHandler

public interface FastInfosetReader
    extends XMLReader, FastInfosetParser
{

    public abstract void parse(InputStream inputstream)
        throws IOException, FastInfosetException, SAXException;

    public abstract void setLexicalHandler(LexicalHandler lexicalhandler);

    public abstract LexicalHandler getLexicalHandler();

    public abstract void setDeclHandler(DeclHandler declhandler);

    public abstract DeclHandler getDeclHandler();

    public abstract void setEncodingAlgorithmContentHandler(EncodingAlgorithmContentHandler encodingalgorithmcontenthandler);

    public abstract EncodingAlgorithmContentHandler getEncodingAlgorithmContentHandler();

    public abstract void setPrimitiveTypeContentHandler(PrimitiveTypeContentHandler primitivetypecontenthandler);

    public abstract PrimitiveTypeContentHandler getPrimitiveTypeContentHandler();

    public static final String ENCODING_ALGORITHM_CONTENT_HANDLER_PROPERTY = "http://jvnet.org/fastinfoset/sax/properties/encoding-algorithm-content-handler";
    public static final String PRIMITIVE_TYPE_CONTENT_HANDLER_PROPERTY = "http://jvnet.org/fastinfoset/sax/properties/primitive-type-content-handler";
}
