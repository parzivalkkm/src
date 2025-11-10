// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple2.scala

package scala;

import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product2, Serializable

public class Tuple2
    implements Product2, Serializable
{

    public int productArity()
    {
        return Product2.class.productArity(this);
    }

    public Object productElement(int n)
        throws IndexOutOfBoundsException
    {
        return Product2.class.productElement(this, n);
    }

    public Object _1()
    {
        return _1;
    }

    public Object _2()
    {
        return _2;
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(_1()).append(",").append(_2()).append(")").toString();
    }

    public Tuple2 swap()
    {
        return new Tuple2(_2(), _1());
    }

    public Tuple2 copy(Object _1, Object _2)
    {
        return new Tuple2(_1, _2);
    }

    public Object copy$default$1()
    {
        return _1();
    }

    public Object copy$default$2()
    {
        return _2();
    }

    public String productPrefix()
    {
        return "Tuple2";
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Tuple2;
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
        if(x$1 instanceof Tuple2)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Tuple2 tuple2;
        Object obj4;
        tuple2 = (Tuple2)x$1;
        obj4 = _1();
        obj1 = tuple2._1();
        obj = obj4;
        if(obj4 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
        Object obj2;
        Object obj3;
        Object obj5;
        obj5 = _2();
        obj3 = tuple2._2();
        obj2 = obj5;
        if((obj5 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) || !tuple2.canEqual(this)) goto _L6; else goto _L7
_L7:
        if(true) goto _L2; else goto _L4
_L6:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L8
_L4:
        false;
_L8:
        return;
    }

    public boolean _1$mcZ$sp()
    {
        return BoxesRunTime.unboxToBoolean(_1());
    }

    public char _1$mcC$sp()
    {
        return BoxesRunTime.unboxToChar(_1());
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

    public boolean _2$mcZ$sp()
    {
        return BoxesRunTime.unboxToBoolean(_2());
    }

    public char _2$mcC$sp()
    {
        return BoxesRunTime.unboxToChar(_2());
    }

    public double _2$mcD$sp()
    {
        return BoxesRunTime.unboxToDouble(_2());
    }

    public int _2$mcI$sp()
    {
        return BoxesRunTime.unboxToInt(_2());
    }

    public long _2$mcJ$sp()
    {
        return BoxesRunTime.unboxToLong(_2());
    }

    public Tuple2 swap$mcZZ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcZC$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcZD$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcZI$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcZJ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcCZ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcCC$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcCD$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcCI$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcCJ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcDZ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcDC$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcDD$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcDI$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcDJ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcIZ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcIC$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcID$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcII$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcIJ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcJZ$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcJC$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcJD$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcJI$sp()
    {
        return swap();
    }

    public Tuple2 swap$mcJJ$sp()
    {
        return swap();
    }

    public Tuple2 copy$mZZc$sp(boolean _1, boolean _2)
    {
        class mcZZ.sp extends Tuple2
        {

            public boolean _1$mcZ$sp()
            {
                return _1$mcZ$sp;
            }

            public boolean _1()
            {
                return _1$mcZ$sp();
            }

            public boolean _2$mcZ$sp()
            {
                return _2$mcZ$sp;
            }

            public boolean _2()
            {
                return _2$mcZ$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcZZ$sp();
            }

            public Tuple2 swap$mcZZ$sp()
            {
                return new mcZZ.sp(_2(), _1());
            }

            public boolean copy$default$1()
            {
                return copy$default$1$mcZ$sp();
            }

            public boolean copy$default$1$mcZ$sp()
            {
                return _1();
            }

            public boolean copy$default$2()
            {
                return copy$default$2$mcZ$sp();
            }

            public boolean copy$default$2$mcZ$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToBoolean(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToBoolean(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToBoolean(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToBoolean(_1());
            }

            public final boolean _1$mcZ$sp;
            public final boolean _2$mcZ$sp;

            public mcZZ.sp(boolean _1$mcZ$sp, boolean _2$mcZ$sp)
            {
                this._1$mcZ$sp = _1$mcZ$sp;
                this._2$mcZ$sp = _2$mcZ$sp;
                super(null, null);
            }
        }

        return new mcZZ.sp(_1, _2);
    }

    public Tuple2 copy$mZCc$sp(boolean _1, char _2)
    {
        class mcZC.sp extends Tuple2
        {

            public boolean _1$mcZ$sp()
            {
                return _1$mcZ$sp;
            }

            public boolean _1()
            {
                return _1$mcZ$sp();
            }

            public char _2$mcC$sp()
            {
                return _2$mcC$sp;
            }

            public char _2()
            {
                return _2$mcC$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcZC$sp();
            }

            public Tuple2 swap$mcZC$sp()
            {
                class mcCZ.sp extends Tuple2
                {

                    public char _1$mcC$sp()
                    {
                        return _1$mcC$sp;
                    }

                    public char _1()
                    {
                        return _1$mcC$sp();
                    }

                    public boolean _2$mcZ$sp()
                    {
                        return _2$mcZ$sp;
                    }

                    public boolean _2()
                    {
                        return _2$mcZ$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcCZ$sp();
                    }

                    public Tuple2 swap$mcCZ$sp()
                    {
                        return new mcZC.sp(_2(), _1());
                    }

                    public char copy$default$1()
                    {
                        return copy$default$1$mcC$sp();
                    }

                    public char copy$default$1$mcC$sp()
                    {
                        return _1();
                    }

                    public boolean copy$default$2()
                    {
                        return copy$default$2$mcZ$sp();
                    }

                    public boolean copy$default$2$mcZ$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToBoolean(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToCharacter(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToBoolean(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToCharacter(_1());
                    }

                    public final char _1$mcC$sp;
                    public final boolean _2$mcZ$sp;

                        public mcCZ.sp(char _1$mcC$sp, boolean _2$mcZ$sp)
                        {
                            this._1$mcC$sp = _1$mcC$sp;
                            this._2$mcZ$sp = _2$mcZ$sp;
                            super(null, null);
                        }
                }

                return new mcCZ.sp(_2(), _1());
            }

            public boolean copy$default$1()
            {
                return copy$default$1$mcZ$sp();
            }

            public boolean copy$default$1$mcZ$sp()
            {
                return _1();
            }

            public char copy$default$2()
            {
                return copy$default$2$mcC$sp();
            }

            public char copy$default$2$mcC$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToCharacter(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToBoolean(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToCharacter(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToBoolean(_1());
            }

            public final boolean _1$mcZ$sp;
            public final char _2$mcC$sp;

            public mcZC.sp(boolean _1$mcZ$sp, char _2$mcC$sp)
            {
                this._1$mcZ$sp = _1$mcZ$sp;
                this._2$mcC$sp = _2$mcC$sp;
                super(null, null);
            }
        }

        return new mcZC.sp(_1, _2);
    }

    public Tuple2 copy$mZDc$sp(boolean _1, double _2)
    {
        class mcZD.sp extends Tuple2
        {

            public boolean _1$mcZ$sp()
            {
                return _1$mcZ$sp;
            }

            public boolean _1()
            {
                return _1$mcZ$sp();
            }

            public double _2$mcD$sp()
            {
                return _2$mcD$sp;
            }

            public double _2()
            {
                return _2$mcD$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcZD$sp();
            }

            public Tuple2 swap$mcZD$sp()
            {
                class mcDZ.sp extends Tuple2
                {

                    public double _1$mcD$sp()
                    {
                        return _1$mcD$sp;
                    }

                    public double _1()
                    {
                        return _1$mcD$sp();
                    }

                    public boolean _2$mcZ$sp()
                    {
                        return _2$mcZ$sp;
                    }

                    public boolean _2()
                    {
                        return _2$mcZ$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcDZ$sp();
                    }

                    public Tuple2 swap$mcDZ$sp()
                    {
                        return new mcZD.sp(_2(), _1());
                    }

                    public double copy$default$1()
                    {
                        return copy$default$1$mcD$sp();
                    }

                    public double copy$default$1$mcD$sp()
                    {
                        return _1();
                    }

                    public boolean copy$default$2()
                    {
                        return copy$default$2$mcZ$sp();
                    }

                    public boolean copy$default$2$mcZ$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToBoolean(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToDouble(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToBoolean(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToDouble(_1());
                    }

                    public final double _1$mcD$sp;
                    public final boolean _2$mcZ$sp;

                        public mcDZ.sp(double _1$mcD$sp, boolean _2$mcZ$sp)
                        {
                            this._1$mcD$sp = _1$mcD$sp;
                            this._2$mcZ$sp = _2$mcZ$sp;
                            super(null, null);
                        }
                }

                return new mcDZ.sp(_2(), _1());
            }

            public boolean copy$default$1()
            {
                return copy$default$1$mcZ$sp();
            }

            public boolean copy$default$1$mcZ$sp()
            {
                return _1();
            }

            public double copy$default$2()
            {
                return copy$default$2$mcD$sp();
            }

            public double copy$default$2$mcD$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToDouble(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToBoolean(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToDouble(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToBoolean(_1());
            }

            public final boolean _1$mcZ$sp;
            public final double _2$mcD$sp;

            public mcZD.sp(boolean _1$mcZ$sp, double _2$mcD$sp)
            {
                this._1$mcZ$sp = _1$mcZ$sp;
                this._2$mcD$sp = _2$mcD$sp;
                super(null, null);
            }
        }

        return new mcZD.sp(_1, _2);
    }

    public Tuple2 copy$mZIc$sp(boolean _1, int _2)
    {
        class mcZI.sp extends Tuple2
        {

            public boolean _1$mcZ$sp()
            {
                return _1$mcZ$sp;
            }

            public boolean _1()
            {
                return _1$mcZ$sp();
            }

            public int _2$mcI$sp()
            {
                return _2$mcI$sp;
            }

            public int _2()
            {
                return _2$mcI$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcZI$sp();
            }

            public Tuple2 swap$mcZI$sp()
            {
                class mcIZ.sp extends Tuple2
                {

                    public int _1$mcI$sp()
                    {
                        return _1$mcI$sp;
                    }

                    public int _1()
                    {
                        return _1$mcI$sp();
                    }

                    public boolean _2$mcZ$sp()
                    {
                        return _2$mcZ$sp;
                    }

                    public boolean _2()
                    {
                        return _2$mcZ$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcIZ$sp();
                    }

                    public Tuple2 swap$mcIZ$sp()
                    {
                        return new mcZI.sp(_2(), _1());
                    }

                    public int copy$default$1()
                    {
                        return copy$default$1$mcI$sp();
                    }

                    public int copy$default$1$mcI$sp()
                    {
                        return _1();
                    }

                    public boolean copy$default$2()
                    {
                        return copy$default$2$mcZ$sp();
                    }

                    public boolean copy$default$2$mcZ$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToBoolean(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToInteger(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToBoolean(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToInteger(_1());
                    }

                    public final int _1$mcI$sp;
                    public final boolean _2$mcZ$sp;

                        public mcIZ.sp(int _1$mcI$sp, boolean _2$mcZ$sp)
                        {
                            this._1$mcI$sp = _1$mcI$sp;
                            this._2$mcZ$sp = _2$mcZ$sp;
                            super(null, null);
                        }
                }

                return new mcIZ.sp(_2(), _1());
            }

            public boolean copy$default$1()
            {
                return copy$default$1$mcZ$sp();
            }

            public boolean copy$default$1$mcZ$sp()
            {
                return _1();
            }

            public int copy$default$2()
            {
                return copy$default$2$mcI$sp();
            }

            public int copy$default$2$mcI$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToInteger(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToBoolean(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToInteger(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToBoolean(_1());
            }

            public final boolean _1$mcZ$sp;
            public final int _2$mcI$sp;

            public mcZI.sp(boolean _1$mcZ$sp, int _2$mcI$sp)
            {
                this._1$mcZ$sp = _1$mcZ$sp;
                this._2$mcI$sp = _2$mcI$sp;
                super(null, null);
            }
        }

        return new mcZI.sp(_1, _2);
    }

    public Tuple2 copy$mZJc$sp(boolean _1, long _2)
    {
        class mcZJ.sp extends Tuple2
        {

            public boolean _1$mcZ$sp()
            {
                return _1$mcZ$sp;
            }

            public boolean _1()
            {
                return _1$mcZ$sp();
            }

            public long _2$mcJ$sp()
            {
                return _2$mcJ$sp;
            }

            public long _2()
            {
                return _2$mcJ$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcZJ$sp();
            }

            public Tuple2 swap$mcZJ$sp()
            {
                class mcJZ.sp extends Tuple2
                {

                    public long _1$mcJ$sp()
                    {
                        return _1$mcJ$sp;
                    }

                    public long _1()
                    {
                        return _1$mcJ$sp();
                    }

                    public boolean _2$mcZ$sp()
                    {
                        return _2$mcZ$sp;
                    }

                    public boolean _2()
                    {
                        return _2$mcZ$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcJZ$sp();
                    }

                    public Tuple2 swap$mcJZ$sp()
                    {
                        return new mcZJ.sp(_2(), _1());
                    }

                    public long copy$default$1()
                    {
                        return copy$default$1$mcJ$sp();
                    }

                    public long copy$default$1$mcJ$sp()
                    {
                        return _1();
                    }

                    public boolean copy$default$2()
                    {
                        return copy$default$2$mcZ$sp();
                    }

                    public boolean copy$default$2$mcZ$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToBoolean(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToLong(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToBoolean(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToLong(_1());
                    }

                    public final long _1$mcJ$sp;
                    public final boolean _2$mcZ$sp;

                        public mcJZ.sp(long _1$mcJ$sp, boolean _2$mcZ$sp)
                        {
                            this._1$mcJ$sp = _1$mcJ$sp;
                            this._2$mcZ$sp = _2$mcZ$sp;
                            super(null, null);
                        }
                }

                return new mcJZ.sp(_2(), _1());
            }

            public boolean copy$default$1()
            {
                return copy$default$1$mcZ$sp();
            }

            public boolean copy$default$1$mcZ$sp()
            {
                return _1();
            }

            public long copy$default$2()
            {
                return copy$default$2$mcJ$sp();
            }

            public long copy$default$2$mcJ$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToLong(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToBoolean(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToLong(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToBoolean(_1());
            }

            public final boolean _1$mcZ$sp;
            public final long _2$mcJ$sp;

            public mcZJ.sp(boolean _1$mcZ$sp, long _2$mcJ$sp)
            {
                this._1$mcZ$sp = _1$mcZ$sp;
                this._2$mcJ$sp = _2$mcJ$sp;
                super(null, null);
            }
        }

        return new mcZJ.sp(_1, _2);
    }

    public Tuple2 copy$mCZc$sp(char _1, boolean _2)
    {
        return new mcCZ.sp(_1, _2);
    }

    public Tuple2 copy$mCCc$sp(char _1, char _2)
    {
        class mcCC.sp extends Tuple2
        {

            public char _1$mcC$sp()
            {
                return _1$mcC$sp;
            }

            public char _1()
            {
                return _1$mcC$sp();
            }

            public char _2$mcC$sp()
            {
                return _2$mcC$sp;
            }

            public char _2()
            {
                return _2$mcC$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcCC$sp();
            }

            public Tuple2 swap$mcCC$sp()
            {
                return new mcCC.sp(_2(), _1());
            }

            public char copy$default$1()
            {
                return copy$default$1$mcC$sp();
            }

            public char copy$default$1$mcC$sp()
            {
                return _1();
            }

            public char copy$default$2()
            {
                return copy$default$2$mcC$sp();
            }

            public char copy$default$2$mcC$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToCharacter(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToCharacter(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToCharacter(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToCharacter(_1());
            }

            public final char _1$mcC$sp;
            public final char _2$mcC$sp;

            public mcCC.sp(char _1$mcC$sp, char _2$mcC$sp)
            {
                this._1$mcC$sp = _1$mcC$sp;
                this._2$mcC$sp = _2$mcC$sp;
                super(null, null);
            }
        }

        return new mcCC.sp(_1, _2);
    }

    public Tuple2 copy$mCDc$sp(char _1, double _2)
    {
        class mcCD.sp extends Tuple2
        {

            public char _1$mcC$sp()
            {
                return _1$mcC$sp;
            }

            public char _1()
            {
                return _1$mcC$sp();
            }

            public double _2$mcD$sp()
            {
                return _2$mcD$sp;
            }

            public double _2()
            {
                return _2$mcD$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcCD$sp();
            }

            public Tuple2 swap$mcCD$sp()
            {
                class mcDC.sp extends Tuple2
                {

                    public double _1$mcD$sp()
                    {
                        return _1$mcD$sp;
                    }

                    public double _1()
                    {
                        return _1$mcD$sp();
                    }

                    public char _2$mcC$sp()
                    {
                        return _2$mcC$sp;
                    }

                    public char _2()
                    {
                        return _2$mcC$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcDC$sp();
                    }

                    public Tuple2 swap$mcDC$sp()
                    {
                        return new mcCD.sp(_2(), _1());
                    }

                    public double copy$default$1()
                    {
                        return copy$default$1$mcD$sp();
                    }

                    public double copy$default$1$mcD$sp()
                    {
                        return _1();
                    }

                    public char copy$default$2()
                    {
                        return copy$default$2$mcC$sp();
                    }

                    public char copy$default$2$mcC$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToCharacter(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToDouble(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToCharacter(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToDouble(_1());
                    }

                    public final double _1$mcD$sp;
                    public final char _2$mcC$sp;

                        public mcDC.sp(double _1$mcD$sp, char _2$mcC$sp)
                        {
                            this._1$mcD$sp = _1$mcD$sp;
                            this._2$mcC$sp = _2$mcC$sp;
                            super(null, null);
                        }
                }

                return new mcDC.sp(_2(), _1());
            }

            public char copy$default$1()
            {
                return copy$default$1$mcC$sp();
            }

            public char copy$default$1$mcC$sp()
            {
                return _1();
            }

            public double copy$default$2()
            {
                return copy$default$2$mcD$sp();
            }

            public double copy$default$2$mcD$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToDouble(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToCharacter(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToDouble(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToCharacter(_1());
            }

            public final char _1$mcC$sp;
            public final double _2$mcD$sp;

            public mcCD.sp(char _1$mcC$sp, double _2$mcD$sp)
            {
                this._1$mcC$sp = _1$mcC$sp;
                this._2$mcD$sp = _2$mcD$sp;
                super(null, null);
            }
        }

        return new mcCD.sp(_1, _2);
    }

    public Tuple2 copy$mCIc$sp(char _1, int _2)
    {
        class mcCI.sp extends Tuple2
        {

            public char _1$mcC$sp()
            {
                return _1$mcC$sp;
            }

            public char _1()
            {
                return _1$mcC$sp();
            }

            public int _2$mcI$sp()
            {
                return _2$mcI$sp;
            }

            public int _2()
            {
                return _2$mcI$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcCI$sp();
            }

            public Tuple2 swap$mcCI$sp()
            {
                class mcIC.sp extends Tuple2
                {

                    public int _1$mcI$sp()
                    {
                        return _1$mcI$sp;
                    }

                    public int _1()
                    {
                        return _1$mcI$sp();
                    }

                    public char _2$mcC$sp()
                    {
                        return _2$mcC$sp;
                    }

                    public char _2()
                    {
                        return _2$mcC$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcIC$sp();
                    }

                    public Tuple2 swap$mcIC$sp()
                    {
                        return new mcCI.sp(_2(), _1());
                    }

                    public int copy$default$1()
                    {
                        return copy$default$1$mcI$sp();
                    }

                    public int copy$default$1$mcI$sp()
                    {
                        return _1();
                    }

                    public char copy$default$2()
                    {
                        return copy$default$2$mcC$sp();
                    }

                    public char copy$default$2$mcC$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToCharacter(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToInteger(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToCharacter(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToInteger(_1());
                    }

                    public final int _1$mcI$sp;
                    public final char _2$mcC$sp;

                        public mcIC.sp(int _1$mcI$sp, char _2$mcC$sp)
                        {
                            this._1$mcI$sp = _1$mcI$sp;
                            this._2$mcC$sp = _2$mcC$sp;
                            super(null, null);
                        }
                }

                return new mcIC.sp(_2(), _1());
            }

            public char copy$default$1()
            {
                return copy$default$1$mcC$sp();
            }

            public char copy$default$1$mcC$sp()
            {
                return _1();
            }

            public int copy$default$2()
            {
                return copy$default$2$mcI$sp();
            }

            public int copy$default$2$mcI$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToInteger(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToCharacter(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToInteger(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToCharacter(_1());
            }

            public final char _1$mcC$sp;
            public final int _2$mcI$sp;

            public mcCI.sp(char _1$mcC$sp, int _2$mcI$sp)
            {
                this._1$mcC$sp = _1$mcC$sp;
                this._2$mcI$sp = _2$mcI$sp;
                super(null, null);
            }
        }

        return new mcCI.sp(_1, _2);
    }

    public Tuple2 copy$mCJc$sp(char _1, long _2)
    {
        class mcCJ.sp extends Tuple2
        {

            public char _1$mcC$sp()
            {
                return _1$mcC$sp;
            }

            public char _1()
            {
                return _1$mcC$sp();
            }

            public long _2$mcJ$sp()
            {
                return _2$mcJ$sp;
            }

            public long _2()
            {
                return _2$mcJ$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcCJ$sp();
            }

            public Tuple2 swap$mcCJ$sp()
            {
                class mcJC.sp extends Tuple2
                {

                    public long _1$mcJ$sp()
                    {
                        return _1$mcJ$sp;
                    }

                    public long _1()
                    {
                        return _1$mcJ$sp();
                    }

                    public char _2$mcC$sp()
                    {
                        return _2$mcC$sp;
                    }

                    public char _2()
                    {
                        return _2$mcC$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcJC$sp();
                    }

                    public Tuple2 swap$mcJC$sp()
                    {
                        return new mcCJ.sp(_2(), _1());
                    }

                    public long copy$default$1()
                    {
                        return copy$default$1$mcJ$sp();
                    }

                    public long copy$default$1$mcJ$sp()
                    {
                        return _1();
                    }

                    public char copy$default$2()
                    {
                        return copy$default$2$mcC$sp();
                    }

                    public char copy$default$2$mcC$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToCharacter(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToLong(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToCharacter(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToLong(_1());
                    }

                    public final long _1$mcJ$sp;
                    public final char _2$mcC$sp;

                        public mcJC.sp(long _1$mcJ$sp, char _2$mcC$sp)
                        {
                            this._1$mcJ$sp = _1$mcJ$sp;
                            this._2$mcC$sp = _2$mcC$sp;
                            super(null, null);
                        }
                }

                return new mcJC.sp(_2(), _1());
            }

            public char copy$default$1()
            {
                return copy$default$1$mcC$sp();
            }

            public char copy$default$1$mcC$sp()
            {
                return _1();
            }

            public long copy$default$2()
            {
                return copy$default$2$mcJ$sp();
            }

            public long copy$default$2$mcJ$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToLong(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToCharacter(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToLong(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToCharacter(_1());
            }

            public final char _1$mcC$sp;
            public final long _2$mcJ$sp;

            public mcCJ.sp(char _1$mcC$sp, long _2$mcJ$sp)
            {
                this._1$mcC$sp = _1$mcC$sp;
                this._2$mcJ$sp = _2$mcJ$sp;
                super(null, null);
            }
        }

        return new mcCJ.sp(_1, _2);
    }

    public Tuple2 copy$mDZc$sp(double _1, boolean _2)
    {
        return new mcDZ.sp(_1, _2);
    }

    public Tuple2 copy$mDCc$sp(double _1, char _2)
    {
        return new mcDC.sp(_1, _2);
    }

    public Tuple2 copy$mDDc$sp(double _1, double _2)
    {
        class mcDD.sp extends Tuple2
            implements Product2.mcDD.sp
        {

            public double _1$mcD$sp()
            {
                return _1$mcD$sp;
            }

            public double _1()
            {
                return _1$mcD$sp();
            }

            public double _2$mcD$sp()
            {
                return _2$mcD$sp;
            }

            public double _2()
            {
                return _2$mcD$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcDD$sp();
            }

            public Tuple2 swap$mcDD$sp()
            {
                return new mcDD.sp(_2(), _1());
            }

            public double copy$default$1()
            {
                return copy$default$1$mcD$sp();
            }

            public double copy$default$1$mcD$sp()
            {
                return _1();
            }

            public double copy$default$2()
            {
                return copy$default$2$mcD$sp();
            }

            public double copy$default$2$mcD$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToDouble(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToDouble(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToDouble(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToDouble(_1());
            }

            public final double _1$mcD$sp;
            public final double _2$mcD$sp;

            public mcDD.sp(double _1$mcD$sp, double _2$mcD$sp)
            {
                this._1$mcD$sp = _1$mcD$sp;
                this._2$mcD$sp = _2$mcD$sp;
                super(null, null);
                Product2.mcDD.sp.class.$init$(this);
            }
        }

        return new mcDD.sp(_1, _2);
    }

    public Tuple2 copy$mDIc$sp(double _1, int _2)
    {
        class mcDI.sp extends Tuple2
            implements Product2.mcDI.sp
        {

            public double _1$mcD$sp()
            {
                return _1$mcD$sp;
            }

            public double _1()
            {
                return _1$mcD$sp();
            }

            public int _2$mcI$sp()
            {
                return _2$mcI$sp;
            }

            public int _2()
            {
                return _2$mcI$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcDI$sp();
            }

            public Tuple2 swap$mcDI$sp()
            {
                class mcID.sp extends Tuple2
                    implements Product2.mcID.sp
                {

                    public int _1$mcI$sp()
                    {
                        return _1$mcI$sp;
                    }

                    public int _1()
                    {
                        return _1$mcI$sp();
                    }

                    public double _2$mcD$sp()
                    {
                        return _2$mcD$sp;
                    }

                    public double _2()
                    {
                        return _2$mcD$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcID$sp();
                    }

                    public Tuple2 swap$mcID$sp()
                    {
                        return new mcDI.sp(_2(), _1());
                    }

                    public int copy$default$1()
                    {
                        return copy$default$1$mcI$sp();
                    }

                    public int copy$default$1$mcI$sp()
                    {
                        return _1();
                    }

                    public double copy$default$2()
                    {
                        return copy$default$2$mcD$sp();
                    }

                    public double copy$default$2$mcD$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToDouble(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToInteger(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToDouble(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToInteger(_1());
                    }

                    public final int _1$mcI$sp;
                    public final double _2$mcD$sp;

                        public mcID.sp(int _1$mcI$sp, double _2$mcD$sp)
                        {
                            this._1$mcI$sp = _1$mcI$sp;
                            this._2$mcD$sp = _2$mcD$sp;
                            super(null, null);
                            Product2.mcID.sp.class.$init$(this);
                        }
                }

                return new mcID.sp(_2(), _1());
            }

            public double copy$default$1()
            {
                return copy$default$1$mcD$sp();
            }

            public double copy$default$1$mcD$sp()
            {
                return _1();
            }

            public int copy$default$2()
            {
                return copy$default$2$mcI$sp();
            }

            public int copy$default$2$mcI$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToInteger(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToDouble(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToInteger(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToDouble(_1());
            }

            public final double _1$mcD$sp;
            public final int _2$mcI$sp;

            public mcDI.sp(double _1$mcD$sp, int _2$mcI$sp)
            {
                this._1$mcD$sp = _1$mcD$sp;
                this._2$mcI$sp = _2$mcI$sp;
                super(null, null);
                Product2.mcDI.sp.class.$init$(this);
            }
        }

        return new mcDI.sp(_1, _2);
    }

    public Tuple2 copy$mDJc$sp(double _1, long _2)
    {
        class mcDJ.sp extends Tuple2
            implements Product2.mcDJ.sp
        {

            public double _1$mcD$sp()
            {
                return _1$mcD$sp;
            }

            public double _1()
            {
                return _1$mcD$sp();
            }

            public long _2$mcJ$sp()
            {
                return _2$mcJ$sp;
            }

            public long _2()
            {
                return _2$mcJ$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcDJ$sp();
            }

            public Tuple2 swap$mcDJ$sp()
            {
                class mcJD.sp extends Tuple2
                    implements Product2.mcJD.sp
                {

                    public long _1$mcJ$sp()
                    {
                        return _1$mcJ$sp;
                    }

                    public long _1()
                    {
                        return _1$mcJ$sp();
                    }

                    public double _2$mcD$sp()
                    {
                        return _2$mcD$sp;
                    }

                    public double _2()
                    {
                        return _2$mcD$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcJD$sp();
                    }

                    public Tuple2 swap$mcJD$sp()
                    {
                        return new mcDJ.sp(_2(), _1());
                    }

                    public long copy$default$1()
                    {
                        return copy$default$1$mcJ$sp();
                    }

                    public long copy$default$1$mcJ$sp()
                    {
                        return _1();
                    }

                    public double copy$default$2()
                    {
                        return copy$default$2$mcD$sp();
                    }

                    public double copy$default$2$mcD$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToDouble(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToLong(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToDouble(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToLong(_1());
                    }

                    public final long _1$mcJ$sp;
                    public final double _2$mcD$sp;

                        public mcJD.sp(long _1$mcJ$sp, double _2$mcD$sp)
                        {
                            this._1$mcJ$sp = _1$mcJ$sp;
                            this._2$mcD$sp = _2$mcD$sp;
                            super(null, null);
                            Product2.mcJD.sp.class.$init$(this);
                        }
                }

                return new mcJD.sp(_2(), _1());
            }

            public double copy$default$1()
            {
                return copy$default$1$mcD$sp();
            }

            public double copy$default$1$mcD$sp()
            {
                return _1();
            }

            public long copy$default$2()
            {
                return copy$default$2$mcJ$sp();
            }

            public long copy$default$2$mcJ$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToLong(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToDouble(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToLong(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToDouble(_1());
            }

            public final double _1$mcD$sp;
            public final long _2$mcJ$sp;

            public mcDJ.sp(double _1$mcD$sp, long _2$mcJ$sp)
            {
                this._1$mcD$sp = _1$mcD$sp;
                this._2$mcJ$sp = _2$mcJ$sp;
                super(null, null);
                Product2.mcDJ.sp.class.$init$(this);
            }
        }

        return new mcDJ.sp(_1, _2);
    }

    public Tuple2 copy$mIZc$sp(int _1, boolean _2)
    {
        return new mcIZ.sp(_1, _2);
    }

    public Tuple2 copy$mICc$sp(int _1, char _2)
    {
        return new mcIC.sp(_1, _2);
    }

    public Tuple2 copy$mIDc$sp(int _1, double _2)
    {
        return new mcID.sp(_1, _2);
    }

    public Tuple2 copy$mIIc$sp(int _1, int _2)
    {
        class mcII.sp extends Tuple2
            implements Product2.mcII.sp
        {

            public int _1$mcI$sp()
            {
                return _1$mcI$sp;
            }

            public int _1()
            {
                return _1$mcI$sp();
            }

            public int _2$mcI$sp()
            {
                return _2$mcI$sp;
            }

            public int _2()
            {
                return _2$mcI$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcII$sp();
            }

            public Tuple2 swap$mcII$sp()
            {
                return new mcII.sp(_2(), _1());
            }

            public int copy$default$1()
            {
                return copy$default$1$mcI$sp();
            }

            public int copy$default$1$mcI$sp()
            {
                return _1();
            }

            public int copy$default$2()
            {
                return copy$default$2$mcI$sp();
            }

            public int copy$default$2$mcI$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToInteger(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToInteger(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToInteger(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToInteger(_1());
            }

            public final int _1$mcI$sp;
            public final int _2$mcI$sp;

            public mcII.sp(int _1$mcI$sp, int _2$mcI$sp)
            {
                this._1$mcI$sp = _1$mcI$sp;
                this._2$mcI$sp = _2$mcI$sp;
                super(null, null);
                Product2.mcII.sp.class.$init$(this);
            }
        }

        return new mcII.sp(_1, _2);
    }

    public Tuple2 copy$mIJc$sp(int _1, long _2)
    {
        class mcIJ.sp extends Tuple2
            implements Product2.mcIJ.sp
        {

            public int _1$mcI$sp()
            {
                return _1$mcI$sp;
            }

            public int _1()
            {
                return _1$mcI$sp();
            }

            public long _2$mcJ$sp()
            {
                return _2$mcJ$sp;
            }

            public long _2()
            {
                return _2$mcJ$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcIJ$sp();
            }

            public Tuple2 swap$mcIJ$sp()
            {
                class mcJI.sp extends Tuple2
                    implements Product2.mcJI.sp
                {

                    public long _1$mcJ$sp()
                    {
                        return _1$mcJ$sp;
                    }

                    public long _1()
                    {
                        return _1$mcJ$sp();
                    }

                    public int _2$mcI$sp()
                    {
                        return _2$mcI$sp;
                    }

                    public int _2()
                    {
                        return _2$mcI$sp();
                    }

                    public Tuple2 swap()
                    {
                        return swap$mcJI$sp();
                    }

                    public Tuple2 swap$mcJI$sp()
                    {
                        return new mcIJ.sp(_2(), _1());
                    }

                    public long copy$default$1()
                    {
                        return copy$default$1$mcJ$sp();
                    }

                    public long copy$default$1$mcJ$sp()
                    {
                        return _1();
                    }

                    public int copy$default$2()
                    {
                        return copy$default$2$mcI$sp();
                    }

                    public int copy$default$2$mcI$sp()
                    {
                        return _2();
                    }

                    public boolean specInstance$()
                    {
                        return true;
                    }

                    public volatile Object copy$default$2()
                    {
                        return BoxesRunTime.boxToInteger(copy$default$2());
                    }

                    public volatile Object copy$default$1()
                    {
                        return BoxesRunTime.boxToLong(copy$default$1());
                    }

                    public volatile Object _2()
                    {
                        return BoxesRunTime.boxToInteger(_2());
                    }

                    public volatile Object _1()
                    {
                        return BoxesRunTime.boxToLong(_1());
                    }

                    public final long _1$mcJ$sp;
                    public final int _2$mcI$sp;

                        public mcJI.sp(long _1$mcJ$sp, int _2$mcI$sp)
                        {
                            this._1$mcJ$sp = _1$mcJ$sp;
                            this._2$mcI$sp = _2$mcI$sp;
                            super(null, null);
                            Product2.mcJI.sp.class.$init$(this);
                        }
                }

                return new mcJI.sp(_2(), _1());
            }

            public int copy$default$1()
            {
                return copy$default$1$mcI$sp();
            }

            public int copy$default$1$mcI$sp()
            {
                return _1();
            }

            public long copy$default$2()
            {
                return copy$default$2$mcJ$sp();
            }

            public long copy$default$2$mcJ$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToLong(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToInteger(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToLong(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToInteger(_1());
            }

            public final int _1$mcI$sp;
            public final long _2$mcJ$sp;

            public mcIJ.sp(int _1$mcI$sp, long _2$mcJ$sp)
            {
                this._1$mcI$sp = _1$mcI$sp;
                this._2$mcJ$sp = _2$mcJ$sp;
                super(null, null);
                Product2.mcIJ.sp.class.$init$(this);
            }
        }

        return new mcIJ.sp(_1, _2);
    }

    public Tuple2 copy$mJZc$sp(long _1, boolean _2)
    {
        return new mcJZ.sp(_1, _2);
    }

    public Tuple2 copy$mJCc$sp(long _1, char _2)
    {
        return new mcJC.sp(_1, _2);
    }

    public Tuple2 copy$mJDc$sp(long _1, double _2)
    {
        return new mcJD.sp(_1, _2);
    }

    public Tuple2 copy$mJIc$sp(long _1, int _2)
    {
        return new mcJI.sp(_1, _2);
    }

    public Tuple2 copy$mJJc$sp(long _1, long _2)
    {
        class mcJJ.sp extends Tuple2
            implements Product2.mcJJ.sp
        {

            public long _1$mcJ$sp()
            {
                return _1$mcJ$sp;
            }

            public long _1()
            {
                return _1$mcJ$sp();
            }

            public long _2$mcJ$sp()
            {
                return _2$mcJ$sp;
            }

            public long _2()
            {
                return _2$mcJ$sp();
            }

            public Tuple2 swap()
            {
                return swap$mcJJ$sp();
            }

            public Tuple2 swap$mcJJ$sp()
            {
                return new mcJJ.sp(_2(), _1());
            }

            public long copy$default$1()
            {
                return copy$default$1$mcJ$sp();
            }

            public long copy$default$1$mcJ$sp()
            {
                return _1();
            }

            public long copy$default$2()
            {
                return copy$default$2$mcJ$sp();
            }

            public long copy$default$2$mcJ$sp()
            {
                return _2();
            }

            public boolean specInstance$()
            {
                return true;
            }

            public volatile Object copy$default$2()
            {
                return BoxesRunTime.boxToLong(copy$default$2());
            }

            public volatile Object copy$default$1()
            {
                return BoxesRunTime.boxToLong(copy$default$1());
            }

            public volatile Object _2()
            {
                return BoxesRunTime.boxToLong(_2());
            }

            public volatile Object _1()
            {
                return BoxesRunTime.boxToLong(_1());
            }

            public final long _1$mcJ$sp;
            public final long _2$mcJ$sp;

            public mcJJ.sp(long _1$mcJ$sp, long _2$mcJ$sp)
            {
                this._1$mcJ$sp = _1$mcJ$sp;
                this._2$mcJ$sp = _2$mcJ$sp;
                super(null, null);
                Product2.mcJJ.sp.class.$init$(this);
            }
        }

        return new mcJJ.sp(_1, _2);
    }

    public boolean copy$default$1$mcZ$sp()
    {
        return BoxesRunTime.unboxToBoolean(copy$default$1());
    }

    public char copy$default$1$mcC$sp()
    {
        return BoxesRunTime.unboxToChar(copy$default$1());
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

    public boolean copy$default$2$mcZ$sp()
    {
        return BoxesRunTime.unboxToBoolean(copy$default$2());
    }

    public char copy$default$2$mcC$sp()
    {
        return BoxesRunTime.unboxToChar(copy$default$2());
    }

    public double copy$default$2$mcD$sp()
    {
        return BoxesRunTime.unboxToDouble(copy$default$2());
    }

    public int copy$default$2$mcI$sp()
    {
        return BoxesRunTime.unboxToInt(copy$default$2());
    }

    public long copy$default$2$mcJ$sp()
    {
        return BoxesRunTime.unboxToLong(copy$default$2());
    }

    public boolean specInstance$()
    {
        return false;
    }

    public Tuple2(Object _1, Object _2)
    {
        this._1 = _1;
        this._2 = _2;
        super();
        Product.class.$init$(this);
        Product2.class.$init$(this);
    }

    public final Object _1;
    public final Object _2;
}
