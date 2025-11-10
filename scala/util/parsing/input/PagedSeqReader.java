// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PagedSeqReader.scala

package scala.util.parsing.input;

import scala.Predef$;
import scala.collection.immutable.PagedSeq;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.parsing.input:
//            Reader, PagedSeqReader$, OffsetPosition, Position

public class PagedSeqReader extends Reader
{

    public static char EofCh()
    {
        return PagedSeqReader$.MODULE$.EofCh();
    }

    private CharSequence source$lzycompute()
    {
        PagedSeqReader pagedseqreader = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            source = Predef$.MODULE$.seqToCharSequence(seq);
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return source;
        pagedseqreader;
        JVM INSTR monitorexit ;
        throw ;
    }

    public int offset()
    {
        return offset;
    }

    public CharSequence source()
    {
        return bitmap$0 ? source : source$lzycompute();
    }

    public char first()
    {
        return seq.isDefinedAt(offset()) ? BoxesRunTime.unboxToChar(seq.apply(offset())) : 26;
    }

    public PagedSeqReader rest()
    {
        return seq.isDefinedAt(offset()) ? new PagedSeqReader(seq, offset() + 1) : this;
    }

    public Position pos()
    {
        return new OffsetPosition(source(), offset());
    }

    public boolean atEnd()
    {
        return !seq.isDefinedAt(offset());
    }

    public PagedSeqReader drop(int n)
    {
        return new PagedSeqReader(seq, offset() + n);
    }

    public volatile Reader drop(int n)
    {
        return drop(n);
    }

    public volatile Reader rest()
    {
        return rest();
    }

    public volatile Object first()
    {
        return BoxesRunTime.boxToCharacter(first());
    }

    public PagedSeqReader(PagedSeq seq, int offset)
    {
        this.seq = seq;
        this.offset = offset;
        super();
    }

    public PagedSeqReader(PagedSeq seq)
    {
        this(seq, 0);
    }

    private final PagedSeq seq;
    private final int offset;
    private CharSequence source;
    private volatile boolean bitmap$0;
}
