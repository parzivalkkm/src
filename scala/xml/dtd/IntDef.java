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
//            EntityDef, IntDef$

public class IntDef extends EntityDef
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return IntDef$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return IntDef$.MODULE$.compose(function1);
    }

    public String value()
    {
        return value;
    }

    private void validateValue()
    {
        String tmp = value();
        for(int ix = tmp.indexOf('%'); ix != -1;)
        {
            int iz = tmp.indexOf(';', ix);
            if(iz == -1 && iz == ix + 1)
                throw new IllegalArgumentException("no % allowed in entity value, except for parameter-entity-references");
            String n = tmp.substring(ix, iz);
            if(Utility$.MODULE$.isName(n))
                ix = (tmp = tmp.substring(iz + 1, tmp.length())).indexOf('%');
            else
                throw new IllegalArgumentException((new StringBuilder()).append("internal entity def: \"").append(n).append("\" must be an XML Name").toString());
        }

    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return Utility$.MODULE$.appendQuoted(value(), sb);
    }

    public IntDef copy(String value)
    {
        return new IntDef(value);
    }

    public String copy$default$1()
    {
        return value();
    }

    public String productPrefix()
    {
        return "IntDef";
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
            return value();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof IntDef;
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
        if(x$1 instanceof IntDef)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        IntDef intdef;
        String s1;
        intdef = (IntDef)x$1;
        s1 = value();
        s1;
        s1;
        s = intdef.value();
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
        if(!intdef.canEqual(this)) goto _L7; else goto _L9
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

    public IntDef(String value)
    {
        this.value = value;
        super();
        scala.Product.class.$init$(this);
        validateValue();
    }

    private final String value;
}
