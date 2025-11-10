// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextBuffer.scala

package scala.xml;

import scala.*;
import scala.collection.IndexedSeqOptimized;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml:
//            TextBuffer, Utility$

public final class TextBuffer$
{

    public TextBuffer fromString(String str)
    {
        return (new TextBuffer()).append(Predef$.MODULE$.wrapString(str));
    }

    private TextBuffer$()
    {
    }

    public static final TextBuffer$ MODULE$ = this;

    static 
    {
        new TextBuffer$();
    }

    // Unreferenced inner class scala/xml/TextBuffer$$anonfun$append$1

/* anonymous class */
    public class anonfun.append._cls1 extends AbstractFunction1
        implements Serializable
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
