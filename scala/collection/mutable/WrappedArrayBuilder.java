// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedArrayBuilder.scala

package scala.collection.mutable;

import scala.Array$;
import scala.Function1;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.reflect.ClassTag;
import scala.runtime.BoxedUnit;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.collection.mutable:
//            Builder, WrappedArray

public class WrappedArrayBuilder
    implements Builder
{

    public void sizeHint(TraversableLike coll)
    {
        Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return Builder.class.mapResult(this, f);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    /**
     * @deprecated Method manifest is deprecated
     */

    public ClassTag manifest()
    {
        return manifest;
    }

    private WrappedArray elems()
    {
        return elems;
    }

    private void elems_$eq(WrappedArray x$1)
    {
        elems = x$1;
    }

    private int capacity()
    {
        return capacity;
    }

    private void capacity_$eq(int x$1)
    {
        capacity = x$1;
    }

    private int size()
    {
        return size;
    }

    private void size_$eq(int x$1)
    {
        size = x$1;
    }

    private WrappedArray mkArray(int size)
    {
        Class runtimeClass = ScalaRunTime$.MODULE$.arrayElementClass(tag);
        Byte.TYPE;
        if(Byte.TYPE != null)
            break MISSING_BLOCK_LABEL_26;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_47;
        break MISSING_BLOCK_LABEL_33;
        runtimeClass;
        equals();
        JVM INSTR ifeq 47;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_33;
_L2:
        break MISSING_BLOCK_LABEL_47;
        Object obj;
        obj = new WrappedArray.ofByte(new byte[size]);
        break MISSING_BLOCK_LABEL_357;
        Short.TYPE;
        if(Short.TYPE != null)
            break MISSING_BLOCK_LABEL_62;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_83;
        break MISSING_BLOCK_LABEL_69;
        runtimeClass;
        equals();
        JVM INSTR ifeq 83;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_69;
_L4:
        break MISSING_BLOCK_LABEL_83;
        obj = new WrappedArray.ofShort(new short[size]);
        break MISSING_BLOCK_LABEL_357;
        Character.TYPE;
        if(Character.TYPE != null)
            break MISSING_BLOCK_LABEL_98;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_119;
        break MISSING_BLOCK_LABEL_105;
        runtimeClass;
        equals();
        JVM INSTR ifeq 119;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_105;
_L6:
        break MISSING_BLOCK_LABEL_119;
        obj = new WrappedArray.ofChar(new char[size]);
        break MISSING_BLOCK_LABEL_357;
        Integer.TYPE;
        if(Integer.TYPE != null)
            break MISSING_BLOCK_LABEL_134;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_155;
        break MISSING_BLOCK_LABEL_141;
        runtimeClass;
        equals();
        JVM INSTR ifeq 155;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_141;
_L8:
        break MISSING_BLOCK_LABEL_155;
        obj = new WrappedArray.ofInt(new int[size]);
        break MISSING_BLOCK_LABEL_357;
        Long.TYPE;
        if(Long.TYPE != null)
            break MISSING_BLOCK_LABEL_170;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_191;
        break MISSING_BLOCK_LABEL_177;
        runtimeClass;
        equals();
        JVM INSTR ifeq 191;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_177;
_L10:
        break MISSING_BLOCK_LABEL_191;
        obj = new WrappedArray.ofLong(new long[size]);
        break MISSING_BLOCK_LABEL_357;
        Float.TYPE;
        if(Float.TYPE != null)
            break MISSING_BLOCK_LABEL_206;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_227;
        break MISSING_BLOCK_LABEL_213;
        runtimeClass;
        equals();
        JVM INSTR ifeq 227;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_213;
_L12:
        break MISSING_BLOCK_LABEL_227;
        obj = new WrappedArray.ofFloat(new float[size]);
        break MISSING_BLOCK_LABEL_357;
        Double.TYPE;
        if(Double.TYPE != null)
            break MISSING_BLOCK_LABEL_242;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_263;
        break MISSING_BLOCK_LABEL_249;
        runtimeClass;
        equals();
        JVM INSTR ifeq 263;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_249;
_L14:
        break MISSING_BLOCK_LABEL_263;
        obj = new WrappedArray.ofDouble(new double[size]);
        break MISSING_BLOCK_LABEL_357;
        Boolean.TYPE;
        if(Boolean.TYPE != null)
            break MISSING_BLOCK_LABEL_278;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_299;
        break MISSING_BLOCK_LABEL_285;
        runtimeClass;
        equals();
        JVM INSTR ifeq 299;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_285;
_L16:
        break MISSING_BLOCK_LABEL_299;
        obj = new WrappedArray.ofBoolean(new boolean[size]);
        break MISSING_BLOCK_LABEL_357;
        Void.TYPE;
        if(Void.TYPE != null)
            break MISSING_BLOCK_LABEL_314;
        JVM INSTR pop ;
        if(runtimeClass != null)
            break MISSING_BLOCK_LABEL_336;
        break MISSING_BLOCK_LABEL_321;
        runtimeClass;
        equals();
        JVM INSTR ifeq 336;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_321;
_L18:
        break MISSING_BLOCK_LABEL_336;
        obj = new WrappedArray.ofUnit(new BoxedUnit[size]);
        break MISSING_BLOCK_LABEL_357;
        obj = new WrappedArray.ofRef((Object[])tag.newArray(size));
        if(size() > 0)
            Array$.MODULE$.copy(elems().array(), 0, ((WrappedArray) (obj)).array(), 0, size());
        return ((WrappedArray) (obj));
    }

    private void resize(int size)
    {
        elems_$eq(mkArray(size));
        capacity_$eq(size);
    }

    public void sizeHint(int size)
    {
        if(capacity() < size)
            resize(size);
    }

    private void ensureSize(int size)
    {
        if(capacity() < size)
        {
            int newsize;
            for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
            resize(newsize);
        }
    }

    public WrappedArrayBuilder $plus$eq(Object elem)
    {
        ensureSize(size() + 1);
        elems().update(size(), elem);
        size_$eq(size() + 1);
        return this;
    }

    public void clear()
    {
        size_$eq(0);
    }

    public WrappedArray result()
    {
        return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public WrappedArrayBuilder(ClassTag tag)
    {
        this.tag = tag;
        super();
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        manifest = tag;
        capacity = 0;
        size = 0;
    }

    private final ClassTag tag;
    private final ClassTag manifest;
    private WrappedArray elems;
    private int capacity;
    private int size;
}
