// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEvent.scala

package scala.xml.pull;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.xml.MetaData;
import scala.xml.NamespaceBinding;

// Referenced classes of package scala.xml.pull:
//            XMLEvent, EvElemStart$

public class EvElemStart
    implements XMLEvent, Product, Serializable
{

    public static Function1 tupled()
    {
        return EvElemStart$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return EvElemStart$.MODULE$.curried();
    }

    public String pre()
    {
        return pre;
    }

    public String label()
    {
        return label;
    }

    public MetaData attrs()
    {
        return attrs;
    }

    public NamespaceBinding scope()
    {
        return scope;
    }

    public EvElemStart copy(String pre, String label, MetaData attrs, NamespaceBinding scope)
    {
        return new EvElemStart(pre, label, attrs, scope);
    }

    public String copy$default$1()
    {
        return pre();
    }

    public String copy$default$2()
    {
        return label();
    }

    public MetaData copy$default$3()
    {
        return attrs();
    }

    public NamespaceBinding copy$default$4()
    {
        return scope();
    }

    public String productPrefix()
    {
        return "EvElemStart";
    }

    public int productArity()
    {
        return 4;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 3: default 32
    //                   0 68
    //                   1 61
    //                   2 54
    //                   3 47;
           goto _L1 _L2 _L3 _L4 _L5
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L5:
        scope();
          goto _L6
_L4:
        attrs();
          goto _L6
_L3:
        label();
          goto _L6
_L2:
        pre();
_L6:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof EvElemStart;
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
        if(x$1 instanceof EvElemStart)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        EvElemStart evelemstart;
        String s2;
        evelemstart = (EvElemStart)x$1;
        s2 = pre();
        s2;
        s2;
        s = evelemstart.pre();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 167;
           goto _L8 _L7
_L8:
        String s1;
        String s3 = label();
        s3;
        s3;
        s1 = evelemstart.label();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(s1 == null) goto _L11; else goto _L7
_L10:
        s1;
        equals();
        JVM INSTR ifeq 167;
           goto _L11 _L7
_L11:
        MetaData metadata;
        MetaData metadata1 = attrs();
        metadata1;
        metadata1;
        metadata = evelemstart.attrs();
        JVM INSTR ifnonnull 114;
           goto _L12 _L13
_L12:
        JVM INSTR pop ;
        if(metadata == null) goto _L14; else goto _L7
_L13:
        metadata;
        equals();
        JVM INSTR ifeq 167;
           goto _L14 _L7
_L14:
        NamespaceBinding namespacebinding;
        NamespaceBinding namespacebinding1 = scope();
        namespacebinding1;
        namespacebinding1;
        namespacebinding = evelemstart.scope();
        JVM INSTR ifnonnull 146;
           goto _L15 _L16
_L15:
        JVM INSTR pop ;
        if(namespacebinding == null) goto _L17; else goto _L7
_L16:
        namespacebinding;
        equals();
        JVM INSTR ifeq 167;
           goto _L17 _L7
_L17:
        if(!evelemstart.canEqual(this)) goto _L7; else goto _L18
_L18:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L19
_L4:
        false;
_L19:
        return;
    }

    public EvElemStart(String pre, String label, MetaData attrs, NamespaceBinding scope)
    {
        this.pre = pre;
        this.label = label;
        this.attrs = attrs;
        this.scope = scope;
        super();
        scala.Product.class.$init$(this);
    }

    private final String pre;
    private final String label;
    private final MetaData attrs;
    private final NamespaceBinding scope;
}
