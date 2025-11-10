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
//            XMLEvent, EvProcInstr$

public class EvProcInstr
    implements XMLEvent, Product, Serializable
{

    public static Function1 tupled()
    {
        return EvProcInstr$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return EvProcInstr$.MODULE$.curried();
    }

    public String target()
    {
        return target;
    }

    public String text()
    {
        return text;
    }

    public EvProcInstr copy(String target, String text)
    {
        return new EvProcInstr(target, text);
    }

    public String copy$default$1()
    {
        return target();
    }

    public String copy$default$2()
    {
        return text();
    }

    public String productPrefix()
    {
        return "EvProcInstr";
    }

    public int productArity()
    {
        return 2;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 1: default 24
    //                   0 46
    //                   1 39;
           goto _L1 _L2 _L3
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
        text();
          goto _L4
_L2:
        target();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof EvProcInstr;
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
        if(x$1 instanceof EvProcInstr)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        EvProcInstr evprocinstr;
        String s2;
        evprocinstr = (EvProcInstr)x$1;
        s2 = target();
        s2;
        s2;
        s = evprocinstr.target();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 103;
           goto _L8 _L7
_L8:
        String s1;
        String s3 = text();
        s3;
        s3;
        s1 = evprocinstr.text();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(s1 == null) goto _L11; else goto _L7
_L10:
        s1;
        equals();
        JVM INSTR ifeq 103;
           goto _L11 _L7
_L11:
        if(!evprocinstr.canEqual(this)) goto _L7; else goto _L12
_L12:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L13
_L4:
        false;
_L13:
        return;
    }

    public EvProcInstr(String target, String text)
    {
        this.target = target;
        this.text = text;
        super();
        scala.Product.class.$init$(this);
    }

    private final String target;
    private final String text;
}
