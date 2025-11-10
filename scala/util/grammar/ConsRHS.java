// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HedgeRHS.scala

package scala.util.grammar;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.*;

// Referenced classes of package scala.util.grammar:
//            HedgeRHS, ConsRHS$

/**
 * @deprecated Class ConsRHS is deprecated
 */

public class ConsRHS extends HedgeRHS
    implements Product, Serializable
{

    public static Function1 tupled()
    {
        return ConsRHS$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return ConsRHS$.MODULE$.curried();
    }

    public int tnt()
    {
        return tnt;
    }

    public int hnt()
    {
        return hnt;
    }

    public ConsRHS copy(int tnt, int hnt)
    {
        return new ConsRHS(tnt, hnt);
    }

    public int copy$default$1()
    {
        return tnt();
    }

    public int copy$default$2()
    {
        return hnt();
    }

    public String productPrefix()
    {
        return "ConsRHS";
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
        BoxesRunTime.boxToInteger(tnt());
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof ConsRHS;
    }

    public int hashCode()
    {
        return Statics.finalizeHash(Statics.mix(Statics.mix(0xcafebabe, tnt()), hnt()), 2);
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
        if(x$1 instanceof ConsRHS)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        ConsRHS consrhs = (ConsRHS)x$1;
        if(tnt() != consrhs.tnt() || hnt() != consrhs.hnt() || !consrhs.canEqual(this)) goto _L4; else goto _L2
_L2:
        true;
          goto _L5
_L4:
        false;
_L5:
        return;
    }

    public ConsRHS(int tnt, int hnt)
    {
        this.tnt = tnt;
        this.hnt = hnt;
        super();
        scala.Product.class.$init$(this);
    }

    private final int tnt;
    private final int hnt;
}
