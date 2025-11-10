// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassManifestDeprecatedApis.scala

package scala.reflect;

import scala.*;
import scala.collection.Seq;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.*;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.reflect:
//            ClassTag, package$, ManifestFactory$, ClassTypeManifest, 
//            NoManifest$, AnyValManifest, Manifest, OptManifest, 
//            ClassManifestDeprecatedApis

public final class ClassManifestFactory$
{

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

    public Manifest Any()
    {
        return Any;
    }

    public Manifest Object()
    {
        return Object;
    }

    public Manifest AnyVal()
    {
        return AnyVal;
    }

    public Manifest Nothing()
    {
        return Nothing;
    }

    public Manifest Null()
    {
        return Null;
    }

    public ClassTag fromClass(Class clazz)
    {
        Byte.TYPE;
        if(Byte.TYPE != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_30;
        break MISSING_BLOCK_LABEL_22;
        clazz;
        equals();
        JVM INSTR ifeq 30;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_30;
        Object obj;
        obj = Byte();
        break MISSING_BLOCK_LABEL_276;
        Short.TYPE;
        if(Short.TYPE != null)
            break MISSING_BLOCK_LABEL_45;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_60;
        break MISSING_BLOCK_LABEL_52;
        clazz;
        equals();
        JVM INSTR ifeq 60;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_52;
_L4:
        break MISSING_BLOCK_LABEL_60;
        obj = Short();
        break MISSING_BLOCK_LABEL_276;
        Character.TYPE;
        if(Character.TYPE != null)
            break MISSING_BLOCK_LABEL_75;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_90;
        break MISSING_BLOCK_LABEL_82;
        clazz;
        equals();
        JVM INSTR ifeq 90;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_82;
_L6:
        break MISSING_BLOCK_LABEL_90;
        obj = Char();
        break MISSING_BLOCK_LABEL_276;
        Integer.TYPE;
        if(Integer.TYPE != null)
            break MISSING_BLOCK_LABEL_105;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_120;
        break MISSING_BLOCK_LABEL_112;
        clazz;
        equals();
        JVM INSTR ifeq 120;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_112;
_L8:
        break MISSING_BLOCK_LABEL_120;
        obj = Int();
        break MISSING_BLOCK_LABEL_276;
        Long.TYPE;
        if(Long.TYPE != null)
            break MISSING_BLOCK_LABEL_135;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_150;
        break MISSING_BLOCK_LABEL_142;
        clazz;
        equals();
        JVM INSTR ifeq 150;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_142;
_L10:
        break MISSING_BLOCK_LABEL_150;
        obj = Long();
        break MISSING_BLOCK_LABEL_276;
        Float.TYPE;
        if(Float.TYPE != null)
            break MISSING_BLOCK_LABEL_165;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_180;
        break MISSING_BLOCK_LABEL_172;
        clazz;
        equals();
        JVM INSTR ifeq 180;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_172;
_L12:
        break MISSING_BLOCK_LABEL_180;
        obj = Float();
        break MISSING_BLOCK_LABEL_276;
        Double.TYPE;
        if(Double.TYPE != null)
            break MISSING_BLOCK_LABEL_195;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_210;
        break MISSING_BLOCK_LABEL_202;
        clazz;
        equals();
        JVM INSTR ifeq 210;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_202;
_L14:
        break MISSING_BLOCK_LABEL_210;
        obj = Double();
        break MISSING_BLOCK_LABEL_276;
        Boolean.TYPE;
        if(Boolean.TYPE != null)
            break MISSING_BLOCK_LABEL_225;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_240;
        break MISSING_BLOCK_LABEL_232;
        clazz;
        equals();
        JVM INSTR ifeq 240;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_232;
_L16:
        break MISSING_BLOCK_LABEL_240;
        obj = Boolean();
        break MISSING_BLOCK_LABEL_276;
        Void.TYPE;
        if(Void.TYPE != null)
            break MISSING_BLOCK_LABEL_255;
        JVM INSTR pop ;
        if(clazz != null)
            break MISSING_BLOCK_LABEL_270;
        break MISSING_BLOCK_LABEL_262;
        clazz;
        equals();
        JVM INSTR ifeq 270;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_262;
_L18:
        break MISSING_BLOCK_LABEL_270;
        obj = Unit();
        break MISSING_BLOCK_LABEL_276;
        obj = classType(clazz);
        return ((ClassTag) (obj));
    }

    public Manifest singleType(Object value)
    {
        return package$.MODULE$.Manifest().singleType(value);
    }

    public ClassTag classType(Class clazz)
    {
        return new ClassTypeManifest(None$.MODULE$, clazz, Nil$.MODULE$);
    }

    public ClassTag classType(Class clazz, OptManifest arg1, Seq args)
    {
        return new ClassTypeManifest(None$.MODULE$, clazz, args.toList().$colon$colon(arg1));
    }

    public ClassTag classType(OptManifest prefix, Class clazz, Seq args)
    {
        return new ClassTypeManifest(new Some(prefix), clazz, args.toList());
    }

    public ClassTag arrayType(OptManifest arg)
    {
        NoManifest$.MODULE$;
        if(NoManifest$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(arg != null)
            break MISSING_BLOCK_LABEL_30;
        break MISSING_BLOCK_LABEL_22;
        arg;
        equals();
        JVM INSTR ifeq 30;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_30;
        Object obj;
        obj = Object();
        break MISSING_BLOCK_LABEL_49;
        if(!(arg instanceof ClassTag))
            break MISSING_BLOCK_LABEL_51;
        ClassTag classtag = (ClassTag)arg;
        obj = classtag.arrayManifest();
        return ((ClassTag) (obj));
        throw new MatchError(arg);
    }

    public ClassTag abstractType(OptManifest prefix, String name, Class clazz, Seq args)
    {
        return new ClassTag(prefix, name, clazz, args) {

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

            public String argString()
            {
                return ClassManifestDeprecatedApis.class.argString(this);
            }

            public Class runtimeClass()
            {
                return clazz$1;
            }

            public List typeArguments()
            {
                return typeArguments;
            }

            public String toString()
            {
                return (new StringBuilder()).append(prefix$1.toString()).append("#").append(name$1).append(argString()).toString();
            }

            private final List typeArguments;
            private final OptManifest prefix$1;
            private final String name$1;
            private final Class clazz$1;

            public 
            {
                this.prefix$1 = prefix$1;
                this.name$1 = name$1;
                this.clazz$1 = clazz$1;
                super();
                ClassManifestDeprecatedApis.class.$init$(this);
                ClassTag.class.$init$(this);
                typeArguments = args$1.toList();
            }
        }
;
    }

    public ClassTag abstractType(OptManifest prefix, String name, ClassTag upperbound, Seq args)
    {
        return new ClassTag(prefix, name, upperbound, args) {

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

            public String argString()
            {
                return ClassManifestDeprecatedApis.class.argString(this);
            }

            public Class runtimeClass()
            {
                return upperbound$1.erasure();
            }

            public List typeArguments()
            {
                return typeArguments;
            }

            public String toString()
            {
                return (new StringBuilder()).append(prefix$2.toString()).append("#").append(name$2).append(argString()).toString();
            }

            private final List typeArguments;
            private final OptManifest prefix$2;
            private final String name$2;
            private final ClassTag upperbound$1;

            public 
            {
                this.prefix$2 = prefix$2;
                this.name$2 = name$2;
                this.upperbound$1 = upperbound$1;
                super();
                ClassManifestDeprecatedApis.class.$init$(this);
                ClassTag.class.$init$(this);
                typeArguments = args$2.toList();
            }
        }
;
    }

    private ClassManifestFactory$()
    {
        Byte = ManifestFactory$.MODULE$.Byte();
        Short = ManifestFactory$.MODULE$.Short();
        Char = ManifestFactory$.MODULE$.Char();
        Int = ManifestFactory$.MODULE$.Int();
        Long = ManifestFactory$.MODULE$.Long();
        Float = ManifestFactory$.MODULE$.Float();
        Double = ManifestFactory$.MODULE$.Double();
        Boolean = ManifestFactory$.MODULE$.Boolean();
        Unit = ManifestFactory$.MODULE$.Unit();
        Any = ManifestFactory$.MODULE$.Any();
        Object = ManifestFactory$.MODULE$.Object();
        AnyVal = ManifestFactory$.MODULE$.AnyVal();
        Nothing = ManifestFactory$.MODULE$.Nothing();
        Null = ManifestFactory$.MODULE$.Null();
    }

    public static final ClassManifestFactory$ MODULE$ = this;
    private final AnyValManifest Byte;
    private final AnyValManifest Short;
    private final AnyValManifest Char;
    private final AnyValManifest Int;
    private final AnyValManifest Long;
    private final AnyValManifest Float;
    private final AnyValManifest Double;
    private final AnyValManifest Boolean;
    private final AnyValManifest Unit;
    private final Manifest Any;
    private final Manifest Object;
    private final Manifest AnyVal;
    private final Manifest Nothing;
    private final Manifest Null;

    static 
    {
        new ClassManifestFactory$();
    }
}
