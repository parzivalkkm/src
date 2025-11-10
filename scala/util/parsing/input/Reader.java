// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Reader.scala

package scala.util.parsing.input;


// Referenced classes of package scala.util.parsing.input:
//            Position

public abstract class Reader
{

    public CharSequence source()
    {
        throw new NoSuchMethodError("not a char sequence reader");
    }

    public int offset()
    {
        throw new NoSuchMethodError("not a char sequence reader");
    }

    public abstract Object first();

    public abstract Reader rest();

    public Reader drop(int n)
    {
        Reader r = this;
        for(int cnt = n; cnt > 0; cnt--)
            r = r.rest();

        return r;
    }

    public abstract Position pos();

    public abstract boolean atEnd();

    public Reader()
    {
    }
}
