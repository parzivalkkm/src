// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceDGS.java

package org.graphstream.stream.file;

import java.io.*;
import java.util.zip.GZIPInputStream;
import org.graphstream.stream.file.dgs.DGSParser;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceParser

public class FileSourceDGS extends FileSourceParser
{

    public FileSourceDGS()
    {
    }

    public ParserFactory getNewParserFactory()
    {
        return new ParserFactory() {

            public Parser newParser(Reader reader)
            {
                return new DGSParser(FileSourceDGS.this, reader);
            }

            final FileSourceDGS this$0;

            
            {
                this$0 = FileSourceDGS.this;
                super();
            }
        }
;
    }

    public boolean nextStep()
        throws IOException
    {
        try
        {
            return ((DGSParser)parser).nextStep();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    protected Reader createReaderForFile(String filename)
        throws IOException
    {
        InputStream is = null;
        is = new FileInputStream(filename);
        if(is.markSupported())
            is.mark(128);
        try
        {
            is = new GZIPInputStream(is);
        }
        catch(IOException e1)
        {
            if(is.markSupported())
            {
                try
                {
                    is.reset();
                }
                catch(IOException e2)
                {
                    e2.printStackTrace();
                }
            } else
            {
                try
                {
                    is.close();
                }
                catch(IOException e2)
                {
                    e2.printStackTrace();
                }
                is = new FileInputStream(filename);
            }
        }
        return new BufferedReader(new InputStreamReader(is));
    }
}
