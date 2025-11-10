// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OffsetPosition.scala

package scala.util.parsing.input;

import scala.*;
import scala.collection.Iterator;
import scala.collection.TraversableOnce;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.util.parsing.input:
//            Position, OffsetPosition$

public class OffsetPosition
    implements Position, Product, Serializable
{

    public static Function1 tupled()
    {
        return OffsetPosition$.MODULE$.tupled();
    }

    public static Function1 curried()
    {
        return OffsetPosition$.MODULE$.curried();
    }

    private int[] index$lzycompute()
    {
        OffsetPosition offsetposition = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            ObjectRef lineStarts = new ObjectRef(new ArrayBuffer());
            ((ArrayBuffer)lineStarts.elem).$plus$eq(BoxesRunTime.boxToInteger(0));
            Predef$ predef$ = Predef$.MODULE$;
            int i = source().length();
            Range$ range$ = Range$.MODULE$;
            Serializable serializable = new Serializable(lineStarts) {

                public final Object apply(int i)
                {
                    return $outer.source().charAt(i) != '\n' ? BoxedUnit.UNIT : ((ArrayBuffer)lineStarts$1.elem).$plus$eq(BoxesRunTime.boxToInteger(i + 1));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                public final OffsetPosition $outer;
                public final ObjectRef lineStarts$1;

            public 
            {
                if(OffsetPosition.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = OffsetPosition.this;
                    this.lineStarts$1 = lineStarts$1;
                    super();
                    return;
                }
            }
            }
;
            Range range = new Range(0, i, 1);
            if(range.validateRangeBoundaries(serializable))
            {
                int i1 = range.start();
                int terminal1 = range.terminalElement();
                int step1 = range.step();
                for(; i1 != terminal1; i1 += step1)
                {
                    int j = i1;
                    int k = j;
                    source().charAt(k) != '\n' ? BoxedUnit.UNIT : ((ArrayBuffer)lineStarts.elem).$plus$eq(BoxesRunTime.boxToInteger(k + 1));
                }

            }
            ((ArrayBuffer)lineStarts.elem).$plus$eq(BoxesRunTime.boxToInteger(source().length()));
            index = (int[])((ArrayBuffer)lineStarts.elem).toArray(ClassTag$.MODULE$.Int());
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return index;
        offsetposition;
        JVM INSTR monitorexit ;
        throw ;
    }

    public String longString()
    {
        return Position.class.longString(this);
    }

    public CharSequence source()
    {
        return source;
    }

    public int offset()
    {
        return offset;
    }

    private int[] index()
    {
        return bitmap$0 ? index : index$lzycompute();
    }

    public int line()
    {
        int lo = 0;
        for(int hi = index().length - 1; lo + 1 < hi;)
        {
            int mid = (hi + lo) / 2;
            if(offset() < index()[mid])
                hi = mid;
            else
                lo = mid;
        }

        return lo + 1;
    }

    public int column()
    {
        return (offset() - index()[line() - 1]) + 1;
    }

    public String lineContents()
    {
        return source().subSequence(index()[line() - 1], index()[line()]).toString();
    }

    public String toString()
    {
        return (new StringBuilder()).append(line()).append(".").append(BoxesRunTime.boxToInteger(column())).toString();
    }

    public boolean $less(Position that)
    {
        boolean flag;
        if(that instanceof OffsetPosition)
        {
            OffsetPosition offsetposition = (OffsetPosition)that;
            flag = offset() < offsetposition.offset();
        } else
        {
            flag = line() < that.line() || line() == that.line() && column() < that.column();
        }
        return flag;
    }

    public OffsetPosition copy(CharSequence source, int offset)
    {
        return new OffsetPosition(source, offset);
    }

    public CharSequence copy$default$1()
    {
        return source();
    }

    public int copy$default$2()
    {
        return offset();
    }

    public String productPrefix()
    {
        return "OffsetPosition";
    }

    public int productArity()
    {
        return 2;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 1: default 24
    //                   0 49
    //                   1 39;
           goto _L1 _L2 _L3
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
        BoxesRunTime.boxToInteger(offset());
          goto _L4
_L2:
        source();
_L4:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof OffsetPosition;
    }

    public int hashCode()
    {
        return Statics.finalizeHash(Statics.mix(Statics.mix(0xcafebabe, Statics.anyHash(source())), offset()), 2);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof OffsetPosition)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        CharSequence charsequence;
        OffsetPosition offsetposition;
        CharSequence charsequence1;
        offsetposition = (OffsetPosition)x$1;
        charsequence1 = source();
        charsequence1;
        charsequence1;
        charsequence = offsetposition.source();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(charsequence == null) goto _L8; else goto _L7
_L6:
        charsequence;
        equals();
        JVM INSTR ifeq 83;
           goto _L8 _L7
_L8:
        if(offset() != offsetposition.offset() || !offsetposition.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public OffsetPosition(CharSequence source, int offset)
    {
        this.source = source;
        this.offset = offset;
        super();
        Position.class.$init$(this);
        scala.Product.class.$init$(this);
    }

    private final CharSequence source;
    private final int offset;
    private int index[];
    private volatile boolean bitmap$0;
}
