// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringContext.scala

package scala;

import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product, Serializable, StringContext$, Function1, 
//            Predef$

public class StringContext
    implements Product, Serializable
{
    public static class InvalidEscapeException extends IllegalArgumentException
    {

        public InvalidEscapeException(String str, int idx)
        {
            super((new StringBuilder()).append("invalid escape character at index ").append(BoxesRunTime.boxToInteger(idx)).append(" in \"").append(str).append("\"").toString());
        }
    }


    public static String treatEscapes(String s1)
    {
        return StringContext$.MODULE$.treatEscapes(s1);
    }

    public Seq parts()
    {
        return parts;
    }

    public void checkLengths(Seq args)
    {
        if(parts().length() != args.length() + 1)
            throw new IllegalArgumentException("wrong number of arguments for interpolated string");
        else
            return;
    }

    public String s(Seq args)
    {
        return standardInterpolator(new Serializable() {

            public final String apply(String str)
            {
                return StringContext$.MODULE$.treatEscapes(str);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((String)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, args);
    }

    public String raw(Seq args)
    {
        return standardInterpolator(new Serializable() {

            public final String apply(String x)
            {
                return (String)Predef$.MODULE$.identity(x);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((String)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, args);
    }

    public String standardInterpolator(Function1 process, Seq args)
    {
        checkLengths(args);
        Iterator pi = parts().iterator();
        Iterator ai = args.iterator();
        StringBuilder bldr = new StringBuilder((String)process.apply(pi.next()));
        for(; ai.hasNext(); bldr.append((String)process.apply(pi.next())))
            bldr.append(ai.next());

        return bldr.toString();
    }

    public String productPrefix()
    {
        return "StringContext";
    }

    public int productArity()
    {
        return 1;
    }

    public Object productElement(int x$1)
    {
        switch(x$1)
        {
        default:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

        case 0: // '\0'
            return parts();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof StringContext;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public String toString()
    {
        return ScalaRunTime$.MODULE$._toString(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof StringContext)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Seq seq;
        StringContext stringcontext;
        Seq seq1;
        stringcontext = (StringContext)x$1;
        seq1 = parts();
        seq1;
        seq1;
        seq = stringcontext.parts();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(seq == null) goto _L8; else goto _L7
_L6:
        seq;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!stringcontext.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public StringContext(Seq parts)
    {
        this.parts = parts;
        super();
        Product.class.$init$(this);
    }

    private final Seq parts;
}
