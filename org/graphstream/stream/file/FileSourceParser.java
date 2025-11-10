// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceParser.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import org.graphstream.stream.SourceBase;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSource

public abstract class FileSourceParser extends SourceBase
    implements FileSource
{

    public abstract ParserFactory getNewParserFactory();

    protected FileSourceParser()
    {
        factory = getNewParserFactory();
    }

    public void readAll(String fileName)
        throws IOException
    {
        Parser parser = factory.newParser(createReaderForFile(fileName));
        try
        {
            parser.all();
            parser.close();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public void readAll(URL url)
        throws IOException
    {
        Parser parser = factory.newParser(new InputStreamReader(url.openStream()));
        try
        {
            parser.all();
            parser.close();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public void readAll(InputStream stream)
        throws IOException
    {
        Parser parser = factory.newParser(new InputStreamReader(stream));
        try
        {
            parser.all();
            parser.close();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public void readAll(Reader reader)
        throws IOException
    {
        Parser parser = factory.newParser(reader);
        try
        {
            parser.all();
            parser.close();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public void begin(String fileName)
        throws IOException
    {
        if(parser != null)
            end();
        parser = factory.newParser(createReaderForFile(fileName));
        try
        {
            parser.open();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public void begin(URL url)
        throws IOException
    {
        parser = factory.newParser(new InputStreamReader(url.openStream()));
        try
        {
            parser.open();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public void begin(InputStream stream)
        throws IOException
    {
        parser = factory.newParser(new InputStreamReader(stream));
        try
        {
            parser.open();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public void begin(Reader reader)
        throws IOException
    {
        parser = factory.newParser(reader);
        try
        {
            parser.open();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public boolean nextEvents()
        throws IOException
    {
        try
        {
            return parser.next();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public boolean nextStep()
        throws IOException
    {
        return nextEvents();
    }

    public void end()
        throws IOException
    {
        parser.close();
        parser = null;
    }

    protected Reader createReaderForFile(String filename)
        throws IOException
    {
        return new FileReader(filename);
    }

    protected ParserFactory factory;
    protected Parser parser;
}
