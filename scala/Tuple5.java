// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple5.scala

package scala;

import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product5, Serializable

public class Tuple5
    implements Product5, Serializable
{

    public int productArity()
    {
        return Product5.class.productArity(this);
    }

    public Object productElement(int n)
        throws IndexOutOfBoundsException
    {
        return Product5.class.productElement(this, n);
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

    public Object _5()
    {
        return _5;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(_1()).append(",").append(_2()).append(",").append(_3()).append(",").append(_4()).append(",").append(_5()).append(")").toString();
    }

    public Tuple5 copy(Object _1, Object _2, Object _3, Object _4, Object _5)
    {
        return new Tuple5(_1, _2, _3, _4, _5);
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

    public Object copy$default$5()
    {
        return _5();
    }

    public String productPrefix()
    {
        return "Tuple5";
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Tuple5;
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
        if(x$1 instanceof Tuple5)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Tuple5 tuple5;
        Object obj10;
        tuple5 = (Tuple5)x$1;
        obj10 = _1();
        obj1 = tuple5._1();
        obj = obj10;
        if(obj10 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
        Object obj2;
        Object obj3;
        Object obj11;
        obj11 = _2();
        obj3 = tuple5._2();
        obj2 = obj11;
        if(obj11 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) goto _L6; else goto _L7
_L7:
        Object obj4;
        Object obj5;
        Object obj12;
        obj12 = _3();
        obj5 = tuple5._3();
        obj4 = obj12;
        if(obj12 != obj5 ? obj4 != null ? (obj4 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj4, obj5) : (obj4 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj4, obj5) : !obj4.equals(obj5) : true : false) goto _L6; else goto _L8
_L8:
        Object obj6;
        Object obj7;
        Object obj13;
        obj13 = _4();
        obj7 = tuple5._4();
        obj6 = obj13;
        if(obj13 != obj7 ? obj6 != null ? (obj6 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj6, obj7) : (obj6 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj6, obj7) : !obj6.equals(obj7) : true : false) goto _L6; else goto _L9
_L9:
        Object obj8;
        Object obj9;
        Object obj14;
        obj14 = _5();
        obj9 = tuple5._5();
        obj8 = obj14;
        if((obj14 != obj9 ? obj8 != null ? (obj8 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj8, obj9) : (obj8 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj8, obj9) : !obj8.equals(obj9) : true : false) || !tuple5.canEqual(this)) goto _L6; else goto _L10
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

    public Tuple5(Object _1, Object _2, Object _3, Object _4, Object _5)
    {
        this._1 = _1;
        this._2 = _2;
        this._3 = _3;
        this._4 = _4;
        this._5 = _5;
        super();
        Product.class.$init$(this);
        Product5.class.$init$(this);
    }

    private final Object _1;
    private final Object _2;
    private final Object _3;
    private final Object _4;
    private final Object _5;
}
