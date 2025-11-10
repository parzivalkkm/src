// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml.dtd:
//            EntityDecl, UnparsedEntityDecl$, ExternalID

public class UnparsedEntityDecl extends EntityDecl
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return UnparsedEntityDecl$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return UnparsedEntityDecl$.MODULE$.curried();
    }

    public String name()
    {
        return name;
    }

    public ExternalID extID()
    {
        return extID;
    }

    public String notation()
    {
        return notation;
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        sb.append("<!ENTITY ").append(name()).append(' ');
        return extID().buildString(sb).append(" NDATA ").append(notation()).append('>');
    }

    public UnparsedEntityDecl copy(String name, ExternalID extID, String notation)
    {
        return new UnparsedEntityDecl(name, extID, notation);
    }

    public String copy$default$1()
    {
        return name();
    }

    public ExternalID copy$default$2()
    {
        return extID();
    }

    public String copy$default$3()
    {
        return notation();
    }

    public String productPrefix()
    {
        return "UnparsedEntityDecl";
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
        notation();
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
        return x$1 instanceof UnparsedEntityDecl;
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
        if(x$1 instanceof UnparsedEntityDecl)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        UnparsedEntityDecl unparsedentitydecl;
        String s2;
        unparsedentitydecl = (UnparsedEntityDecl)x$1;
        s2 = name();
        s2;
        s2;
        s = unparsedentitydecl.name();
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
        externalid = unparsedentitydecl.extID();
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
        String s1;
        String s3 = notation();
        s3;
        s3;
        s1 = unparsedentitydecl.notation();
        JVM INSTR ifnonnull 114;
           goto _L12 _L13
_L12:
        JVM INSTR pop ;
        if(s1 == null) goto _L14; else goto _L7
_L13:
        s1;
        equals();
        JVM INSTR ifeq 135;
           goto _L14 _L7
_L14:
        if(!unparsedentitydecl.canEqual(this)) goto _L7; else goto _L15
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

    public UnparsedEntityDecl(String name, ExternalID extID, String notation)
    {
        this.name = name;
        this.extID = extID;
        this.notation = notation;
        super();
        scala.Product.class.$init$(this);
    }

    private final String name;
    private final ExternalID extID;
    private final String notation;
}
