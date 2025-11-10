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
import scala.xml.Utility$;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml.dtd:
//            MarkupDecl, PEReference$

public class PEReference extends MarkupDecl
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return PEReference$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return PEReference$.MODULE$.compose(function1);
    }

    public String ent()
    {
        return ent;
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append('%').append(ent()).append(';');
    }

    public PEReference copy(String ent)
    {
        return new PEReference(ent);
    }

    public String copy$default$1()
    {
        return ent();
    }

    public String productPrefix()
    {
        return "PEReference";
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
            return ent();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof PEReference;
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
        if(x$1 instanceof PEReference)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        PEReference pereference;
        String s1;
        pereference = (PEReference)x$1;
        s1 = ent();
        s1;
        s1;
        s = pereference.ent();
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
        if(!pereference.canEqual(this)) goto _L7; else goto _L9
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

    public PEReference(String ent)
    {
        this.ent = ent;
        super();
        scala.Product.class.$init$(this);
        if(Utility$.MODULE$.isName(ent))
            return;
        else
            throw new IllegalArgumentException("ent must be an XML Name");
    }

    private final String ent;
}
