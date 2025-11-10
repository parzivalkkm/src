// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Manifest.scala

package scala.reflect;

import scala.*;
import scala.collection.Seq;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.runtime.*;

// Referenced classes of package scala.reflect:
//            AnyValManifest, Manifest, ManifestFactory, ClassManifestDeprecatedApis, 
//            ClassTag

public final class ManifestFactory$
{

    public List valueManifests()
    {
        return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new AnyValManifest[] {
            Byte(), Short(), Char(), Int(), Long(), Float(), Double(), Boolean(), Unit()
        })));
    }

    public AnyValManifest Byte()
    {
        return Byte;
    }

    public AnyValManifest Short()
    {
        return Short;
    }

    public AnyValManifest Char()
    {
        return Char;
    }

    public AnyValManifest Int()
    {
        return Int;
    }

    public AnyValManifest Long()
    {
        return Long;
    }

    public AnyValManifest Float()
    {
        return Float;
    }

    public AnyValManifest Double()
    {
        return Double;
    }

    public AnyValManifest Boolean()
    {
        return Boolean;
    }

    public AnyValManifest Unit()
    {
        return Unit;
    }

    public Class scala$reflect$ManifestFactory$$ObjectTYPE()
    {
        return scala$reflect$ManifestFactory$$ObjectTYPE;
    }

    public Class scala$reflect$ManifestFactory$$NothingTYPE()
    {
        return scala$reflect$ManifestFactory$$NothingTYPE;
    }

    public Class scala$reflect$ManifestFactory$$NullTYPE()
    {
        return scala$reflect$ManifestFactory$$NullTYPE;
    }

    public Manifest Any()
    {
        return Any;
    }

    public Manifest Object()
    {
        return Object;
    }

    public Manifest AnyRef()
    {
        return AnyRef;
    }

    public Manifest AnyVal()
    {
        return AnyVal;
    }

    public Manifest Null()
    {
        return Null;
    }

    public Manifest Nothing()
    {
        return Nothing;
    }

    public Manifest singleType(Object value)
    {
        return new ManifestFactory.SingletonTypeManifest(value);
    }

    public Manifest classType(Class clazz)
    {
        return new ManifestFactory.ClassTypeManifest(None$.MODULE$, clazz, Nil$.MODULE$);
    }

    public Manifest classType(Class clazz, Manifest arg1, Seq args)
    {
        return new ManifestFactory.ClassTypeManifest(None$.MODULE$, clazz, args.toList().$colon$colon(arg1));
    }

    public Manifest classType(Manifest prefix, Class clazz, Seq args)
    {
        return new ManifestFactory.ClassTypeManifest(new Some(prefix), clazz, args.toList());
    }

    public Manifest arrayType(Manifest arg)
    {
        return arg.arrayManifest();
    }

    public Manifest abstractType(Manifest prefix, String name, Class upperBound, Seq args)
    {
        return new Manifest(prefix, name, upperBound, args) {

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
;
    }

    public Manifest wildcardType(Manifest lowerBound, Manifest upperBound)
    {
        return new Manifest(lowerBound, upperBound) {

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
;
    }

    public Manifest intersectionType(Seq parents)
    {
        return new Manifest(parents) {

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
;
    }

    private ManifestFactory$()
    {
    }

    public static final ManifestFactory$ MODULE$ = this;
    private final AnyValManifest Byte = new anon._cls6();
    private final AnyValManifest Short = new anon._cls7();
    private final AnyValManifest Char = new anon._cls8();
    private final AnyValManifest Int = new anon._cls9();
    private final AnyValManifest Long = new anon._cls10();
    private final AnyValManifest Float = new anon._cls11();
    private final AnyValManifest Double = new anon._cls12();
    private final AnyValManifest Boolean = new anon._cls13();
    private final AnyValManifest Unit = new anon._cls14();
    private final Class scala$reflect$ManifestFactory$$ObjectTYPE = java/lang/Object;
    private final Class scala$reflect$ManifestFactory$$NothingTYPE = scala/runtime/Nothing$;
    private final Class scala$reflect$ManifestFactory$$NullTYPE = scala/runtime/Null$;
    private final Manifest Any = new anon._cls1();
    private final Manifest Object = new anon._cls2();
    private final Manifest AnyRef = Object();
    private final Manifest AnyVal = new anon._cls3();
    private final Manifest Null = new anon._cls4();
    private final Manifest Nothing = new anon._cls5();

    static 
    {
        new ManifestFactory$();
    }
}
