// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LowPriorityImplicits.scala

package scala;

import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.IndexedSeq$;
import scala.collection.immutable.WrappedString;
import scala.collection.mutable.Builder;
import scala.collection.mutable.WrappedArray;
import scala.collection.mutable.WrappedArray$;
import scala.runtime.BoxedUnit;
import scala.runtime.Null$;
import scala.sys.package$;

public class LowPriorityImplicits
{

    public byte byteWrapper(byte x)
    {
        return x;
    }

    public short shortWrapper(short x)
    {
        return x;
    }

    public int intWrapper(int x)
    {
        return x;
    }

    public char charWrapper(char c)
    {
        return c;
    }

    public long longWrapper(long x)
    {
        return x;
    }

    public float floatWrapper(float x)
    {
        return x;
    }

    public double doubleWrapper(double x)
    {
        return x;
    }

    public boolean booleanWrapper(boolean x)
    {
        return x;
    }

    public byte Byte2byteNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public short Short2shortNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public char Character2charNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public int Integer2intNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public long Long2longNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public float Float2floatNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public double Double2doubleNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public boolean Boolean2booleanNullConflict(Null$ x)
    {
        throw package$.MODULE$.error("value error");
    }

    public WrappedArray genericWrapArray(Object xs)
    {
        return xs != null ? WrappedArray$.MODULE$.make(xs) : null;
    }

    public WrappedArray wrapRefArray(Object xs[])
    {
        return ((WrappedArray) (xs != null ? xs.length != 0 ? new scala.collection.mutable.WrappedArray.ofRef(xs) : WrappedArray$.MODULE$.empty() : null));
    }

    public WrappedArray wrapIntArray(int xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofInt(xs);
    }

    public WrappedArray wrapDoubleArray(double xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofDouble(xs);
    }

    public WrappedArray wrapLongArray(long xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofLong(xs);
    }

    public WrappedArray wrapFloatArray(float xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofFloat(xs);
    }

    public WrappedArray wrapCharArray(char xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofChar(xs);
    }

    public WrappedArray wrapByteArray(byte xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofByte(xs);
    }

    public WrappedArray wrapShortArray(short xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofShort(xs);
    }

    public WrappedArray wrapBooleanArray(boolean xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofBoolean(xs);
    }

    public WrappedArray wrapUnitArray(BoxedUnit xs[])
    {
        return xs == null ? null : new scala.collection.mutable.WrappedArray.ofUnit(xs);
    }

    public WrappedString wrapString(String s)
    {
        return s == null ? null : new WrappedString(s);
    }

    public String unwrapString(WrappedString ws)
    {
        return ws == null ? null : ws.self();
    }

    public CanBuildFrom fallbackStringCanBuildFrom()
    {
        return new CanBuildFrom() {

            public Builder apply(String from)
            {
                return IndexedSeq$.MODULE$.newBuilder();
            }

            public Builder apply()
            {
                return IndexedSeq$.MODULE$.newBuilder();
            }

            public volatile Builder apply(Object from)
            {
                return apply((String)from);
            }

        }
;
    }

    public LowPriorityImplicits()
    {
    }
}
