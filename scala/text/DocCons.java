// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.text:
//            Document, DocCons$

public class DocCons extends Document
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return DocCons$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return DocCons$.MODULE$.curried();
    }

    public Document hd()
    {
        return hd;
    }

    public Document tl()
    {
        return tl;
    }

    public DocCons copy(Document hd, Document tl)
    {
        return new DocCons(hd, tl);
    }

    public Document copy$default$1()
    {
        return hd();
    }

    public Document copy$default$2()
    {
        return tl();
    }

    public String productPrefix()
    {
        return "DocCons";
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
        tl();
          goto _L4
_L2:
        hd();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof DocCons;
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
        if(x$1 instanceof DocCons)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Document document;
        DocCons doccons;
        Document document2;
        doccons = (DocCons)x$1;
        document2 = hd();
        document2;
        document2;
        document = doccons.hd();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(document == null) goto _L8; else goto _L7
_L6:
        document;
        equals();
        JVM INSTR ifeq 103;
           goto _L8 _L7
_L8:
        Document document1;
        Document document3 = tl();
        document3;
        document3;
        document1 = doccons.tl();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(document1 == null) goto _L11; else goto _L7
_L10:
        document1;
        equals();
        JVM INSTR ifeq 103;
           goto _L11 _L7
_L11:
        if(!doccons.canEqual(this)) goto _L7; else goto _L12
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

    public DocCons(Document hd, Document tl)
    {
        this.hd = hd;
        this.tl = tl;
        super();
        scala.Product.class.$init$(this);
    }

    private final Document hd;
    private final Document tl;
}
