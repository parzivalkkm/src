// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple4.scala

package scala;

import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product4, Serializable

public class Tuple4
    implements Product4, Serializable
{

    public int productArity()
    {
        return Product4.class.productArity(this);
    }

    public Object productElement(int n)
        throws IndexOutOfBoundsException
    {
        return Product4.class.productElement(this, n);
    }

    public Object _1()
    {
        return _1;
    }

    public Object _2()
    {
        return _2;
    }

    public Object _3()
    {
        return _3;
    }

    public Object _4()
    {
        return _4;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(_1()).append(",").append(_2()).append(",").append(_3()).append(",").append(_4()).append(")").toString();
    }

    public Tuple4 copy(Object _1, Object _2, Object _3, Object _4)
    {
        return new Tuple4(_1, _2, _3, _4);
    }

    public Object copy$default$1()
    {
        return _1();
    }

    public Object copy$default$2()
    {
        return _2();
    }

    public Object copy$default$3()
    {
        return _3();
    }

    public Object copy$default$4()
    {
        return _4();
    }

    public String productPrefix()
    {
        return "Tuple4";
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Tuple4;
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
        if(x$1 instanceof Tuple4)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Tuple4 tuple4;
        Object obj8;
        tuple4 = (Tuple4)x$1;
        obj8 = _1();
        obj1 = tuple4._1();
        obj = obj8;
        if(obj8 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
        Object obj2;
        Object obj3;
        Object obj9;
        obj9 = _2();
        obj3 = tuple4._2();
        obj2 = obj9;
        if(obj9 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) goto _L6; else goto _L7
_L7:
        Object obj4;
        Object obj5;
        Object obj10;
        obj10 = _3();
        obj5 = tuple4._3();
        obj4 = obj10;
        if(obj10 != obj5 ? obj4 != null ? (obj4 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj4, obj5) : (obj4 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj4, obj5) : !obj4.equals(obj5) : true : false) goto _L6; else goto _L8
_L8:
        Object obj6;
        Object obj7;
        Object obj11;
        obj11 = _4();
        obj7 = tuple4._4();
        obj6 = obj11;
        if((obj11 != obj7 ? obj6 != null ? (obj6 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj6, obj7) : (obj6 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj6, obj7) : !obj6.equals(obj7) : true : false) || !tuple4.canEqual(this)) goto _L6; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L6:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public Tuple4(Object _1, Object _2, Object _3, Object _4)
    {
        this._1 = _1;
        this._2 = _2;
        this._3 = _3;
        this._4 = _4;
        super();
        Product.class.$init$(this);
        Product4.class.$init$(this);
    }

    private final Object _1;
    private final Object _2;
    private final Object _3;
    private final Object _4;
}
