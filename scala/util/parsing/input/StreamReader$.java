// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StreamReader.scala

package scala.util.parsing.input;

import java.io.Reader;
import scala.collection.immutable.PagedSeq;
import scala.collection.immutable.PagedSeq$;

// Referenced classes of package scala.util.parsing.input:
//            StreamReader, Position

public final class StreamReader$
{

    public final char EofCh()
    {
        return '\032';
    }

    public StreamReader apply(Reader in)
    {
        return new StreamReader(PagedSeq$.MODULE$.fromReader(in), 0, 1);
    }

    private StreamReader$()
    {
    }

    public static final StreamReader$ MODULE$ = this;
    private final char EofCh;

    static 
    {
        new StreamReader$();
    }

    // Unreferenced inner class scala/util/parsing/input/StreamReader$$anon$1

/* anonymous class */
    public class anon._cls1
        implements Position
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    Position.class.$init$(this);
                    return;
                }
            }
    }

}
