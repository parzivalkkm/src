// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceDOT.java

package org.graphstream.stream.file;

import java.io.Reader;
import org.graphstream.stream.file.dot.DOTParser;
import org.graphstream.util.parser.Parser;
import org.graphstream.util.parser.ParserFactory;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceParser

public class FileSourceDOT extends FileSourceParser
{

    public FileSourceDOT()
    {
    }

    public ParserFactory getNewParserFactory()
    {
        return new ParserFactory() {

            public Parser newParser(Reader reader)
            {
                return new DOTParser(FileSourceDOT.this, reader);
            }

            final FileSourceDOT this$0;

            
            {
                this$0 = FileSourceDOT.this;
                super();
            }
        }
;
    }
}
