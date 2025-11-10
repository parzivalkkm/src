// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceTLP.java

package org.graphstream.stream.file;

import java.io.Reader;
import org.graphstream.stream.file.tlp.TLPParser;
import org.graphstream.util.parser.Parser;
import org.graphstream.util.parser.ParserFactory;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceParser

public class FileSourceTLP extends FileSourceParser
{

    public FileSourceTLP()
    {
    }

    public ParserFactory getNewParserFactory()
    {
        return new ParserFactory() {

            public Parser newParser(Reader reader)
            {
                return new TLPParser(FileSourceTLP.this, reader);
            }

            final FileSourceTLP this$0;

            
            {
                this$0 = FileSourceTLP.this;
                super();
            }
        }
;
    }
}
