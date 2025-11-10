// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml.dtd:
//            MarkupDecl, AttListDecl$

public class AttListDecl extends MarkupDecl
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return AttListDecl$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return AttListDecl$.MODULE$.curried();
    }

    public String name()
    {
        return name;
    }

    public List attrs()
    {
        return attrs;
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append("<!ATTLIST ").append(name()).append('\n').append(attrs().mkString("", "\n", ">"));
    }

    public AttListDecl copy(String name, List attrs)
    {
        return new AttListDecl(name, attrs);
    }

    public String copy$default$1()
    {
        return name();
    }

    public List copy$default$2()
    {
        return attrs();
    }

    public String productPrefix()
    {
        return "AttListDecl";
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
        attrs();
          goto _L4
_L2:
        name();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof AttListDecl;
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
        if(x$1 instanceof AttListDecl)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        AttListDecl attlistdecl;
        String s1;
        attlistdecl = (AttListDecl)x$1;
        s1 = name();
        s1;
        s1;
        s = attlistdecl.name();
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
        List list;
        List list1 = attrs();
        list1;
        list1;
        list = attlistdecl.attrs();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(list == null) goto _L11; else goto _L7
_L10:
        list;
        equals();
        JVM INSTR ifeq 103;
           goto _L11 _L7
_L11:
        if(!attlistdecl.canEqual(this)) goto _L7; else goto _L12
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

    public AttListDecl(String name, List attrs)
    {
        this.name = name;
        this.attrs = attrs;
        super();
        scala.Product.class.$init$(this);
    }

    private final String name;
    private final List attrs;
}
