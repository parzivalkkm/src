// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DocType.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.xml.Utility$;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml.dtd:
//            DocType$, ExternalID

public class DocType
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return DocType$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return DocType$.MODULE$.curried();
    }

    public String name()
    {
        return name;
    }

    public ExternalID extID()
    {
        return extID;
    }

    public Seq intSubset()
    {
        return intSubset;
    }

    public final String toString()
    {
        Predef$ predef$ = Predef$.MODULE$;
        return (new StringOps("<!DOCTYPE %s %s%s>")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            name(), extID().toString(), intString$1()
        }))));
    }

    public DocType copy(String name, ExternalID extID, Seq intSubset)
    {
        return new DocType(name, extID, intSubset);
    }

    public String copy$default$1()
    {
        return name();
    }

    public ExternalID copy$default$2()
    {
        return extID();
    }

    public Seq copy$default$3()
    {
        return intSubset();
    }

    public String productPrefix()
    {
        return "DocType";
    }

    public int productArity()
    {
        return 3;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 2: default 28
    //                   0 57
    //                   1 50
    //                   2 43;
           goto _L1 _L2 _L3 _L4
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L4:
        intSubset();
          goto _L5
_L3:
        extID();
          goto _L5
_L2:
        name();
_L5:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof DocType;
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
        if(x$1 instanceof DocType)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        DocType doctype;
        String s1;
        doctype = (DocType)x$1;
        s1 = name();
        s1;
        s1;
        s = doctype.name();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 135;
           goto _L8 _L7
_L8:
        ExternalID externalid;
        ExternalID externalid1 = extID();
        externalid1;
        externalid1;
        externalid = doctype.extID();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(externalid == null) goto _L11; else goto _L7
_L10:
        externalid;
        equals();
        JVM INSTR ifeq 135;
           goto _L11 _L7
_L11:
        Seq seq;
        Seq seq1 = intSubset();
        seq1;
        seq1;
        seq = doctype.intSubset();
        JVM INSTR ifnonnull 114;
           goto _L12 _L13
_L12:
        JVM INSTR pop ;
        if(seq == null) goto _L14; else goto _L7
_L13:
        seq;
        equals();
        JVM INSTR ifeq 135;
           goto _L14 _L7
_L14:
        if(!doctype.canEqual(this)) goto _L7; else goto _L15
_L15:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L16
_L4:
        false;
_L16:
        return;
    }

    private final String intString$1()
    {
        return intSubset().isEmpty() ? "" : intSubset().mkString("[", "", "]");
    }

    public DocType(String name, ExternalID extID, Seq intSubset)
    {
        this.name = name;
        this.extID = extID;
        this.intSubset = intSubset;
        super();
        scala.Product.class.$init$(this);
        if(Utility$.MODULE$.isName(name))
            return;
        else
            throw new IllegalArgumentException((new StringBuilder()).append(name).append(" must be an XML Name").toString());
    }

    private final String name;
    private final ExternalID extID;
    private final Seq intSubset;
}
