// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModel.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.util.regexp.Base;

// Referenced classes of package scala.xml.dtd:
//            DFAContentModel, MIXED$, ContentModel$

public class MIXED extends DFAContentModel
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return MIXED$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return MIXED$.MODULE$.compose(function1);
    }

    public scala.util.regexp.Base.RegExp r()
    {
        return r;
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        scala.util.regexp.Base.RegExp regexp = r();
        if(regexp instanceof scala.util.regexp.Base.Alt)
        {
            scala.util.regexp.Base.Alt alt = (scala.util.regexp.Base.Alt)regexp;
            scala.Some some = ContentModel$.MODULE$.Alt().unapplySeq(alt);
            if(!some.isEmpty())
            {
                scala.util.regexp.Base.Alt alt1 = ContentModel$.MODULE$.Alt().apply((Seq)((IterableLike)some.get()).drop(1));
                sb.append("(#PCDATA|");
                ContentModel$.MODULE$.buildString(alt1, sb);
                return sb.append(")*");
            }
        }
        throw new MatchError(regexp);
    }

    public MIXED copy(scala.util.regexp.Base.RegExp r)
    {
        return new MIXED(r);
    }

    public scala.util.regexp.Base.RegExp copy$default$1()
    {
        return r();
    }

    public String productPrefix()
    {
        return "MIXED";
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
            return r();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof MIXED;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof MIXED)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        scala.util.regexp.Base.RegExp regexp;
        MIXED mixed;
        scala.util.regexp.Base.RegExp regexp1;
        mixed = (MIXED)x$1;
        regexp1 = r();
        regexp1;
        regexp1;
        regexp = mixed.r();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(regexp == null) goto _L8; else goto _L7
_L6:
        regexp;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!mixed.canEqual(this)) goto _L7; else goto _L9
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

    public MIXED(scala.util.regexp.Base.RegExp r)
    {
        this.r = r;
        super();
        scala.Product.class.$init$(this);
    }

    private final scala.util.regexp.Base.RegExp r;
}
