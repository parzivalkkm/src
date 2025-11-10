// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple6.scala

package scala;

import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product6, Serializable

public class Tuple6
    implements Product6, Serializable
{

    public int productArity()
    {
        return Product6.class.productArity(this);
    }

    public Object productElement(int n)
        throws IndexOutOfBoundsException
    {
        return Product6.class.productElement(this, n);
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

    public Object _6()
    {
        return _6;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(_1()).append(",").append(_2()).append(",").append(_3()).append(",").append(_4()).append(",").append(_5()).append(",").append(_6()).append(")").toString();
    }

    public Tuple6 copy(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6)
    {
        return new Tuple6(_1, _2, _3, _4, _5, _6);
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

    public Object copy$default$6()
    {
        return _6();
    }

    public String productPrefix()
    {
        return "Tuple6";
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Tuple6;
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
        if(x$1 instanceof Tuple6)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Tuple6 tuple6;
        Object obj12;
        tuple6 = (Tuple6)x$1;
        obj12 = _1();
        obj1 = tuple6._1();
        obj = obj12;
        if(obj12 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
        Object obj2;
        Object obj3;
        Object obj13;
        obj13 = _2();
        obj3 = tuple6._2();
        obj2 = obj13;
        if(obj13 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) goto _L6; else goto _L7
_L7:
        Object obj4;
        Object obj5;
        Object obj14;
        obj14 = _3();
        obj5 = tuple6._3();
        obj4 = obj14;
        if(obj14 != obj5 ? obj4 != null ? (obj4 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj4, obj5) : (obj4 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj4, obj5) : !obj4.equals(obj5) : true : false) goto _L6; else goto _L8
_L8:
        Object obj6;
        Object obj7;
        Object obj15;
        obj15 = _4();
        obj7 = tuple6._4();
        obj6 = obj15;
        if(obj15 != obj7 ? obj6 != null ? (obj6 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj6, obj7) : (obj6 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj6, obj7) : !obj6.equals(obj7) : true : false) goto _L6; else goto _L9
_L9:
        Object obj8;
        Object obj9;
        Object obj16;
        obj16 = _5();
        obj9 = tuple6._5();
        obj8 = obj16;
        if(obj16 != obj9 ? obj8 != null ? (obj8 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj8, obj9) : (obj8 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj8, obj9) : !obj8.equals(obj9) : true : false) goto _L6; else goto _L10
_L10:
        Object obj10;
        Object obj11;
        Object obj17;
        obj17 = _6();
        obj11 = tuple6._6();
        obj10 = obj17;
        if((obj17 != obj11 ? obj10 != null ? (obj10 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj10, obj11) : (obj10 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj10, obj11) : !obj10.equals(obj11) : true : false) || !tuple6.canEqual(this)) goto _L6; else goto _L11
_L11:
        if(true) goto _L2; else goto _L4
_L6:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L12
_L4:
        false;
_L12:
        return;
    }

    public Tuple6(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6)
    {
        this._1 = _1;
        this._2 = _2;
        this._3 = _3;
        this._4 = _4;
        this._5 = _5;
        this._6 = _6;
        super();
        Product.class.$init$(this);
        Product6.class.$init$(this);
    }

    private final Object _1;
    private final Object _2;
    private final Object _3;
    private final Object _4;
    private final Object _5;
    private final Object _6;
}
