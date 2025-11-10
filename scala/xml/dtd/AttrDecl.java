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
//            AttrDecl$, DefaultDecl

public class AttrDecl
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return AttrDecl$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return AttrDecl$.MODULE$.curried();
    }

    public String name()
    {
        return name;
    }

    public String tpe()
    {
        return tpe;
    }

    public DefaultDecl _mthdefault()
    {
        return _flddefault;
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
            private final AttrDecl $outer;

            public 
            {
                if(AttrDecl.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = AttrDecl.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        sb.append("  ").append(name()).append(' ').append(tpe()).append(' ');
        return _mthdefault().buildString(sb);
    }

    public AttrDecl copy(String name, String tpe, DefaultDecl default)
    {
        return new AttrDecl(name, tpe, default);
    }

    public String copy$default$1()
    {
        return name();
    }

    public String copy$default$2()
    {
        return tpe();
    }

    public DefaultDecl copy$default$3()
    {
        return _mthdefault();
    }

    public String productPrefix()
    {
        return "AttrDecl";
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
        _mthdefault();
          goto _L5
_L3:
        tpe();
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
        return x$1 instanceof AttrDecl;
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
        if(x$1 instanceof AttrDecl)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        AttrDecl attrdecl;
        String s2;
        attrdecl = (AttrDecl)x$1;
        s2 = name();
        s2;
        s2;
        s = attrdecl.name();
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
        String s1;
        String s3 = tpe();
        s3;
        s3;
        s1 = attrdecl.tpe();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(s1 == null) goto _L11; else goto _L7
_L10:
        s1;
        equals();
        JVM INSTR ifeq 135;
           goto _L11 _L7
_L11:
        DefaultDecl defaultdecl;
        DefaultDecl defaultdecl1 = _mthdefault();
        defaultdecl1;
        defaultdecl1;
        defaultdecl = attrdecl._mthdefault();
        JVM INSTR ifnonnull 114;
           goto _L12 _L13
_L12:
        JVM INSTR pop ;
        if(defaultdecl == null) goto _L14; else goto _L7
_L13:
        defaultdecl;
        equals();
        JVM INSTR ifeq 135;
           goto _L14 _L7
_L14:
        if(!attrdecl.canEqual(this)) goto _L7; else goto _L15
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

    public AttrDecl(String name, String tpe, DefaultDecl default)
    {
        this.name = name;
        this.tpe = tpe;
        _flddefault = default;
        super();
        scala.Product.class.$init$(this);
    }

    private final String name;
    private final String tpe;
    private final DefaultDecl _flddefault;
}
