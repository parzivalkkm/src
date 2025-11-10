// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform.stream;

import java.io.*;
import javax.xml.transform.Source;

// Referenced classes of package javax.xml.transform.stream:
//            FilePathToURI

public class StreamSource
    implements Source
{

    public StreamSource()
    {
    }

    public StreamSource(InputStream inputstream)
    {
        setInputStream(inputstream);
    }

    public StreamSource(InputStream inputstream, String s)
    {
        setInputStream(inputstream);
        setSystemId(s);
    }

    public StreamSource(Reader reader1)
    {
        setReader(reader1);
    }

    public StreamSource(Reader reader1, String s)
    {
        setReader(reader1);
        setSystemId(s);
    }

    public StreamSource(String s)
    {
        systemId = s;
    }

    public StreamSource(File file)
    {
        setSystemId(file);
    }

    public void setInputStream(InputStream inputstream)
    {
        inputStream = inputstream;
    }

    public InputStream getInputStream()
    {
        return inputStream;
    }

    public void setReader(Reader reader1)
    {
        reader = reader1;
    }

    public Reader getReader()
    {
        return reader;
    }

    public void setPublicId(String s)
    {
        publicId = s;
    }

    public String getPublicId()
    {
        return publicId;
    }

    public void setSystemId(String s)
    {
        systemId = s;
    }

    public String getSystemId()
    {
        return systemId;
    }

    public void setSystemId(File file)
    {
        systemId = FilePathToURI.filepath2URI(file.getAbsolutePath());
    }

    public static final String FEATURE = "http://javax.xml.transform.stream.StreamSource/feature";
    private String publicId;
    private String systemId;
    private InputStream inputStream;
    private Reader reader;
}
