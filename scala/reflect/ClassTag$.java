// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassTag.scala

package scala.reflect;

import scala.*;
import scala.collection.immutable.List;
import scala.collection.mutable.ArrayBuilder;
import scala.collection.mutable.WrappedArray;
import scala.runtime.*;

// Referenced classes of package scala.reflect:
//            ClassTag, package$, ManifestFactory$

public final class ClassTag$
    implements Serializable
{

    private Class ObjectTYPE()
    {
        return ObjectTYPE;
    }

    private Class NothingTYPE()
    {
        return NothingTYPE;
    }

    private Class NullTYPE()
    {
        return NullTYPE;
    }

    public ClassTag Byte()
    {
        return Byte;
    }

    public ClassTag Short()
    {
        return Short;
    }

    public ClassTag Char()
    {
        return Char;
    }

    public ClassTag Int()
    {
        return Int;
    }

    public ClassTag Long()
    {
        return Long;
    }

    public ClassTag Float()
    {
        return Float;
    }

    public ClassTag Double()
    {
        return Double;
    }

    public ClassTag Boolean()
    {
        return Boolean;
    }

    public ClassTag Unit()
    {
        return Unit;
    }

    public ClassTag Any()
    {
        return Any;
    }

    public ClassTag Object()
    {
        return Object;
    }

    public ClassTag AnyVal()
    {
        return AnyVal;
    }

    public ClassTag AnyRef()
    {
        return AnyRef;
    }

    public ClassTag Nothing()
    {
        return Nothing;
    }

    public ClassTag Null()
    {
        return Null;
    }

    public ClassTag apply(Class runtimeClass1)
    {
        Byte.TYPE;
        if(Byte.TYPE != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_30;
        break MISSING_BLOCK_LABEL_22;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 30;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_30;
        ClassTag classtag;
        classtag = Byte();
        break MISSING_BLOCK_LABEL_372;
        Short.TYPE;
        if(Short.TYPE != null)
            break MISSING_BLOCK_LABEL_45;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_60;
        break MISSING_BLOCK_LABEL_52;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 60;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_52;
_L4:
        break MISSING_BLOCK_LABEL_60;
        classtag = Short();
        break MISSING_BLOCK_LABEL_372;
        Character.TYPE;
        if(Character.TYPE != null)
            break MISSING_BLOCK_LABEL_75;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_90;
        break MISSING_BLOCK_LABEL_82;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 90;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_82;
_L6:
        break MISSING_BLOCK_LABEL_90;
        classtag = Char();
        break MISSING_BLOCK_LABEL_372;
        Integer.TYPE;
        if(Integer.TYPE != null)
            break MISSING_BLOCK_LABEL_105;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_120;
        break MISSING_BLOCK_LABEL_112;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 120;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_112;
_L8:
        break MISSING_BLOCK_LABEL_120;
        classtag = Int();
        break MISSING_BLOCK_LABEL_372;
        Long.TYPE;
        if(Long.TYPE != null)
            break MISSING_BLOCK_LABEL_135;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_150;
        break MISSING_BLOCK_LABEL_142;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 150;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_142;
_L10:
        break MISSING_BLOCK_LABEL_150;
        classtag = Long();
        break MISSING_BLOCK_LABEL_372;
        Float.TYPE;
        if(Float.TYPE != null)
            break MISSING_BLOCK_LABEL_165;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_180;
        break MISSING_BLOCK_LABEL_172;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 180;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_172;
_L12:
        break MISSING_BLOCK_LABEL_180;
        classtag = Float();
        break MISSING_BLOCK_LABEL_372;
        Double.TYPE;
        if(Double.TYPE != null)
            break MISSING_BLOCK_LABEL_195;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_210;
        break MISSING_BLOCK_LABEL_202;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 210;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_202;
_L14:
        break MISSING_BLOCK_LABEL_210;
        classtag = Double();
        break MISSING_BLOCK_LABEL_372;
        Boolean.TYPE;
        if(Boolean.TYPE != null)
            break MISSING_BLOCK_LABEL_225;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_240;
        break MISSING_BLOCK_LABEL_232;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 240;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_232;
_L16:
        break MISSING_BLOCK_LABEL_240;
        classtag = Boolean();
        break MISSING_BLOCK_LABEL_372;
        Void.TYPE;
        if(Void.TYPE != null)
            break MISSING_BLOCK_LABEL_255;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_270;
        break MISSING_BLOCK_LABEL_262;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 270;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_262;
_L18:
        break MISSING_BLOCK_LABEL_270;
        classtag = Unit();
        break MISSING_BLOCK_LABEL_372;
        Class class1 = ObjectTYPE();
        class1;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_286;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_301;
        break MISSING_BLOCK_LABEL_293;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 301;
           goto _L19 _L20
_L19:
        break MISSING_BLOCK_LABEL_293;
_L20:
        break MISSING_BLOCK_LABEL_301;
        classtag = Object();
        break MISSING_BLOCK_LABEL_372;
        Class class2 = NothingTYPE();
        class2;
        if(class2 != null)
            break MISSING_BLOCK_LABEL_317;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_332;
        break MISSING_BLOCK_LABEL_324;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 332;
           goto _L21 _L22
_L21:
        break MISSING_BLOCK_LABEL_324;
_L22:
        break MISSING_BLOCK_LABEL_332;
        classtag = Nothing();
        break MISSING_BLOCK_LABEL_372;
        Class class3 = NullTYPE();
        class3;
        if(class3 != null)
            break MISSING_BLOCK_LABEL_348;
        JVM INSTR pop ;
        if(runtimeClass1 != null)
            break MISSING_BLOCK_LABEL_363;
        break MISSING_BLOCK_LABEL_355;
        runtimeClass1;
        equals();
        JVM INSTR ifeq 363;
           goto _L23 _L24
_L23:
        break MISSING_BLOCK_LABEL_355;
_L24:
        break MISSING_BLOCK_LABEL_363;
        classtag = Null();
        break MISSING_BLOCK_LABEL_372;
        classtag = new ClassTag(runtimeClass1) {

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

            public boolean canEqual(Object x)
            {
                return ClassTag.class.canEqual(this, x);
            }

            public boolean equals(Object x)
            {
                return ClassTag.class.equals(this, x);
            }

            public int hashCode()
            {
                return ClassTag.class.hashCode(this);
            }

            public String toString()
            {
                return ClassTag.class.toString(this);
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
             * @deprecated Method arrayManifest is deprecated
             */

            public ClassTag arrayManifest()
            {
                return ClassManifestDeprecatedApis.class.arrayManifest(this);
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

            /**
             * @deprecated Method typeArguments is deprecated
             */

            public List typeArguments()
            {
                return ClassManifestDeprecatedApis.class.typeArguments(this);
            }

            public String argString()
            {
                return ClassManifestDeprecatedApis.class.argString(this);
            }

            public Class runtimeClass()
            {
                return runtimeClass1$1;
            }

            private final Class runtimeClass1$1;

            public 
            {
                this.runtimeClass1$1 = runtimeClass1$1;
                super();
                ClassManifestDeprecatedApis.class.$init$(this);
                ClassTag.class.$init$(this);
            }
        }
;
        return classtag;
    }

    public Option unapply(ClassTag ctag)
    {
        return new Some(ctag.runtimeClass());
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ClassTag$()
    {
        Byte = package$.MODULE$.Manifest().Byte();
        Short = package$.MODULE$.Manifest().Short();
        Char = package$.MODULE$.Manifest().Char();
        Int = package$.MODULE$.Manifest().Int();
        Long = package$.MODULE$.Manifest().Long();
        Float = package$.MODULE$.Manifest().Float();
        Double = package$.MODULE$.Manifest().Double();
        Boolean = package$.MODULE$.Manifest().Boolean();
        Unit = package$.MODULE$.Manifest().Unit();
        Any = package$.MODULE$.Manifest().Any();
        Object = package$.MODULE$.Manifest().Object();
        AnyVal = package$.MODULE$.Manifest().AnyVal();
        AnyRef = package$.MODULE$.Manifest().AnyRef();
        Nothing = package$.MODULE$.Manifest().Nothing();
        Null = package$.MODULE$.Manifest().Null();
    }

    public static final ClassTag$ MODULE$ = this;
    private final Class ObjectTYPE = java/lang/Object;
    private final Class NothingTYPE = scala/runtime/Nothing$;
    private final Class NullTYPE = scala/runtime/Null$;
    private final ClassTag Byte;
    private final ClassTag Short;
    private final ClassTag Char;
    private final ClassTag Int;
    private final ClassTag Long;
    private final ClassTag Float;
    private final ClassTag Double;
    private final ClassTag Boolean;
    private final ClassTag Unit;
    private final ClassTag Any;
    private final ClassTag Object;
    private final ClassTag AnyVal;
    private final ClassTag AnyRef;
    private final ClassTag Nothing;
    private final ClassTag Null;

    static 
    {
        new ClassTag$();
    }
}
