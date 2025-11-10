// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceGML.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.io.Reader;
import org.graphstream.stream.file.gml.GMLParser;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceParser

public class FileSourceGML extends FileSourceParser
{

    public FileSourceGML()
    {
    }

    public boolean nextStep()
        throws IOException
    {
        try
        {
            return ((GMLParser)parser).step();
        }
        catch(ParseException e)
        {
            throw new IOException(e);
        }
    }

    public ParserFactory getNewParserFactory()
    {
        return new ParserFactory() {

            public Parser newParser(Reader reader)
            {
                return new GMLParser(FileSourceGML.this, reader);
            }

            final FileSourceGML this$0;

            
            {
                this$0 = FileSourceGML.this;
                super();
            }
        }
;
    }
}
