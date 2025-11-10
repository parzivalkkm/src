// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.*;

// Referenced classes of package scala.text:
//            Document, DocNest$

public class DocNest extends Document
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return DocNest$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return DocNest$.MODULE$.curried();
    }

    public int indent()
    {
        return indent;
    }

    public Document doc()
    {
        return doc;
    }

    public DocNest copy(int indent, Document doc)
    {
        return new DocNest(indent, doc);
    }

    public int copy$default$1()
    {
        return indent();
    }

    public Document copy$default$2()
    {
        return doc();
    }

    public String productPrefix()
    {
        return "DocNest";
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
        doc();
          goto _L4
_L2:
        BoxesRunTime.boxToInteger(indent());
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof DocNest;
    }

    public int hashCode()
    {
        return Statics.finalizeHash(Statics.mix(Statics.mix(0xcafebabe, indent()), Statics.anyHash(doc())), 2);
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
        if(x$1 instanceof DocNest)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        DocNest docnest = (DocNest)x$1;
        if(indent() != docnest.indent()) goto _L6; else goto _L5
_L5:
        Document document;
        Document document1 = doc();
        document1;
        document1;
        document = docnest.doc();
        JVM INSTR ifnonnull 63;
           goto _L7 _L8
_L7:
        JVM INSTR pop ;
        if(document == null) goto _L9; else goto _L6
_L8:
        document;
        equals();
        JVM INSTR ifeq 83;
           goto _L9 _L6
_L9:
        if(!docnest.canEqual(this)) goto _L6; else goto _L10
_L10:
        if(true) goto _L2; else goto _L4
_L6:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L11
_L4:
        false;
_L11:
        return;
    }

    public DocNest(int indent, Document doc)
    {
        this.indent = indent;
        this.doc = doc;
        super();
        scala.Product.class.$init$(this);
    }

    private final int indent;
    private final Document doc;
}
