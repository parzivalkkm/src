// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple1.scala

package scala;

import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product1, Serializable

public class Tuple1
    implements Product1, Serializable
{

    public int productArity()
    {
        return Product1.class.productArity(this);
    }

    public Object productElement(int n)
        throws IndexOutOfBoundsException
    {
        return Product1.class.productElement(this, n);
    }

    public Object _1()
    {
        return _1;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(_1()).append(")").toString();
    }

    public Tuple1 copy(Object _1)
    {
        return new Tuple1(_1);
    }

    public Object copy$default$1()
    {
        return _1();
    }

    public String productPrefix()
    {
        return "Tuple1";
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Tuple1;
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
        if(x$1 instanceof Tuple1)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Tuple1 tuple1;
        Object obj2;
        tuple1 = (Tuple1)x$1;
        obj2 = _1();
        obj1 = tuple1._1();
        obj = obj2;
        if((obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) || !tuple1.canEqual(this)) goto _L4; else goto _L2
_L2:
        true;
          goto _L5
_L4:
        false;
_L5:
        return;
    }

    public double _1$mcD$sp()
    {
        return BoxesRunTime.unboxToDouble(_1());
    }

    public int _1$mcI$sp()
    {
        return BoxesRunTime.unboxToInt(_1());
    }

    public long _1$mcJ$sp()
    {
        return BoxesRunTime.unboxToLong(_1());
    }

    public Tuple1 copy$mDc$sp(double _1)
    {
        class mcD.sp extends Tuple1
            implements Product1.mcD.sp
        {

            public double _1$mcD$sp()
            {
                return _1$mcD$sp;
            }

            public double _1()
            {
                return _1$mcD$sp();
            }

            public double copy$default$1()
            {
                return copy$default$1$mcD$sp();
            }

            public double copy$default$1$mcD$sp()
            {
                return _1();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToDouble(copy$default$1());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToDouble(_1());
            }

            public final double _1$mcD$sp;

            public mcD.sp(double _1$mcD$sp)
            {
                this._1$mcD$sp = _1$mcD$sp;
                super(null);
                Product1.mcD.sp.class.$init$(this);
            }
        }

        return new mcD.sp(_1);
    }

    public Tuple1 copy$mIc$sp(int _1)
    {
        class mcI.sp extends Tuple1
            implements Product1.mcI.sp
        {

            public int _1$mcI$sp()
            {
                return _1$mcI$sp;
            }

            public int _1()
            {
                return _1$mcI$sp();
            }

            public int copy$default$1()
            {
                return copy$default$1$mcI$sp();
            }

            public int copy$default$1$mcI$sp()
            {
                return _1();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToInteger(copy$default$1());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToInteger(_1());
            }

            public final int _1$mcI$sp;

            public mcI.sp(int _1$mcI$sp)
            {
                this._1$mcI$sp = _1$mcI$sp;
                super(null);
                Product1.mcI.sp.class.$init$(this);
            }
        }

        return new mcI.sp(_1);
    }

    public Tuple1 copy$mJc$sp(long _1)
    {
        class mcJ.sp extends Tuple1
            implements Product1.mcJ.sp
        {

            public long _1$mcJ$sp()
            {
                return _1$mcJ$sp;
            }

            public long _1()
            {
                return _1$mcJ$sp();
            }

            public long copy$default$1()
            {
                return copy$default$1$mcJ$sp();
            }

            public long copy$default$1$mcJ$sp()
            {
                return _1();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToLong(copy$default$1());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToLong(_1());
            }

            public final long _1$mcJ$sp;

            public mcJ.sp(long _1$mcJ$sp)
            {
                this._1$mcJ$sp = _1$mcJ$sp;
                super(null);
                Product1.mcJ.sp.class.$init$(this);
            }
        }

        return new mcJ.sp(_1);
    }

    public double copy$default$1$mcD$sp()
    {
        return BoxesRunTime.unboxToDouble(copy$default$1());
    }

    public int copy$default$1$mcI$sp()
    {
        return BoxesRunTime.unboxToInt(copy$default$1());
    }

    public long copy$default$1$mcJ$sp()
    {
        return BoxesRunTime.unboxToLong(copy$default$1());
    }

    public boolean specInstance$()
    {
        return false;
    }

    public Tuple1(Object _1)
    {
        this._1 = _1;
        super();
        Product.class.$init$(this);
        Product1.class.$init$(this);
    }

    public final Object _1;
}
