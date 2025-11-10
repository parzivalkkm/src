// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StreamReader.scala

package scala.util.parsing.input;

import java.io.Reader;
import scala.collection.immutable.PagedSeq;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.parsing.input:
//            PagedSeqReader, StreamReader$, Position, Reader

public class StreamReader extends PagedSeqReader
{

    public static StreamReader apply(Reader reader)
    {
        return StreamReader$.MODULE$.apply(reader);
    }

    public static char EofCh()
    {
        return StreamReader$.MODULE$.EofCh();
    }

    public int scala$util$parsing$input$StreamReader$$super$offset()
    {
        return super.offset();
    }

    public StreamReader rest()
    {
        return super.offset() != scala$util$parsing$input$StreamReader$$seq.length() ? BoxesRunTime.unboxToChar(scala$util$parsing$input$StreamReader$$seq.apply(super.offset())) != '\n' ? new StreamReader(scala$util$parsing$input$StreamReader$$seq, super.offset() + 1, scala$util$parsing$input$StreamReader$$lnum) : new StreamReader(scala$util$parsing$input$StreamReader$$seq.slice(super.offset() + 1), 0, scala$util$parsing$input$StreamReader$$lnum + 1) : this;
    }

    public int scala$util$parsing$input$StreamReader$$nextEol()
    {
        int i;
        for(i = super.offset(); i < scala$util$parsing$input$StreamReader$$seq.length() && BoxesRunTime.unboxToChar(scala$util$parsing$input$StreamReader$$seq.apply(i)) != '\n' && BoxesRunTime.unboxToChar(scala$util$parsing$input$StreamReader$$seq.apply(i)) != '\032'; i++);
        return i;
    }

    public StreamReader drop(int n)
    {
        int eolPos = scala$util$parsing$input$StreamReader$$nextEol();
        return eolPos >= super.offset() + n || eolPos >= scala$util$parsing$input$StreamReader$$seq.length() ? new StreamReader(scala$util$parsing$input$StreamReader$$seq, super.offset() + n, scala$util$parsing$input$StreamReader$$lnum) : (new StreamReader(scala$util$parsing$input$StreamReader$$seq.slice(eolPos + 1), 0, scala$util$parsing$input$StreamReader$$lnum + 1)).drop((super.offset() + n) - (eolPos + 1));
    }

    public Position pos()
    {
        return new Position() {

            public String toString()
            {
                return Position.class.toString(this);
            }

            public String longString()
            {
                return Position.class.longString(this);
            }

            public boolean $less(Position that)
            {
                return Position.class.$less(this, that);
            }

            public int line()
            {
                return $outer.scala$util$parsing$input$StreamReader$$lnum;
            }

            public int column()
            {
                return $outer.scala$util$parsing$input$StreamReader$$super$offset() + 1;
            }

            public String lineContents()
            {
                return $outer.scala$util$parsing$input$StreamReader$$seq.slice(0, $outer.scala$util$parsing$input$StreamReader$$nextEol()).toString();
            }

            private final StreamReader $outer;

            public 
            {
                if(StreamReader.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StreamReader.this;
                    super();
                    Position.class.$init$(this);
                    return;
                }
            }
        }
;
    }

    public volatile scala.util.parsing.input.Reader drop(int n)
    {
        return drop(n);
    }

    public volatile PagedSeqReader drop(int n)
    {
        return drop(n);
    }

    public volatile scala.util.parsing.input.Reader rest()
    {
        return rest();
    }

    public volatile PagedSeqReader rest()
    {
        return rest();
    }

    public StreamReader(PagedSeq seq, int off, int lnum)
    {
        scala$util$parsing$input$StreamReader$$seq = seq;
        scala$util$parsing$input$StreamReader$$lnum = lnum;
        super(seq, off);
    }

    public final PagedSeq scala$util$parsing$input$StreamReader$$seq;
    public final int scala$util$parsing$input$StreamReader$$lnum;
}
