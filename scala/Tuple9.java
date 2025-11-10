// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple9.scala

package scala;

import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product9, Serializable

public class Tuple9
    implements Product9, Serializable
{

    public int productArity()
    {
        return Product9.class.productArity(this);
    }

    public Object productElement(int n)
        throws IndexOutOfBoundsException
    {
        return Product9.class.productElement(this, n);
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

    public Object _7()
    {
        return _7;
    }

    public Object _8()
    {
        return _8;
    }

    public Object _9()
    {
        return _9;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(_1()).append(",").append(_2()).append(",").append(_3()).append(",").append(_4()).append(",").append(_5()).append(",").append(_6()).append(",").append(_7()).append(",").append(_8()).append(",").append(_9()).append(")").toString();
    }

    public Tuple9 copy(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9)
    {
        return new Tuple9(_1, _2, _3, _4, _5, _6, _7, _8, _9);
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

    public Object copy$default$7()
    {
        return _7();
    }

    public Object copy$default$8()
    {
        return _8();
    }

    public Object copy$default$9()
    {
        return _9();
    }

    public String productPrefix()
    {
        return "Tuple9";
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Tuple9;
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
        if(x$1 instanceof Tuple9)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Tuple9 tuple9;
        Object obj18;
        tuple9 = (Tuple9)x$1;
        obj18 = _1();
        obj1 = tuple9._1();
        obj = obj18;
        if(obj18 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
        Object obj2;
        Object obj3;
        Object obj19;
        obj19 = _2();
        obj3 = tuple9._2();
        obj2 = obj19;
        if(obj19 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) goto _L6; else goto _L7
_L7:
        Object obj4;
        Object obj5;
        Object obj20;
        obj20 = _3();
        obj5 = tuple9._3();
        obj4 = obj20;
        if(obj20 != obj5 ? obj4 != null ? (obj4 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj4, obj5) : (obj4 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj4, obj5) : !obj4.equals(obj5) : true : false) goto _L6; else goto _L8
_L8:
        Object obj6;
        Object obj7;
        Object obj21;
        obj21 = _4();
        obj7 = tuple9._4();
        obj6 = obj21;
        if(obj21 != obj7 ? obj6 != null ? (obj6 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj6, obj7) : (obj6 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj6, obj7) : !obj6.equals(obj7) : true : false) goto _L6; else goto _L9
_L9:
        Object obj8;
        Object obj9;
        Object obj22;
        obj22 = _5();
        obj9 = tuple9._5();
        obj8 = obj22;
        if(obj22 != obj9 ? obj8 != null ? (obj8 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj8, obj9) : (obj8 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj8, obj9) : !obj8.equals(obj9) : true : false) goto _L6; else goto _L10
_L10:
        Object obj10;
        Object obj11;
        Object obj23;
        obj23 = _6();
        obj11 = tuple9._6();
        obj10 = obj23;
        if(obj23 != obj11 ? obj10 != null ? (obj10 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj10, obj11) : (obj10 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj10, obj11) : !obj10.equals(obj11) : true : false) goto _L6; else goto _L11
_L11:
        Object obj12;
        Object obj13;
        Object obj24;
        obj24 = _7();
        obj13 = tuple9._7();
        obj12 = obj24;
        if(obj24 != obj13 ? obj12 != null ? (obj12 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj12, obj13) : (obj12 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj12, obj13) : !obj12.equals(obj13) : true : false) goto _L6; else goto _L12
_L12:
        Object obj14;
        Object obj15;
        Object obj25;
        obj25 = _8();
        obj15 = tuple9._8();
        obj14 = obj25;
        if(obj25 != obj15 ? obj14 != null ? (obj14 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj14, obj15) : (obj14 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj14, obj15) : !obj14.equals(obj15) : true : false) goto _L6; else goto _L13
_L13:
        Object obj16;
        Object obj17;
        Object obj26;
        obj26 = _9();
        obj17 = tuple9._9();
        obj16 = obj26;
        if((obj26 != obj17 ? obj16 != null ? (obj16 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj16, obj17) : (obj16 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj16, obj17) : !obj16.equals(obj17) : true : false) || !tuple9.canEqual(this)) goto _L6; else goto _L14
_L14:
        if(true) goto _L2; else goto _L4
_L6:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L15
_L4:
        false;
_L15:
        return;
    }

    public Tuple9(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9)
    {
        this._1 = _1;
        this._2 = _2;
        this._3 = _3;
        this._4 = _4;
        this._5 = _5;
        this._6 = _6;
        this._7 = _7;
        this._8 = _8;
        this._9 = _9;
        super();
        Product.class.$init$(this);
        Product9.class.$init$(this);
    }

    private final Object _1;
    private final Object _2;
    private final Object _3;
    private final Object _4;
    private final Object _5;
    private final Object _6;
    private final Object _7;
    private final Object _8;
    private final Object _9;
}
