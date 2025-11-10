// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple22.scala

package scala;

import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product22, Serializable

public class Tuple22
    implements Product22, Serializable
{

    public int productArity()
    {
        return Product22.class.productArity(this);
    }

    public Object productElement(int n)
        throws IndexOutOfBoundsException
    {
        return Product22.class.productElement(this, n);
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

    public Object _10()
    {
        return _10;
    }

    public Object _11()
    {
        return _11;
    }

    public Object _12()
    {
        return _12;
    }

    public Object _13()
    {
        return _13;
    }

    public Object _14()
    {
        return _14;
    }

    public Object _15()
    {
        return _15;
    }

    public Object _16()
    {
        return _16;
    }

    public Object _17()
    {
        return _17;
    }

    public Object _18()
    {
        return _18;
    }

    public Object _19()
    {
        return _19;
    }

    public Object _20()
    {
        return _20;
    }

    public Object _21()
    {
        return _21;
    }

    public Object _22()
    {
        return _22;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(_1()).append(",").append(_2()).append(",").append(_3()).append(",").append(_4()).append(",").append(_5()).append(",").append(_6()).append(",").append(_7()).append(",").append(_8()).append(",").append(_9()).append(",").append(_10()).append(",").append(_11()).append(",").append(_12()).append(",").append(_13()).append(",").append(_14()).append(",").append(_15()).append(",").append(_16()).append(",").append(_17()).append(",").append(_18()).append(",").append(_19()).append(",").append(_20()).append(",").append(_21()).append(",").append(_22()).append(")").toString();
    }

    public Tuple22 copy(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9, Object _10, Object _11, Object _12, Object _13, Object _14, 
            Object _15, Object _16, Object _17, Object _18, Object _19, Object _20, Object _21, 
            Object _22)
    {
        return new Tuple22(_1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, _13, _14, _15, _16, _17, _18, _19, _20, _21, _22);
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

    public Object copy$default$10()
    {
        return _10();
    }

    public Object copy$default$11()
    {
        return _11();
    }

    public Object copy$default$12()
    {
        return _12();
    }

    public Object copy$default$13()
    {
        return _13();
    }

    public Object copy$default$14()
    {
        return _14();
    }

    public Object copy$default$15()
    {
        return _15();
    }

    public Object copy$default$16()
    {
        return _16();
    }

    public Object copy$default$17()
    {
        return _17();
    }

    public Object copy$default$18()
    {
        return _18();
    }

    public Object copy$default$19()
    {
        return _19();
    }

    public Object copy$default$20()
    {
        return _20();
    }

    public Object copy$default$21()
    {
        return _21();
    }

    public Object copy$default$22()
    {
        return _22();
    }

    public String productPrefix()
    {
        return "Tuple22";
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Tuple22;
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
        if(x$1 instanceof Tuple22)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Tuple22 tuple22;
        Object obj44;
        tuple22 = (Tuple22)x$1;
        obj44 = _1();
        obj1 = tuple22._1();
        obj = obj44;
        if(obj44 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
        Object obj2;
        Object obj3;
        Object obj45;
        obj45 = _2();
        obj3 = tuple22._2();
        obj2 = obj45;
        if(obj45 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) goto _L6; else goto _L7
_L7:
        Object obj4;
        Object obj5;
        Object obj46;
        obj46 = _3();
        obj5 = tuple22._3();
        obj4 = obj46;
        if(obj46 != obj5 ? obj4 != null ? (obj4 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj4, obj5) : (obj4 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj4, obj5) : !obj4.equals(obj5) : true : false) goto _L6; else goto _L8
_L8:
        Object obj6;
        Object obj7;
        Object obj47;
        obj47 = _4();
        obj7 = tuple22._4();
        obj6 = obj47;
        if(obj47 != obj7 ? obj6 != null ? (obj6 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj6, obj7) : (obj6 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj6, obj7) : !obj6.equals(obj7) : true : false) goto _L6; else goto _L9
_L9:
        Object obj8;
        Object obj9;
        Object obj48;
        obj48 = _5();
        obj9 = tuple22._5();
        obj8 = obj48;
        if(obj48 != obj9 ? obj8 != null ? (obj8 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj8, obj9) : (obj8 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj8, obj9) : !obj8.equals(obj9) : true : false) goto _L6; else goto _L10
_L10:
        Object obj10;
        Object obj11;
        Object obj49;
        obj49 = _6();
        obj11 = tuple22._6();
        obj10 = obj49;
        if(obj49 != obj11 ? obj10 != null ? (obj10 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj10, obj11) : (obj10 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj10, obj11) : !obj10.equals(obj11) : true : false) goto _L6; else goto _L11
_L11:
        Object obj12;
        Object obj13;
        Object obj50;
        obj50 = _7();
        obj13 = tuple22._7();
        obj12 = obj50;
        if(obj50 != obj13 ? obj12 != null ? (obj12 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj12, obj13) : (obj12 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj12, obj13) : !obj12.equals(obj13) : true : false) goto _L6; else goto _L12
_L12:
        Object obj14;
        Object obj15;
        Object obj51;
        obj51 = _8();
        obj15 = tuple22._8();
        obj14 = obj51;
        if(obj51 != obj15 ? obj14 != null ? (obj14 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj14, obj15) : (obj14 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj14, obj15) : !obj14.equals(obj15) : true : false) goto _L6; else goto _L13
_L13:
        Object obj16;
        Object obj17;
        Object obj52;
        obj52 = _9();
        obj17 = tuple22._9();
        obj16 = obj52;
        if(obj52 != obj17 ? obj16 != null ? (obj16 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj16, obj17) : (obj16 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj16, obj17) : !obj16.equals(obj17) : true : false) goto _L6; else goto _L14
_L14:
        Object obj18;
        Object obj19;
        Object obj53;
        obj53 = _10();
        obj19 = tuple22._10();
        obj18 = obj53;
        if(obj53 != obj19 ? obj18 != null ? (obj18 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj18, obj19) : (obj18 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj18, obj19) : !obj18.equals(obj19) : true : false) goto _L6; else goto _L15
_L15:
        Object obj20;
        Object obj21;
        Object obj54;
        obj54 = _11();
        obj21 = tuple22._11();
        obj20 = obj54;
        if(obj54 != obj21 ? obj20 != null ? (obj20 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj20, obj21) : (obj20 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj20, obj21) : !obj20.equals(obj21) : true : false) goto _L6; else goto _L16
_L16:
        Object obj22;
        Object obj23;
        Object obj55;
        obj55 = _12();
        obj23 = tuple22._12();
        obj22 = obj55;
        if(obj55 != obj23 ? obj22 != null ? (obj22 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj22, obj23) : (obj22 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj22, obj23) : !obj22.equals(obj23) : true : false) goto _L6; else goto _L17
_L17:
        Object obj24;
        Object obj25;
        Object obj56;
        obj56 = _13();
        obj25 = tuple22._13();
        obj24 = obj56;
        if(obj56 != obj25 ? obj24 != null ? (obj24 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj24, obj25) : (obj24 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj24, obj25) : !obj24.equals(obj25) : true : false) goto _L6; else goto _L18
_L18:
        Object obj26;
        Object obj27;
        Object obj57;
        obj57 = _14();
        obj27 = tuple22._14();
        obj26 = obj57;
        if(obj57 != obj27 ? obj26 != null ? (obj26 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj26, obj27) : (obj26 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj26, obj27) : !obj26.equals(obj27) : true : false) goto _L6; else goto _L19
_L19:
        Object obj28;
        Object obj29;
        Object obj58;
        obj58 = _15();
        obj29 = tuple22._15();
        obj28 = obj58;
        if(obj58 != obj29 ? obj28 != null ? (obj28 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj28, obj29) : (obj28 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj28, obj29) : !obj28.equals(obj29) : true : false) goto _L6; else goto _L20
_L20:
        Object obj30;
        Object obj31;
        Object obj59;
        obj59 = _16();
        obj31 = tuple22._16();
        obj30 = obj59;
        if(obj59 != obj31 ? obj30 != null ? (obj30 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj30, obj31) : (obj30 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj30, obj31) : !obj30.equals(obj31) : true : false) goto _L6; else goto _L21
_L21:
        Object obj32;
        Object obj33;
        Object obj60;
        obj60 = _17();
        obj33 = tuple22._17();
        obj32 = obj60;
        if(obj60 != obj33 ? obj32 != null ? (obj32 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj32, obj33) : (obj32 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj32, obj33) : !obj32.equals(obj33) : true : false) goto _L6; else goto _L22
_L22:
        Object obj34;
        Object obj35;
        Object obj61;
        obj61 = _18();
        obj35 = tuple22._18();
        obj34 = obj61;
        if(obj61 != obj35 ? obj34 != null ? (obj34 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj34, obj35) : (obj34 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj34, obj35) : !obj34.equals(obj35) : true : false) goto _L6; else goto _L23
_L23:
        Object obj36;
        Object obj37;
        Object obj62;
        obj62 = _19();
        obj37 = tuple22._19();
        obj36 = obj62;
        if(obj62 != obj37 ? obj36 != null ? (obj36 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj36, obj37) : (obj36 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj36, obj37) : !obj36.equals(obj37) : true : false) goto _L6; else goto _L24
_L24:
        Object obj38;
        Object obj39;
        Object obj63;
        obj63 = _20();
        obj39 = tuple22._20();
        obj38 = obj63;
        if(obj63 != obj39 ? obj38 != null ? (obj38 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj38, obj39) : (obj38 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj38, obj39) : !obj38.equals(obj39) : true : false) goto _L6; else goto _L25
_L25:
        Object obj40;
        Object obj41;
        Object obj64;
        obj64 = _21();
        obj41 = tuple22._21();
        obj40 = obj64;
        if(obj64 != obj41 ? obj40 != null ? (obj40 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj40, obj41) : (obj40 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj40, obj41) : !obj40.equals(obj41) : true : false) goto _L6; else goto _L26
_L26:
        Object obj42;
        Object obj43;
        Object obj65;
        obj65 = _22();
        obj43 = tuple22._22();
        obj42 = obj65;
        if((obj65 != obj43 ? obj42 != null ? (obj42 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj42, obj43) : (obj42 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj42, obj43) : !obj42.equals(obj43) : true : false) || !tuple22.canEqual(this)) goto _L6; else goto _L27
_L27:
        if(true) goto _L2; else goto _L4
_L6:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L28
_L4:
        false;
_L28:
        return;
    }

    public Tuple22(Object _1, Object _2, Object _3, Object _4, Object _5, Object _6, Object _7, 
            Object _8, Object _9, Object _10, Object _11, Object _12, Object _13, Object _14, 
            Object _15, Object _16, Object _17, Object _18, Object _19, Object _20, Object _21, 
            Object _22)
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
        this._10 = _10;
        this._11 = _11;
        this._12 = _12;
        this._13 = _13;
        this._14 = _14;
        this._15 = _15;
        this._16 = _16;
        this._17 = _17;
        this._18 = _18;
        this._19 = _19;
        this._20 = _20;
        this._21 = _21;
        this._22 = _22;
        super();
        Product.class.$init$(this);
        Product22.class.$init$(this);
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
    private final Object _10;
    private final Object _11;
    private final Object _12;
    private final Object _13;
    private final Object _14;
    private final Object _15;
    private final Object _16;
    private final Object _17;
    private final Object _18;
    private final Object _19;
    private final Object _20;
    private final Object _21;
    private final Object _22;
}
