// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform.sax;

import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

public class SAXSource
    implements Source
{

    public SAXSource()
    {
    }

    public SAXSource(XMLReader xmlreader, InputSource inputsource)
    {
        reader = xmlreader;
        inputSource = inputsource;
    }

    public SAXSource(InputSource inputsource)
    {
        inputSource = inputsource;
    }

    public void setXMLReader(XMLReader xmlreader)
    {
        reader = xmlreader;
    }

    public XMLReader getXMLReader()
    {
        return reader;
    }

    public void setInputSource(InputSource inputsource)
    {
        inputSource = inputsource;
    }

    public InputSource getInputSource()
    {
        return inputSource;
    }

    public void setSystemId(String s)
    {
        if(null == inputSource)
            inputSource = new InputSource(s);
        else
            inputSource.setSystemId(s);
    }

    public String getSystemId()
    {
        if(inputSource == null)
            return null;
        else
            return inputSource.getSystemId();
    }

    public static InputSource sourceToInputSource(Source source)
    {
        if(source instanceof SAXSource)
            return ((SAXSource)source).getInputSource();
        if(source instanceof StreamSource)
        {
            StreamSource streamsource = (StreamSource)source;
            InputSource inputsource = new InputSource(streamsource.getSystemId());
            inputsource.setByteStream(streamsource.getInputStream());
            inputsource.setCharacterStream(streamsource.getReader());
            inputsource.setPublicId(streamsource.getPublicId());
            return inputsource;
        } else
        {
            return null;
        }
    }

    public static final String FEATURE = "http://javax.xml.transform.sax.SAXSource/feature";
    private XMLReader reader;
    private InputSource inputSource;
}
