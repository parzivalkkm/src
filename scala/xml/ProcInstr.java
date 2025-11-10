// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcInstr.scala

package scala.xml;

import scala.*;
import scala.collection.Iterator;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml:
//            SpecialNode, ProcInstr$, Utility$

public class ProcInstr extends SpecialNode
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return ProcInstr$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return ProcInstr$.MODULE$.curried();
    }

    public String target()
    {
        return target;
    }

    public String proctext()
    {
        return proctext;
    }

    public final boolean doCollectNamespaces()
    {
        return false;
    }

    public final boolean doTransform()
    {
        return false;
    }

    public final String label()
    {
        return "#PI";
    }

    public String text()
    {
        return "";
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        sb;
        Predef$ predef$ = Predef$.MODULE$;
        new StringOps("<?%s%s?>");
        Predef$.MODULE$;
        Object aobj[] = new Object[2];
        aobj;
        aobj[0] = target();
        aobj;
        1;
        String s = proctext();
        s;
        if(s != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if("" == null) goto _L4; else goto _L3
_L2:
        "";
        equals();
        JVM INSTR ifeq 60;
           goto _L4 _L3
_L4:
        "";
          goto _L5
_L3:
        (new StringBuilder()).append(" ").append(proctext()).toString();
_L5:
        JVM INSTR aastore ;
        genericWrapArray();
        format();
        append();
        return;
    }

    public ProcInstr copy(String target, String proctext)
    {
        return new ProcInstr(target, proctext);
    }

    public String copy$default$1()
    {
        return target();
    }

    public String copy$default$2()
    {
        return proctext();
    }

    public String productPrefix()
    {
        return "ProcInstr";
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
        proctext();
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

    public ProcInstr(String target, String proctext)
    {
        String s;
        this.target = target;
        this.proctext = proctext;
        super();
        scala.Product.class.$init$(this);
        if(!Utility$.MODULE$.isName(target))
            break MISSING_BLOCK_LABEL_119;
        if(proctext.contains("?>"))
            throw new IllegalArgumentException((new StringBuilder()).append(proctext).append(" may not contain \"?>\"").toString());
        s = target.toLowerCase();
        s;
        if(s != null)
            break MISSING_BLOCK_LABEL_83;
        JVM INSTR pop ;
        if("xml" != null)
            break MISSING_BLOCK_LABEL_118;
        break MISSING_BLOCK_LABEL_91;
        "xml";
        equals();
        JVM INSTR ifeq 118;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_91;
_L2:
        break MISSING_BLOCK_LABEL_118;
        throw new IllegalArgumentException((new StringBuilder()).append(target).append(" is reserved").toString());
        return;
        throw new IllegalArgumentException((new StringBuilder()).append(target).append(" must be an XML Name").toString());
    }

    private final String target;
    private final String proctext;
}
