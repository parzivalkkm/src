// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharArrayReader.scala

package scala.util.parsing.input;

import scala.Predef$;

// Referenced classes of package scala.util.parsing.input:
//            CharSequenceReader, CharArrayReader$

public class CharArrayReader extends CharSequenceReader
{

    public static char EofCh()
    {
        return CharArrayReader$.MODULE$.EofCh();
    }

    public CharArrayReader(char chars[], int index)
    {
        super(Predef$.MODULE$.arrayToCharSequence(chars), index);
    }

    public CharArrayReader(char chars[])
    {
        this(chars, 0);
    }
}
