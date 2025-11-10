// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeRHS.scala

package scala.util.grammar;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.*;

// Referenced classes of package scala.util.grammar:
//            TreeRHS

/**
 * @deprecated Class LabelledRHS is deprecated
 */

public class LabelledRHS extends TreeRHS
    implements Product, Serializable
{

    public Object label()
    {
        return label;
    }

    public int hnt()
    {
        return hnt;
    }

    public LabelledRHS copy(Object label, int hnt)
    {
        return new LabelledRHS(label, hnt);
    }

    public Object copy$default$1()
    {
        return label();
    }

    public int copy$default$2()
    {
        return hnt();
    }

    public String productPrefix()
    {
        return "LabelledRHS";
    }

    public int productArity()
    {
        return 2;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 1: default 24
    //                   0 49
    //                   1 39;
           goto _L1 _L2 _L3
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
        BoxesRunTime.boxToInteger(hnt());
          goto _L4
_L2:
        label();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof LabelledRHS;
    }

    public int hashCode()
    {
        return Statics.finalizeHash(Statics.mix(Statics.mix(0xcafebabe, Statics.anyHash(label())), hnt()), 2);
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
        if(x$1 instanceof LabelledRHS)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        LabelledRHS labelledrhs;
        Object obj2;
        labelledrhs = (LabelledRHS)x$1;
        obj2 = label();
        obj1 = labelledrhs.label();
        obj = obj2;
        if((obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) || (hnt() != labelledrhs.hnt() || !labelledrhs.canEqual(this))) goto _L4; else goto _L2
_L2:
        true;
          goto _L5
_L4:
        false;
_L5:
        return;
    }

    public LabelledRHS(Object label, int hnt)
    {
        this.label = label;
        this.hnt = hnt;
        super();
        scala.Product.class.$init$(this);
    }

    private final Object label;
    private final int hnt;
}
