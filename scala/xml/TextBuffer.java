// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextBuffer.scala

package scala.xml;

import scala.*;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml:
//            TextBuffer$, Text, Text$, Utility$

public class TextBuffer
{

    public static TextBuffer fromString(String s)
    {
        return TextBuffer$.MODULE$.fromString(s);
    }

    public StringBuilder sb()
    {
        return sb;
    }

    public TextBuffer append(Seq cs)
    {
        cs.foreach(new Serializable() {

            public final Object apply(char c)
            {
                return Utility$.MODULE$.isSpace(c) ? $outer.sb().isEmpty() || !Utility$.MODULE$.isSpace(BoxesRunTime.unboxToChar($outer.sb().last())) ? $outer.sb().append(' ') : BoxedUnit.UNIT : $outer.sb().append(c);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToChar(v1));
            }

            public static final long serialVersionUID = 0L;
            private final TextBuffer $outer;

            public 
            {
                if(TextBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TextBuffer.this;
                    super();
                    return;
                }
            }
        }
);
        return this;
    }

    public Seq toText()
    {
        String s = sb().toString().trim();
        "";
        if("" != null)
            break MISSING_BLOCK_LABEL_25;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_39;
        break MISSING_BLOCK_LABEL_32;
        s;
        equals();
        JVM INSTR ifeq 39;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_32;
_L2:
        break MISSING_BLOCK_LABEL_39;
        Object obj;
        obj = Nil$.MODULE$;
        break MISSING_BLOCK_LABEL_72;
        obj = (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Text[] {
            Text$.MODULE$.apply(s)
        })));
        return ((Seq) (obj));
    }

    public TextBuffer()
    {
    }

    private final StringBuilder sb = new StringBuilder();
}
