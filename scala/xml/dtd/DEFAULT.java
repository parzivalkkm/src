// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.xml.Utility$;

// Referenced classes of package scala.xml.dtd:
//            DefaultDecl, DEFAULT$

public class DEFAULT extends DefaultDecl
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return DEFAULT$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return DEFAULT$.MODULE$.curried();
    }

    public boolean fixed()
    {
        return fixed;
    }

    public String attValue()
    {
        return attValue;
    }

    public String toString()
    {
        return Utility$.MODULE$.sbToString(new Serializable() {

            public final void apply(StringBuilder sb)
            {
                $outer.buildString(sb);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final DEFAULT $outer;

            public 
            {
                if(DEFAULT.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DEFAULT.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        Object _tmp = fixed() ? sb.append("#FIXED ") : BoxedUnit.UNIT;
        return Utility$.MODULE$.appendEscapedQuoted(attValue(), sb);
    }

    public DEFAULT copy(boolean fixed, String attValue)
    {
        return new DEFAULT(fixed, attValue);
    }

    public boolean copy$default$1()
    {
        return fixed();
    }

    public String copy$default$2()
    {
        return attValue();
    }

    public String productPrefix()
    {
        return "DEFAULT";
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
        attValue();
          goto _L4
_L2:
        BoxesRunTime.boxToBoolean(fixed());
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof DEFAULT;
    }

    public int hashCode()
    {
        return Statics.finalizeHash(Statics.mix(Statics.mix(0xcafebabe, fixed() ? 1231 : 1237), Statics.anyHash(attValue())), 2);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof DEFAULT)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        DEFAULT default1 = (DEFAULT)x$1;
        if(fixed() != default1.fixed()) goto _L6; else goto _L5
_L5:
        String s;
        String s1 = attValue();
        s1;
        s1;
        s = default1.attValue();
        JVM INSTR ifnonnull 63;
           goto _L7 _L8
_L7:
        JVM INSTR pop ;
        if(s == null) goto _L9; else goto _L6
_L8:
        s;
        equals();
        JVM INSTR ifeq 83;
           goto _L9 _L6
_L9:
        if(!default1.canEqual(this)) goto _L6; else goto _L10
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

    public DEFAULT(boolean fixed, String attValue)
    {
        this.fixed = fixed;
        this.attValue = attValue;
        super();
        scala.Product.class.$init$(this);
    }

    private final boolean fixed;
    private final String attValue;
}
