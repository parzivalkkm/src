// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoPosition.scala

package scala.util.parsing.input;


// Referenced classes of package scala.util.parsing.input:
//            Position

public final class NoPosition$
    implements Position
{

    public boolean $less(Position that)
    {
        return Position.class.$less(this, that);
    }

    public int line()
    {
        return 0;
    }

    public int column()
    {
        return 0;
    }

    public String toString()
    {
        return "<undefined position>";
    }

    public String longString()
    {
        return toString();
    }

    public String lineContents()
    {
        return "";
    }

    private NoPosition$()
    {
        Position.class.$init$(this);
    }

    public static final NoPosition$ MODULE$ = this;

    static 
    {
        new NoPosition$();
    }
}
