// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedArray.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ParArray$;
import scala.reflect.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, IndexedSeq, ArrayLike, WrappedArray$, 
//            WrappedArrayBuilder, IndexedSeqLike, IndexedSeqView, Buffer, 
//            Builder, Traversable, Iterable, Seq, 
//            ArrayBuilder$

public abstract class WrappedArray extends AbstractSeq
    implements scala.collection.mutable.IndexedSeq, ArrayLike, CustomParallelizable
{
    public static class ofRef extends WrappedArray
        implements Serializable
    {

        private ClassTag elemTag$lzycompute()
        {
            ofRef ofref = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                elemTag = ClassTag$.MODULE$.apply(ScalaRunTime$.MODULE$.arrayElementClass(((Object) (array())).getClass()));
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return elemTag;
            ofref;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Object[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return bitmap$0 ? elemTag : elemTag$lzycompute();
        }

        public int length()
        {
            return array().length;
        }

        public Object apply(int index)
        {
            return array()[index];
        }

        public void update(int index, Object elem)
        {
            array()[index] = elem;
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public volatile Object array()
        {
            return ((Object) (array()));
        }

        private final Object array[];
        private ClassTag elemTag;
        private volatile boolean bitmap$0;

        public ofRef(Object array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofInt extends WrappedArray
        implements Serializable
    {

        public int[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Int();
        }

        public int length()
        {
            return array().length;
        }

        public int apply(int index)
        {
            return apply$mcII$sp(index);
        }

        public void update(int index, int elem)
        {
            array()[index] = elem;
        }

        public int apply$mcII$sp(int index)
        {
            return array()[index];
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToInt(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToInteger(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final int array[];

        public ofInt(int array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofByte extends WrappedArray
        implements Serializable
    {

        public byte[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Byte();
        }

        public int length()
        {
            return array().length;
        }

        public byte apply(int index)
        {
            return array()[index];
        }

        public void update(int index, byte elem)
        {
            array()[index] = elem;
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToByte(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToByte(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToByte(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final byte array[];

        public ofByte(byte array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofChar extends WrappedArray
        implements Serializable
    {

        public char[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Char();
        }

        public int length()
        {
            return array().length;
        }

        public char apply(int index)
        {
            return array()[index];
        }

        public void update(int index, char elem)
        {
            array()[index] = elem;
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToChar(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToCharacter(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToCharacter(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final char array[];

        public ofChar(char array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofLong extends WrappedArray
        implements Serializable
    {

        public long[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Long();
        }

        public int length()
        {
            return array().length;
        }

        public long apply(int index)
        {
            return apply$mcJI$sp(index);
        }

        public void update(int index, long elem)
        {
            array()[index] = elem;
        }

        public long apply$mcJI$sp(int index)
        {
            return array()[index];
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToLong(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToLong(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToLong(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final long array[];

        public ofLong(long array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofUnit extends WrappedArray
        implements Serializable
    {

        public BoxedUnit[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Unit();
        }

        public int length()
        {
            return array().length;
        }

        public void apply(int index)
        {
            apply$mcVI$sp(index);
        }

        public void update(int index, BoxedUnit elem)
        {
            array()[index] = elem;
        }

        public void apply$mcVI$sp(int index)
        {
            BoxedUnit _tmp = array()[index];
        }

        public volatile void update(int index, Object elem)
        {
            update(index, (BoxedUnit)elem);
        }

        public volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public volatile Object apply(int index)
        {
            apply(index);
            return BoxedUnit.UNIT;
        }

        public volatile Object array()
        {
            return array();
        }

        private final BoxedUnit array[];

        public ofUnit(BoxedUnit array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofShort extends WrappedArray
        implements Serializable
    {

        public short[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Short();
        }

        public int length()
        {
            return array().length;
        }

        public short apply(int index)
        {
            return array()[index];
        }

        public void update(int index, short elem)
        {
            array()[index] = elem;
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToShort(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToShort(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToShort(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final short array[];

        public ofShort(short array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofFloat extends WrappedArray
        implements Serializable
    {

        public float[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Float();
        }

        public int length()
        {
            return array().length;
        }

        public float apply(int index)
        {
            return apply$mcFI$sp(index);
        }

        public void update(int index, float elem)
        {
            array()[index] = elem;
        }

        public float apply$mcFI$sp(int index)
        {
            return array()[index];
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToFloat(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToFloat(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToFloat(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final float array[];

        public ofFloat(float array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofDouble extends WrappedArray
        implements Serializable
    {

        public double[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Double();
        }

        public int length()
        {
            return array().length;
        }

        public double apply(int index)
        {
            return apply$mcDI$sp(index);
        }

        public void update(int index, double elem)
        {
            array()[index] = elem;
        }

        public double apply$mcDI$sp(int index)
        {
            return array()[index];
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToDouble(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToDouble(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToDouble(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final double array[];

        public ofDouble(double array[])
        {
            this.array = array;
            super();
        }
    }

    public static class ofBoolean extends WrappedArray
        implements Serializable
    {

        public boolean[] array()
        {
            return array;
        }

        public ClassTag elemTag()
        {
            return ClassTag$.MODULE$.Boolean();
        }

        public int length()
        {
            return array().length;
        }

        public boolean apply(int index)
        {
            return apply$mcZI$sp(index);
        }

        public void update(int index, boolean elem)
        {
            array()[index] = elem;
        }

        public boolean apply$mcZI$sp(int index)
        {
            return array()[index];
        }

        public volatile void update(int index, Object elem)
        {
            update(index, BoxesRunTime.unboxToBoolean(elem));
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public volatile Object apply(int index)
        {
            return BoxesRunTime.boxToBoolean(apply(index));
        }

        public volatile Object array()
        {
            return array();
        }

        private final boolean array[];

        public ofBoolean(boolean array[])
        {
            this.array = array;
            super();
        }
    }


    public static CanBuildFrom canBuildFrom(ClassTag classtag)
    {
        return WrappedArray$.MODULE$.canBuildFrom(classtag);
    }

    public static WrappedArray make(Object obj)
    {
        return WrappedArray$.MODULE$.make(obj);
    }

    public static WrappedArray empty()
    {
        return WrappedArray$.MODULE$.empty();
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public IndexedSeq deep()
    {
        return ArrayLike.class.deep(this);
    }

    public Object scala$collection$IndexedSeqOptimized$$super$reduceLeft(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceLeft(this, op);
    }

    public Object scala$collection$IndexedSeqOptimized$$super$reduceRight(Function2 op)
    {
        return scala.collection.IterableLike.class.reduceRight(this, op);
    }

    public Object scala$collection$IndexedSeqOptimized$$super$zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.IterableLike.class.zip(this, that, bf);
    }

    public Object scala$collection$IndexedSeqOptimized$$super$head()
    {
        return scala.collection.IterableLike.class.head(this);
    }

    public Object scala$collection$IndexedSeqOptimized$$super$tail()
    {
        return scala.collection.TraversableLike.class.tail(this);
    }

    public Object scala$collection$IndexedSeqOptimized$$super$last()
    {
        return scala.collection.TraversableLike.class.last(this);
    }

    public Object scala$collection$IndexedSeqOptimized$$super$init()
    {
        return scala.collection.TraversableLike.class.init(this);
    }

    public boolean scala$collection$IndexedSeqOptimized$$super$sameElements(GenIterable that)
    {
        return scala.collection.IterableLike.class.sameElements(this, that);
    }

    public boolean scala$collection$IndexedSeqOptimized$$super$endsWith(GenSeq that)
    {
        return scala.collection.SeqLike.class.endsWith(this, that);
    }

    public boolean isEmpty()
    {
        return scala.collection.IndexedSeqOptimized.class.isEmpty(this);
    }

    public void foreach(Function1 f)
    {
        scala.collection.IndexedSeqOptimized.class.foreach(this, f);
    }

    public boolean forall(Function1 p)
    {
        return scala.collection.IndexedSeqOptimized.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return scala.collection.IndexedSeqOptimized.class.exists(this, p);
    }

    public Option find(Function1 p)
    {
        return scala.collection.IndexedSeqOptimized.class.find(this, p);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return scala.collection.IndexedSeqOptimized.class.foldLeft(this, z, op);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return scala.collection.IndexedSeqOptimized.class.foldRight(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return scala.collection.IndexedSeqOptimized.class.reduceLeft(this, op);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.IndexedSeqOptimized.class.reduceRight(this, op);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.IndexedSeqOptimized.class.zip(this, that, bf);
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return scala.collection.IndexedSeqOptimized.class.zipWithIndex(this, bf);
    }

    public Object slice(int from, int until)
    {
        return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
    }

    public Object head()
    {
        return scala.collection.IndexedSeqOptimized.class.head(this);
    }

    public Object tail()
    {
        return scala.collection.IndexedSeqOptimized.class.tail(this);
    }

    public Object last()
    {
        return scala.collection.IndexedSeqOptimized.class.last(this);
    }

    public Object init()
    {
        return scala.collection.IndexedSeqOptimized.class.init(this);
    }

    public Object take(int n)
    {
        return scala.collection.IndexedSeqOptimized.class.take(this, n);
    }

    public Object drop(int n)
    {
        return scala.collection.IndexedSeqOptimized.class.drop(this, n);
    }

    public Object takeRight(int n)
    {
        return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
    }

    public Object dropRight(int n)
    {
        return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
    }

    public Tuple2 splitAt(int n)
    {
        return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
    }

    public Object takeWhile(Function1 p)
    {
        return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
    }

    public Object dropWhile(Function1 p)
    {
        return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
    }

    public Tuple2 span(Function1 p)
    {
        return scala.collection.IndexedSeqOptimized.class.span(this, p);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.IndexedSeqOptimized.class.copyToArray(this, xs, start, len);
    }

    public int lengthCompare(int len)
    {
        return scala.collection.IndexedSeqOptimized.class.lengthCompare(this, len);
    }

    public int segmentLength(Function1 p, int from)
    {
        return scala.collection.IndexedSeqOptimized.class.segmentLength(this, p, from);
    }

    public int indexWhere(Function1 p, int from)
    {
        return scala.collection.IndexedSeqOptimized.class.indexWhere(this, p, from);
    }

    public int lastIndexWhere(Function1 p, int end)
    {
        return scala.collection.IndexedSeqOptimized.class.lastIndexWhere(this, p, end);
    }

    public Object reverse()
    {
        return scala.collection.IndexedSeqOptimized.class.reverse(this);
    }

    public Iterator reverseIterator()
    {
        return scala.collection.IndexedSeqOptimized.class.reverseIterator(this);
    }

    public boolean startsWith(GenSeq that, int offset)
    {
        return scala.collection.IndexedSeqOptimized.class.startsWith(this, that, offset);
    }

    public boolean endsWith(GenSeq that)
    {
        return scala.collection.IndexedSeqOptimized.class.endsWith(this, that);
    }

    public GenericCompanion companion()
    {
        return IndexedSeq.class.companion(this);
    }

    public scala.collection.mutable.IndexedSeq seq()
    {
        return IndexedSeq.class.seq(this);
    }

    public IndexedSeqView view()
    {
        return IndexedSeqLike.class.view(this);
    }

    public IndexedSeqView view(int from, int until)
    {
        return IndexedSeqLike.class.view(this, from, until);
    }

    public int hashCode()
    {
        return scala.collection.IndexedSeqLike.class.hashCode(this);
    }

    public Iterator iterator()
    {
        return scala.collection.IndexedSeqLike.class.iterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.IndexedSeqLike.class.toBuffer(this);
    }

    public WrappedArray thisCollection()
    {
        return this;
    }

    public WrappedArray toCollection(WrappedArray repr)
    {
        return repr;
    }

    public abstract ClassTag elemTag();

    /**
     * @deprecated Method elemManifest is deprecated
     */

    public ClassTag elemManifest()
    {
        return Predef$.MODULE$.ClassManifest().fromClass(ScalaRunTime$.MODULE$.arrayElementClass(elemTag()));
    }

    public abstract int length();

    public abstract Object apply(int i);

    public abstract void update(int i, Object obj);

    public abstract Object array();

    public ParArray par()
    {
        return ParArray$.MODULE$.handoff(array());
    }

    private Class elementClass()
    {
        return ScalaRunTime$.MODULE$.arrayElementClass(array().getClass());
    }

    public Object toArray(ClassTag evidence$1)
    {
        Predef$ predef$ = Predef$.MODULE$;
        Class thatElementClass = ScalaRunTime$.MODULE$.arrayElementClass(evidence$1);
        return elementClass() != thatElementClass ? scala.collection.TraversableOnce.class.toArray(this, evidence$1) : array();
    }

    public String stringPrefix()
    {
        return "WrappedArray";
    }

    public WrappedArray clone()
    {
        return WrappedArray$.MODULE$.make(ScalaRunTime$.MODULE$.array_clone(array()));
    }

    public Builder newBuilder()
    {
        return new WrappedArrayBuilder(elemTag());
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile IterableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile SeqView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile IterableView view()
    {
        return view();
    }

    public volatile SeqView view()
    {
        return view();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Seq seq()
    {
        return seq();
    }

    public volatile IndexedSeq seq()
    {
        return seq();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Parallel par()
    {
        return par();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection((WrappedArray)repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection((WrappedArray)repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection((WrappedArray)repr);
    }

    public volatile IndexedSeq toCollection(Object repr)
    {
        return toCollection((WrappedArray)repr);
    }

    public volatile scala.collection.mutable.IndexedSeq toCollection(Object repr)
    {
        return toCollection((WrappedArray)repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile Seq thisCollection()
    {
        return thisCollection();
    }

    public volatile IndexedSeq thisCollection()
    {
        return thisCollection();
    }

    public volatile scala.collection.mutable.IndexedSeq thisCollection()
    {
        return thisCollection();
    }

    public WrappedArray()
    {
        scala.collection.IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        IndexedSeqLike.class.$init$(this);
        IndexedSeq.class.$init$(this);
        scala.collection.IndexedSeqOptimized.class.$init$(this);
        ArrayLike.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
    }

    // Unreferenced inner class scala/collection/mutable/WrappedArray$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements CanBuildFrom
    {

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

}
