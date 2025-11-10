// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSequenceReader.scala

package scala.util.parsing.input;

import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.parsing.input:
//            Reader, CharSequenceReader$, OffsetPosition, Position

public class CharSequenceReader extends Reader
{

    public static char EofCh()
    {
        return CharSequenceReader$.MODULE$.EofCh();
    }

    public CharSequence source()
    {
        return source;
    }

    public int offset()
    {
        return offset;
    }

    public char first()
    {
        return offset() >= source().length() ? 26 : source().charAt(offset());
    }

    public CharSequenceReader rest()
    {
        return offset() >= source().length() ? this : new CharSequenceReader(source(), offset() + 1);
    }

    public Position pos()
    {
        return new OffsetPosition(source(), offset());
    }

    public boolean atEnd()
    {
        return offset() >= source().length();
    }

    public CharSequenceReader drop(int n)
    {
        return new CharSequenceReader(source(), offset() + n);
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

    public CharSequenceReader(CharSequence source, int offset)
    {
        this.source = source;
        this.offset = offset;
        super();
    }

    public CharSequenceReader(CharSequence source)
    {
        this(source, 0);
    }

    private final CharSequence source;
    private final int offset;
}
