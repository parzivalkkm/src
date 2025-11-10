// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEvent.scala

package scala.xml.pull;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml.pull:
//            XMLEvent, EvComment$

public class EvComment
    implements XMLEvent, Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return EvComment$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return EvComment$.MODULE$.compose(function1);
    }

    public String text()
    {
        return text;
    }

    public EvComment copy(String text)
    {
        return new EvComment(text);
    }

    public String copy$default$1()
    {
        return text();
    }

    public String productPrefix()
    {
        return "EvComment";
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
            return text();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof EvComment;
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
        if(x$1 instanceof EvComment)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        EvComment evcomment;
        String s1;
        evcomment = (EvComment)x$1;
        s1 = text();
        s1;
        s1;
        s = evcomment.text();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!evcomment.canEqual(this)) goto _L7; else goto _L9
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

    public EvComment(String text)
    {
        this.text = text;
        super();
        scala.Product.class.$init$(this);
    }

    private final String text;
}
