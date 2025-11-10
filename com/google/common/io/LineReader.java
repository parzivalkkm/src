// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineReader.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.LinkedList;
import java.util.Queue;

// Referenced classes of package com.google.common.io:
//            CharStreams, LineBuffer

public final class LineReader
{

    public LineReader(Readable readable)
    {
        buf = cbuf.array();
        this.readable = (Readable)Preconditions.checkNotNull(readable);
        reader = (readable instanceof Reader) ? (Reader)readable : null;
    }

    public String readLine()
        throws IOException
    {
        do
        {
            if(lines.peek() != null)
                break;
            cbuf.clear();
            int read = reader == null ? readable.read(cbuf) : reader.read(buf, 0, buf.length);
            if(read == -1)
            {
                lineBuf.finish();
                break;
            }
            lineBuf.add(buf, 0, read);
        } while(true);
        return (String)lines.poll();
    }

    private final Readable readable;
    private final Reader reader;
    private final CharBuffer cbuf = CharStreams.createBuffer();
    private final char buf[];
    private final Queue lines = new LinkedList();
    private final LineBuffer lineBuf = new LineBuffer() {

        protected void handleLine(String line, String end)
        {
            lines.add(line);
        }

        final LineReader this$0;

            
            {
                this.this$0 = LineReader.this;
                super();
            }
    }
;

}
