// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceBinding.scala

package scala.xml;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            Equality, NamespaceBinding$, Utility$, TopScope$

public class NamespaceBinding
    implements Equality, Product, Serializable
{

    public static Function1 tupled()
    {
        return NamespaceBinding$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return NamespaceBinding$.MODULE$.curried();
    }

    public boolean strict_$bang$eq(Equality other)
    {
        return Equality.class.strict_$bang$eq(this, other);
    }

    public int hashCode()
    {
        return Equality.class.hashCode(this);
    }

    public boolean equals(Object other)
    {
        return Equality.class.equals(this, other);
    }

    public final boolean xml_$eq$eq(Object other)
    {
        return Equality.class.xml_$eq$eq(this, other);
    }

    public final boolean xml_$bang$eq(Object other)
    {
        return Equality.class.xml_$bang$eq(this, other);
    }

    public String prefix()
    {
        return prefix;
    }

    public String uri()
    {
        return uri;
    }

    public NamespaceBinding parent()
    {
        return parent;
    }

    public String getURI(String _prefix)
    {
        String s = prefix();
        s;
        if(s != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(_prefix == null) goto _L4; else goto _L3
_L2:
        _prefix;
        equals();
        JVM INSTR ifeq 30;
           goto _L4 _L3
_L4:
        uri();
          goto _L5
_L3:
        parent().getURI(_prefix);
_L5:
        return;
    }

    public String getPrefix(String _uri)
    {
        _uri;
        String s = uri();
        if(_uri != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(s == null) goto _L4; else goto _L3
_L2:
        s;
        equals();
        JVM INSTR ifeq 32;
           goto _L4 _L3
_L4:
        prefix();
          goto _L5
_L3:
        parent().getPrefix(_uri);
_L5:
        return;
    }

    public String toString()
    {
        return Utility$.MODULE$.sbToString(new Serializable() {

            public final void apply(StringBuilder x$1)
            {
                $outer.buildString(x$1, TopScope$.MODULE$);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final NamespaceBinding $outer;

            public 
            {
                if(NamespaceBinding.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NamespaceBinding.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof NamespaceBinding)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public boolean strict_$eq$eq(Equality other)
    {
        String s;
        NamespaceBinding namespacebinding;
        String s2;
        if(!(other instanceof NamespaceBinding))
            break MISSING_BLOCK_LABEL_113;
        namespacebinding = (NamespaceBinding)other;
        s2 = prefix();
        s2;
        s2;
        s = namespacebinding.prefix();
        JVM INSTR ifnonnull 35;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_27;
_L2:
        break MISSING_BLOCK_LABEL_35;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_107;
        break MISSING_BLOCK_LABEL_42;
        s;
        equals();
        JVM INSTR ifeq 107;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_42;
_L4:
        break MISSING_BLOCK_LABEL_107;
        String s1;
        String s3 = uri();
        s3;
        s3;
        s1 = namespacebinding.uri();
        JVM INSTR ifnonnull 64;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_56;
_L6:
        break MISSING_BLOCK_LABEL_64;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_107;
        break MISSING_BLOCK_LABEL_71;
        s1;
        equals();
        JVM INSTR ifeq 107;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_71;
_L8:
        break MISSING_BLOCK_LABEL_107;
        NamespaceBinding namespacebinding1;
        NamespaceBinding namespacebinding2 = parent();
        namespacebinding2;
        namespacebinding2;
        namespacebinding1 = namespacebinding.parent();
        JVM INSTR ifnonnull 95;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_86;
_L10:
        break MISSING_BLOCK_LABEL_95;
        JVM INSTR pop ;
        if(namespacebinding1 != null)
            break MISSING_BLOCK_LABEL_107;
        break MISSING_BLOCK_LABEL_103;
        namespacebinding1;
        equals();
        JVM INSTR ifeq 107;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_103;
_L12:
        break MISSING_BLOCK_LABEL_107;
        flag = true;
        break MISSING_BLOCK_LABEL_116;
        boolean flag;
        flag = false;
        break MISSING_BLOCK_LABEL_116;
        flag = false;
        return flag;
    }

    public Seq basisForHashCode()
    {
        return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray(new Object[] {
            prefix(), uri(), parent()
        }));
    }

    public String buildString(NamespaceBinding stop)
    {
        return Utility$.MODULE$.sbToString(new Serializable(stop) {

            public final void apply(StringBuilder x$2)
            {
                $outer.buildString(x$2, stop$1);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final NamespaceBinding $outer;
            private final NamespaceBinding stop$1;

            public 
            {
                if(NamespaceBinding.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NamespaceBinding.this;
                    this.stop$1 = stop$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public void buildString(StringBuilder sb, NamespaceBinding stop)
    {
        if(this == stop)
        {
            return;
        } else
        {
            Predef$ predef$ = Predef$.MODULE$;
            String s = (new StringOps(" xmlns%s=\"%s\"")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                prefix() != null ? (new StringBuilder()).append(":").append(prefix()).toString() : "", uri() != null ? uri() : ""
            }))));
            parent().buildString(sb.append(s), stop);
            return;
        }
    }

    public NamespaceBinding copy(String prefix, String uri, NamespaceBinding parent)
    {
        return new NamespaceBinding(prefix, uri, parent);
    }

    public String copy$default$1()
    {
        return prefix();
    }

    public String copy$default$2()
    {
        return uri();
    }

    public NamespaceBinding copy$default$3()
    {
        return parent();
    }

    public String productPrefix()
    {
        return "NamespaceBinding";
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
        parent();
          goto _L5
_L3:
        uri();
          goto _L5
_L2:
        prefix();
_L5:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public NamespaceBinding(String prefix, String uri, NamespaceBinding parent)
    {
        this.prefix = prefix;
        this.uri = uri;
        this.parent = parent;
        super();
        Equality.class.$init$(this);
        scala.Product.class.$init$(this);
        prefix;
        if(prefix != null)
            break MISSING_BLOCK_LABEL_41;
        JVM INSTR pop ;
        if("" != null)
            break MISSING_BLOCK_LABEL_59;
        break MISSING_BLOCK_LABEL_49;
        "";
        equals();
        JVM INSTR ifeq 59;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_49;
_L2:
        break MISSING_BLOCK_LABEL_59;
        throw new IllegalArgumentException("zero length prefix not allowed");
    }

    public static final long serialVersionUID = 0xdd0bfa79cb6273bbL;
    private final String prefix;
    private final String uri;
    private final NamespaceBinding parent;
}
