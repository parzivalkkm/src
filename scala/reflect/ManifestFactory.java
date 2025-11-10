// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Manifest.scala

package scala.reflect;

import scala.None$;
import scala.Option;
import scala.collection.Seq;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.*;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.reflect:
//            ManifestFactory$, Manifest, AnyValManifest, ClassTag, 
//            ClassManifestDeprecatedApis, package$

public final class ManifestFactory
{
    public static abstract class PhantomManifest extends ClassTypeManifest
    {

        public String toString()
        {
            return toString;
        }

        public boolean equals(Object that)
        {
            return this == that;
        }

        public int hashCode()
        {
            return hashCode;
        }

        private final String toString;
        private final int hashCode = System.identityHashCode(this);

        public PhantomManifest(Class _runtimeClass, String toString)
        {
            this.toString = toString;
            super(None$.MODULE$, _runtimeClass, Nil$.MODULE$);
        }
    }

    public static class ClassTypeManifest
        implements Manifest
    {

        public Manifest arrayManifest()
        {
            return Manifest.class.arrayManifest(this);
        }

        public boolean canEqual(Object that)
        {
            return Manifest.class.canEqual(this, that);
        }

        public boolean equals(Object that)
        {
            return Manifest.class.equals(this, that);
        }

        public int hashCode()
        {
            return Manifest.class.hashCode(this);
        }

        public ClassTag wrap()
        {
            return ClassTag.class.wrap(this);
        }

        public Object newArray(int len)
        {
            return ClassTag.class.newArray(this, len);
        }

        public Option unapply(Object x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(byte x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(short x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(char x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(int x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(long x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(float x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(double x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(boolean x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(BoxedUnit x)
        {
            return ClassTag.class.unapply(this, x);
        }

        /**
         * @deprecated Method erasure is deprecated
         */

        public Class erasure()
        {
            return ClassManifestDeprecatedApis.class.erasure(this);
        }

        /**
         * @deprecated Method $less$colon$less is deprecated
         */

        public boolean $less$colon$less(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$less$colon$less(this, that);
        }

        /**
         * @deprecated Method $greater$colon$greater is deprecated
         */

        public boolean $greater$colon$greater(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$greater$colon$greater(this, that);
        }

        public Class arrayClass(Class tp)
        {
            return ClassManifestDeprecatedApis.class.arrayClass(this, tp);
        }

        /**
         * @deprecated Method newArray2 is deprecated
         */

        public Object[] newArray2(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray2(this, len);
        }

        /**
         * @deprecated Method newArray3 is deprecated
         */

        public Object[][] newArray3(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray3(this, len);
        }

        /**
         * @deprecated Method newArray4 is deprecated
         */

        public Object[][][] newArray4(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray4(this, len);
        }

        /**
         * @deprecated Method newArray5 is deprecated
         */

        public Object[][][][] newArray5(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray5(this, len);
        }

        /**
         * @deprecated Method newWrappedArray is deprecated
         */

        public WrappedArray newWrappedArray(int len)
        {
            return ClassManifestDeprecatedApis.class.newWrappedArray(this, len);
        }

        /**
         * @deprecated Method newArrayBuilder is deprecated
         */

        public ArrayBuilder newArrayBuilder()
        {
            return ClassManifestDeprecatedApis.class.newArrayBuilder(this);
        }

        public String argString()
        {
            return ClassManifestDeprecatedApis.class.argString(this);
        }

        public Class runtimeClass()
        {
            return runtimeClass;
        }

        public List typeArguments()
        {
            return typeArguments;
        }

        public String toString()
        {
            return (new StringBuilder()).append(prefix.isEmpty() ? "" : ((Object) ((new StringBuilder()).append(((ClassTag)prefix.get()).toString()).append("#").toString()))).append(erasure().isArray() ? "Array" : ((Object) (erasure().getName()))).append(argString()).toString();
        }

        public volatile ClassTag arrayManifest()
        {
            return arrayManifest();
        }

        private final Option prefix;
        private final Class runtimeClass;
        private final List typeArguments;

        public ClassTypeManifest(Option prefix, Class runtimeClass, List typeArguments)
        {
            this.prefix = prefix;
            this.runtimeClass = runtimeClass;
            this.typeArguments = typeArguments;
            super();
            ClassManifestDeprecatedApis.class.$init$(this);
            ClassTag.class.$init$(this);
            Manifest.class.$init$(this);
        }
    }

    public static class SingletonTypeManifest
        implements Manifest
    {

        private Class runtimeClass$lzycompute()
        {
            SingletonTypeManifest singletontypemanifest = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 1) == 0)
            {
                runtimeClass = value.getClass();
                bitmap$0 = (byte)(bitmap$0 | 1);
            }
            this;
            JVM INSTR monitorexit ;
            return runtimeClass;
            singletontypemanifest;
            JVM INSTR monitorexit ;
            throw ;
        }

        private String toString$lzycompute()
        {
            SingletonTypeManifest singletontypemanifest = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 2) == 0)
            {
                toString = (new StringBuilder()).append(value.toString()).append(".type").toString();
                bitmap$0 = (byte)(bitmap$0 | 2);
            }
            this;
            JVM INSTR monitorexit ;
            return toString;
            singletontypemanifest;
            JVM INSTR monitorexit ;
            throw ;
        }

        public List typeArguments()
        {
            return Manifest.class.typeArguments(this);
        }

        public Manifest arrayManifest()
        {
            return Manifest.class.arrayManifest(this);
        }

        public boolean canEqual(Object that)
        {
            return Manifest.class.canEqual(this, that);
        }

        public boolean equals(Object that)
        {
            return Manifest.class.equals(this, that);
        }

        public int hashCode()
        {
            return Manifest.class.hashCode(this);
        }

        public ClassTag wrap()
        {
            return ClassTag.class.wrap(this);
        }

        public Object newArray(int len)
        {
            return ClassTag.class.newArray(this, len);
        }

        public Option unapply(Object x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(byte x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(short x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(char x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(int x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(long x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(float x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(double x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(boolean x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(BoxedUnit x)
        {
            return ClassTag.class.unapply(this, x);
        }

        /**
         * @deprecated Method erasure is deprecated
         */

        public Class erasure()
        {
            return ClassManifestDeprecatedApis.class.erasure(this);
        }

        /**
         * @deprecated Method $less$colon$less is deprecated
         */

        public boolean $less$colon$less(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$less$colon$less(this, that);
        }

        /**
         * @deprecated Method $greater$colon$greater is deprecated
         */

        public boolean $greater$colon$greater(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$greater$colon$greater(this, that);
        }

        public Class arrayClass(Class tp)
        {
            return ClassManifestDeprecatedApis.class.arrayClass(this, tp);
        }

        /**
         * @deprecated Method newArray2 is deprecated
         */

        public Object[] newArray2(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray2(this, len);
        }

        /**
         * @deprecated Method newArray3 is deprecated
         */

        public Object[][] newArray3(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray3(this, len);
        }

        /**
         * @deprecated Method newArray4 is deprecated
         */

        public Object[][][] newArray4(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray4(this, len);
        }

        /**
         * @deprecated Method newArray5 is deprecated
         */

        public Object[][][][] newArray5(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray5(this, len);
        }

        /**
         * @deprecated Method newWrappedArray is deprecated
         */

        public WrappedArray newWrappedArray(int len)
        {
            return ClassManifestDeprecatedApis.class.newWrappedArray(this, len);
        }

        /**
         * @deprecated Method newArrayBuilder is deprecated
         */

        public ArrayBuilder newArrayBuilder()
        {
            return ClassManifestDeprecatedApis.class.newArrayBuilder(this);
        }

        public String argString()
        {
            return ClassManifestDeprecatedApis.class.argString(this);
        }

        public Class runtimeClass()
        {
            return (byte)(bitmap$0 & 1) != 0 ? runtimeClass : runtimeClass$lzycompute();
        }

        public String toString()
        {
            return (byte)(bitmap$0 & 2) != 0 ? toString : toString$lzycompute();
        }

        public volatile ClassTag arrayManifest()
        {
            return arrayManifest();
        }

        private final Object value;
        private Class runtimeClass;
        private String toString;
        private volatile byte bitmap$0;

        public SingletonTypeManifest(Object value)
        {
            this.value = value;
            super();
            ClassManifestDeprecatedApis.class.$init$(this);
            ClassTag.class.$init$(this);
            Manifest.class.$init$(this);
        }
    }


    public static Manifest intersectionType(Seq seq)
    {
        return ManifestFactory$.MODULE$.intersectionType(seq);
    }

    public static Manifest wildcardType(Manifest manifest, Manifest manifest1)
    {
        return ManifestFactory$.MODULE$.wildcardType(manifest, manifest1);
    }

    public static Manifest abstractType(Manifest manifest, String s, Class class1, Seq seq)
    {
        return ManifestFactory$.MODULE$.abstractType(manifest, s, class1, seq);
    }

    public static Manifest arrayType(Manifest manifest)
    {
        return ManifestFactory$.MODULE$.arrayType(manifest);
    }

    public static Manifest classType(Manifest manifest, Class class1, Seq seq)
    {
        return ManifestFactory$.MODULE$.classType(manifest, class1, seq);
    }

    public static Manifest classType(Class class1, Manifest manifest, Seq seq)
    {
        return ManifestFactory$.MODULE$.classType(class1, manifest, seq);
    }

    public static Manifest classType(Class class1)
    {
        return ManifestFactory$.MODULE$.classType(class1);
    }

    public static Manifest singleType(Object obj)
    {
        return ManifestFactory$.MODULE$.singleType(obj);
    }

    public static Manifest Nothing()
    {
        return ManifestFactory$.MODULE$.Nothing();
    }

    public static Manifest Null()
    {
        return ManifestFactory$.MODULE$.Null();
    }

    public static Manifest AnyVal()
    {
        return ManifestFactory$.MODULE$.AnyVal();
    }

    public static Manifest AnyRef()
    {
        return ManifestFactory$.MODULE$.AnyRef();
    }

    public static Manifest Object()
    {
        return ManifestFactory$.MODULE$.Object();
    }

    public static Manifest Any()
    {
        return ManifestFactory$.MODULE$.Any();
    }

    public static AnyValManifest Unit()
    {
        return ManifestFactory$.MODULE$.Unit();
    }

    public static AnyValManifest Boolean()
    {
        return ManifestFactory$.MODULE$.Boolean();
    }

    public static AnyValManifest Double()
    {
        return ManifestFactory$.MODULE$.Double();
    }

    public static AnyValManifest Float()
    {
        return ManifestFactory$.MODULE$.Float();
    }

    public static AnyValManifest Long()
    {
        return ManifestFactory$.MODULE$.Long();
    }

    public static AnyValManifest Int()
    {
        return ManifestFactory$.MODULE$.Int();
    }

    public static AnyValManifest Char()
    {
        return ManifestFactory$.MODULE$.Char();
    }

    public static AnyValManifest Short()
    {
        return ManifestFactory$.MODULE$.Short();
    }

    public static AnyValManifest Byte()
    {
        return ManifestFactory$.MODULE$.Byte();
    }

    public static List valueManifests()
    {
        return ManifestFactory$.MODULE$.valueManifests();
    }

    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$6

/* anonymous class */
    public static class .anon._cls6 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Byte.TYPE;
        }

        public byte[] newArray(int len)
        {
            return new byte[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofByte(new byte[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofByte();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Byte();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$7

/* anonymous class */
    public static class .anon._cls7 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Short.TYPE;
        }

        public short[] newArray(int len)
        {
            return new short[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofShort(new short[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofShort();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Short();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$8

/* anonymous class */
    public static class .anon._cls8 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Character.TYPE;
        }

        public char[] newArray(int len)
        {
            return new char[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofChar(new char[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofChar();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Char();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$9

/* anonymous class */
    public static class .anon._cls9 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Integer.TYPE;
        }

        public int[] newArray(int len)
        {
            return new int[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofInt(new int[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofInt();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Int();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends PhantomManifest
    {

        public Object[] newArray(int len)
        {
            return new Object[len];
        }

        public boolean $less$colon$less(ClassTag that)
        {
            return that == this;
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Any();
        }

        public volatile Object newArray(int len)
        {
            return ((Object) (newArray(len)));
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$2

/* anonymous class */
    public static class .anon._cls2 extends PhantomManifest
    {

        public Object[] newArray(int len)
        {
            return new Object[len];
        }

        public boolean $less$colon$less(ClassTag that)
        {
            return that == this || that == ManifestFactory$.MODULE$.Any();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Object();
        }

        public volatile Object newArray(int len)
        {
            return ((Object) (newArray(len)));
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$3

/* anonymous class */
    public static class .anon._cls3 extends PhantomManifest
    {

        public Object[] newArray(int len)
        {
            return new Object[len];
        }

        public boolean $less$colon$less(ClassTag that)
        {
            return that == this || that == ManifestFactory$.MODULE$.Any();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().AnyVal();
        }

        public volatile Object newArray(int len)
        {
            return ((Object) (newArray(len)));
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$4

/* anonymous class */
    public static class .anon._cls4 extends PhantomManifest
    {

        public Object[] newArray(int len)
        {
            return new Object[len];
        }

        public boolean $less$colon$less(ClassTag that)
        {
            return that != null && that != ManifestFactory$.MODULE$.Nothing() && !that.$less$colon$less(ManifestFactory$.MODULE$.AnyVal());
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Null();
        }

        public volatile Object newArray(int len)
        {
            return ((Object) (newArray(len)));
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$5

/* anonymous class */
    public static class .anon._cls5 extends PhantomManifest
    {

        public Object[] newArray(int len)
        {
            return new Object[len];
        }

        public boolean $less$colon$less(ClassTag that)
        {
            return that != null;
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Nothing();
        }

        public volatile Object newArray(int len)
        {
            return ((Object) (newArray(len)));
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$10

/* anonymous class */
    public static class .anon._cls10 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Long.TYPE;
        }

        public long[] newArray(int len)
        {
            return new long[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofLong(new long[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofLong();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Long();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$11

/* anonymous class */
    public static class .anon._cls11 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Float.TYPE;
        }

        public float[] newArray(int len)
        {
            return new float[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofFloat(new float[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofFloat();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Float();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$12

/* anonymous class */
    public static class .anon._cls12 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Double.TYPE;
        }

        public double[] newArray(int len)
        {
            return new double[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofDouble(new double[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofDouble();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Double();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$13

/* anonymous class */
    public static class .anon._cls13 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Boolean.TYPE;
        }

        public boolean[] newArray(int len)
        {
            return new boolean[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofBoolean(new boolean[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofBoolean();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Boolean();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$14

/* anonymous class */
    public static class .anon._cls14 extends AnyValManifest
    {

        public Class runtimeClass()
        {
            return Void.TYPE;
        }

        public BoxedUnit[] newArray(int len)
        {
            return new BoxedUnit[len];
        }

        public WrappedArray newWrappedArray(int len)
        {
            return new scala.collection.mutable.WrappedArray.ofUnit(new BoxedUnit[len]);
        }

        public ArrayBuilder newArrayBuilder()
        {
            return new scala.collection.mutable.ArrayBuilder.ofUnit();
        }

        private Object readResolve()
        {
            return package$.MODULE$.Manifest().Unit();
        }

        public volatile Object newArray(int len)
        {
            return newArray(len);
        }

    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$15

/* anonymous class */
    public static class .anon._cls15
        implements Manifest
    {

        public Manifest arrayManifest()
        {
            return Manifest.class.arrayManifest(this);
        }

        public boolean canEqual(Object that)
        {
            return Manifest.class.canEqual(this, that);
        }

        public boolean equals(Object that)
        {
            return Manifest.class.equals(this, that);
        }

        public int hashCode()
        {
            return Manifest.class.hashCode(this);
        }

        public ClassTag wrap()
        {
            return ClassTag.class.wrap(this);
        }

        public Object newArray(int len)
        {
            return ClassTag.class.newArray(this, len);
        }

        public Option unapply(Object x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(byte x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(short x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(char x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(int x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(long x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(float x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(double x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(boolean x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(BoxedUnit x)
        {
            return ClassTag.class.unapply(this, x);
        }

        /**
         * @deprecated Method erasure is deprecated
         */

        public Class erasure()
        {
            return ClassManifestDeprecatedApis.class.erasure(this);
        }

        /**
         * @deprecated Method $less$colon$less is deprecated
         */

        public boolean $less$colon$less(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$less$colon$less(this, that);
        }

        /**
         * @deprecated Method $greater$colon$greater is deprecated
         */

        public boolean $greater$colon$greater(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$greater$colon$greater(this, that);
        }

        public Class arrayClass(Class tp)
        {
            return ClassManifestDeprecatedApis.class.arrayClass(this, tp);
        }

        /**
         * @deprecated Method newArray2 is deprecated
         */

        public Object[] newArray2(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray2(this, len);
        }

        /**
         * @deprecated Method newArray3 is deprecated
         */

        public Object[][] newArray3(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray3(this, len);
        }

        /**
         * @deprecated Method newArray4 is deprecated
         */

        public Object[][][] newArray4(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray4(this, len);
        }

        /**
         * @deprecated Method newArray5 is deprecated
         */

        public Object[][][][] newArray5(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray5(this, len);
        }

        /**
         * @deprecated Method newWrappedArray is deprecated
         */

        public WrappedArray newWrappedArray(int len)
        {
            return ClassManifestDeprecatedApis.class.newWrappedArray(this, len);
        }

        /**
         * @deprecated Method newArrayBuilder is deprecated
         */

        public ArrayBuilder newArrayBuilder()
        {
            return ClassManifestDeprecatedApis.class.newArrayBuilder(this);
        }

        public String argString()
        {
            return ClassManifestDeprecatedApis.class.argString(this);
        }

        public Class runtimeClass()
        {
            return upperBound$1;
        }

        public List typeArguments()
        {
            return typeArguments;
        }

        public String toString()
        {
            return (new StringBuilder()).append(prefix$1.toString()).append("#").append(name$1).append(argString()).toString();
        }

        public volatile ClassTag arrayManifest()
        {
            return arrayManifest();
        }

        private final List typeArguments;
        private final Manifest prefix$1;
        private final String name$1;
        private final Class upperBound$1;

            public 
            {
                this.prefix$1 = prefix$1;
                this.name$1 = name$1;
                this.upperBound$1 = upperBound$1;
                super();
                ClassManifestDeprecatedApis.class.$init$(this);
                ClassTag.class.$init$(this);
                Manifest.class.$init$(this);
                typeArguments = args$1.toList();
            }
    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$16

/* anonymous class */
    public static class .anon._cls16
        implements Manifest
    {

        public List typeArguments()
        {
            return Manifest.class.typeArguments(this);
        }

        public Manifest arrayManifest()
        {
            return Manifest.class.arrayManifest(this);
        }

        public boolean canEqual(Object that)
        {
            return Manifest.class.canEqual(this, that);
        }

        public boolean equals(Object that)
        {
            return Manifest.class.equals(this, that);
        }

        public int hashCode()
        {
            return Manifest.class.hashCode(this);
        }

        public ClassTag wrap()
        {
            return ClassTag.class.wrap(this);
        }

        public Object newArray(int len)
        {
            return ClassTag.class.newArray(this, len);
        }

        public Option unapply(Object x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(byte x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(short x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(char x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(int x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(long x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(float x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(double x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(boolean x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(BoxedUnit x)
        {
            return ClassTag.class.unapply(this, x);
        }

        /**
         * @deprecated Method erasure is deprecated
         */

        public Class erasure()
        {
            return ClassManifestDeprecatedApis.class.erasure(this);
        }

        /**
         * @deprecated Method $less$colon$less is deprecated
         */

        public boolean $less$colon$less(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$less$colon$less(this, that);
        }

        /**
         * @deprecated Method $greater$colon$greater is deprecated
         */

        public boolean $greater$colon$greater(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$greater$colon$greater(this, that);
        }

        public Class arrayClass(Class tp)
        {
            return ClassManifestDeprecatedApis.class.arrayClass(this, tp);
        }

        /**
         * @deprecated Method newArray2 is deprecated
         */

        public Object[] newArray2(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray2(this, len);
        }

        /**
         * @deprecated Method newArray3 is deprecated
         */

        public Object[][] newArray3(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray3(this, len);
        }

        /**
         * @deprecated Method newArray4 is deprecated
         */

        public Object[][][] newArray4(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray4(this, len);
        }

        /**
         * @deprecated Method newArray5 is deprecated
         */

        public Object[][][][] newArray5(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray5(this, len);
        }

        /**
         * @deprecated Method newWrappedArray is deprecated
         */

        public WrappedArray newWrappedArray(int len)
        {
            return ClassManifestDeprecatedApis.class.newWrappedArray(this, len);
        }

        /**
         * @deprecated Method newArrayBuilder is deprecated
         */

        public ArrayBuilder newArrayBuilder()
        {
            return ClassManifestDeprecatedApis.class.newArrayBuilder(this);
        }

        public String argString()
        {
            return ClassManifestDeprecatedApis.class.argString(this);
        }

        public Class runtimeClass()
        {
            return upperBound$2.erasure();
        }

        public String toString()
        {
            return (new StringBuilder()).append("_").append(lowerBound$1 != ManifestFactory$.MODULE$.Nothing() ? ((Object) ((new StringBuilder()).append(" >: ").append(lowerBound$1).toString())) : "").append(upperBound$2 != ManifestFactory$.MODULE$.Nothing() ? ((Object) ((new StringBuilder()).append(" <: ").append(upperBound$2).toString())) : "").toString();
        }

        public volatile ClassTag arrayManifest()
        {
            return arrayManifest();
        }

        private final Manifest lowerBound$1;
        private final Manifest upperBound$2;

            public 
            {
                this.lowerBound$1 = lowerBound$1;
                this.upperBound$2 = upperBound$2;
                super();
                ClassManifestDeprecatedApis.class.$init$(this);
                ClassTag.class.$init$(this);
                Manifest.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/reflect/ManifestFactory$$anon$17

/* anonymous class */
    public static class .anon._cls17
        implements Manifest
    {

        public List typeArguments()
        {
            return Manifest.class.typeArguments(this);
        }

        public Manifest arrayManifest()
        {
            return Manifest.class.arrayManifest(this);
        }

        public boolean canEqual(Object that)
        {
            return Manifest.class.canEqual(this, that);
        }

        public boolean equals(Object that)
        {
            return Manifest.class.equals(this, that);
        }

        public int hashCode()
        {
            return Manifest.class.hashCode(this);
        }

        public ClassTag wrap()
        {
            return ClassTag.class.wrap(this);
        }

        public Object newArray(int len)
        {
            return ClassTag.class.newArray(this, len);
        }

        public Option unapply(Object x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(byte x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(short x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(char x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(int x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(long x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(float x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(double x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(boolean x)
        {
            return ClassTag.class.unapply(this, x);
        }

        public Option unapply(BoxedUnit x)
        {
            return ClassTag.class.unapply(this, x);
        }

        /**
         * @deprecated Method erasure is deprecated
         */

        public Class erasure()
        {
            return ClassManifestDeprecatedApis.class.erasure(this);
        }

        /**
         * @deprecated Method $less$colon$less is deprecated
         */

        public boolean $less$colon$less(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$less$colon$less(this, that);
        }

        /**
         * @deprecated Method $greater$colon$greater is deprecated
         */

        public boolean $greater$colon$greater(ClassTag that)
        {
            return ClassManifestDeprecatedApis.class.$greater$colon$greater(this, that);
        }

        public Class arrayClass(Class tp)
        {
            return ClassManifestDeprecatedApis.class.arrayClass(this, tp);
        }

        /**
         * @deprecated Method newArray2 is deprecated
         */

        public Object[] newArray2(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray2(this, len);
        }

        /**
         * @deprecated Method newArray3 is deprecated
         */

        public Object[][] newArray3(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray3(this, len);
        }

        /**
         * @deprecated Method newArray4 is deprecated
         */

        public Object[][][] newArray4(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray4(this, len);
        }

        /**
         * @deprecated Method newArray5 is deprecated
         */

        public Object[][][][] newArray5(int len)
        {
            return ClassManifestDeprecatedApis.class.newArray5(this, len);
        }

        /**
         * @deprecated Method newWrappedArray is deprecated
         */

        public WrappedArray newWrappedArray(int len)
        {
            return ClassManifestDeprecatedApis.class.newWrappedArray(this, len);
        }

        /**
         * @deprecated Method newArrayBuilder is deprecated
         */

        public ArrayBuilder newArrayBuilder()
        {
            return ClassManifestDeprecatedApis.class.newArrayBuilder(this);
        }

        public String argString()
        {
            return ClassManifestDeprecatedApis.class.argString(this);
        }

        public Class runtimeClass()
        {
            return ((ClassManifestDeprecatedApis)parents$1.head()).erasure();
        }

        public String toString()
        {
            return parents$1.mkString(" with ");
        }

        public volatile ClassTag arrayManifest()
        {
            return arrayManifest();
        }

        private final Seq parents$1;

            public 
            {
                this.parents$1 = parents$1;
                super();
                ClassManifestDeprecatedApis.class.$init$(this);
                ClassTag.class.$init$(this);
                Manifest.class.$init$(this);
            }
    }

}
