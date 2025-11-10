// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Either.scala

package scala.util;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util:
//            Either

public final class Right extends Either
    implements Product, Serializable
{

    public Object b()
    {
        return b;
    }

    public boolean isLeft()
    {
        return false;
    }

    public boolean isRight()
    {
        return true;
    }

    public Right copy(Object b)
    {
        return new Right(b);
    }

    public Object copy$default$1()
    {
        return b();
    }

    public String productPrefix()
    {
        return "Right";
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
            return b();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Right;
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
        if(x$1 instanceof Right)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Object obj2;
        Right right = (Right)x$1;
        obj2 = b();
        obj1 = right.b();
        obj = obj2;
        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L4; else goto _L2
_L2:
        true;
          goto _L5
_L4:
        false;
_L5:
        return;
    }

    public Right(Object b)
    {
        this.b = b;
        super();
        scala.Product.class.$init$(this);
    }

    private final Object b;
}
