// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedArray.scala

package scala.collection.mutable;

import scala.MatchError;
import scala.Serializable;
import scala.collection.generic.CanBuildFrom;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            WrappedArray, ArrayBuffer, Builder, ArrayBuilder$

public final class WrappedArray$
{

    private WrappedArray.ofRef EmptyWrappedArray()
    {
        return EmptyWrappedArray;
    }

    public WrappedArray empty()
    {
        return EmptyWrappedArray();
    }

    public WrappedArray make(Object x)
    {
label0:
        {
            Object obj;
            if(x == null)
                obj = null;
            else
            if(x instanceof Object[])
            {
                Object aobj[] = (Object[])x;
                obj = new WrappedArray.ofRef(aobj);
            } else
            if(x instanceof int[])
            {
                int ai[] = (int[])x;
                obj = new WrappedArray.ofInt(ai);
            } else
            if(x instanceof double[])
            {
                double ad[] = (double[])x;
                obj = new WrappedArray.ofDouble(ad);
            } else
            if(x instanceof long[])
            {
                long al[] = (long[])x;
                obj = new WrappedArray.ofLong(al);
            } else
            if(x instanceof float[])
            {
                float af[] = (float[])x;
                obj = new WrappedArray.ofFloat(af);
            } else
            if(x instanceof char[])
            {
                char ac[] = (char[])x;
                obj = new WrappedArray.ofChar(ac);
            } else
            if(x instanceof byte[])
            {
                byte abyte0[] = (byte[])x;
                obj = new WrappedArray.ofByte(abyte0);
            } else
            if(x instanceof short[])
            {
                short aword0[] = (short[])x;
                obj = new WrappedArray.ofShort(aword0);
            } else
            if(x instanceof boolean[])
            {
                boolean aflag[] = (boolean[])x;
                obj = new WrappedArray.ofBoolean(aflag);
            } else
            {
                if(!(x instanceof scala.runtime.BoxedUnit[]))
                    break label0;
                scala.runtime.BoxedUnit aboxedunit[] = (scala.runtime.BoxedUnit[])x;
                obj = new WrappedArray.ofUnit(aboxedunit);
            }
            return ((WrappedArray) (obj));
        }
        throw new MatchError(x);
    }

    public CanBuildFrom canBuildFrom(ClassTag m)
    {
        return new CanBuildFrom(m) {

            public Builder apply(WrappedArray from)
            {
                return ArrayBuilder$.MODULE$.make(m$1).mapResult(new Serializable() {

                    public final WrappedArray apply(Object x)
                    {
                        return WrappedArray$.MODULE$.make(x);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public Builder apply()
            {
                return ArrayBuilder$.MODULE$.make(m$1).mapResult(new Serializable() {

                    public final WrappedArray apply(Object x)
                    {
                        return WrappedArray$.MODULE$.make(x);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public volatile Builder apply(Object from)
            {
                return apply((WrappedArray)from);
            }

            private final ClassTag m$1;

            public 
            {
                this.m$1 = m$1;
                super();
            }
        }
;
    }

    public Builder newBuilder()
    {
        return new ArrayBuffer();
    }

    private WrappedArray$()
    {
    }

    public static final WrappedArray$ MODULE$ = this;
    private final WrappedArray.ofRef EmptyWrappedArray = new WrappedArray.ofRef(new Object[0]);

    static 
    {
        new WrappedArray$();
    }
}
