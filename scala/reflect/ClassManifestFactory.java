// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassManifestDeprecatedApis.scala

package scala.reflect;

import scala.Option;
import scala.collection.Seq;
import scala.collection.immutable.List;
import scala.collection.mutable.*;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.reflect:
//            ClassManifestFactory$, OptManifest, ClassTag, Manifest, 
//            AnyValManifest, ClassManifestDeprecatedApis

public final class ClassManifestFactory
{

    public static ClassTag abstractType(OptManifest optmanifest, String s, ClassTag classtag, Seq seq)
    {
        return ClassManifestFactory$.MODULE$.abstractType(optmanifest, s, classtag, seq);
    }

    public static ClassTag abstractType(OptManifest optmanifest, String s, Class class1, Seq seq)
    {
        return ClassManifestFactory$.MODULE$.abstractType(optmanifest, s, class1, seq);
    }

    public static ClassTag arrayType(OptManifest optmanifest)
    {
        return ClassManifestFactory$.MODULE$.arrayType(optmanifest);
    }

    public static ClassTag classType(OptManifest optmanifest, Class class1, Seq seq)
    {
        return ClassManifestFactory$.MODULE$.classType(optmanifest, class1, seq);
    }

    public static ClassTag classType(Class class1, OptManifest optmanifest, Seq seq)
    {
        return ClassManifestFactory$.MODULE$.classType(class1, optmanifest, seq);
    }

    public static ClassTag classType(Class class1)
    {
        return ClassManifestFactory$.MODULE$.classType(class1);
    }

    public static Manifest singleType(Object obj)
    {
        return ClassManifestFactory$.MODULE$.singleType(obj);
    }

    public static ClassTag fromClass(Class class1)
    {
        return ClassManifestFactory$.MODULE$.fromClass(class1);
    }

    public static Manifest Null()
    {
        return ClassManifestFactory$.MODULE$.Null();
    }

    public static Manifest Nothing()
    {
        return ClassManifestFactory$.MODULE$.Nothing();
    }

    public static Manifest AnyVal()
    {
        return ClassManifestFactory$.MODULE$.AnyVal();
    }

    public static Manifest Object()
    {
        return ClassManifestFactory$.MODULE$.Object();
    }

    public static Manifest Any()
    {
        return ClassManifestFactory$.MODULE$.Any();
    }

    public static AnyValManifest Unit()
    {
        return ClassManifestFactory$.MODULE$.Unit();
    }

    public static AnyValManifest Boolean()
    {
        return ClassManifestFactory$.MODULE$.Boolean();
    }

    public static AnyValManifest Double()
    {
        return ClassManifestFactory$.MODULE$.Double();
    }

    public static AnyValManifest Float()
    {
        return ClassManifestFactory$.MODULE$.Float();
    }

    public static AnyValManifest Long()
    {
        return ClassManifestFactory$.MODULE$.Long();
    }

    public static AnyValManifest Int()
    {
        return ClassManifestFactory$.MODULE$.Int();
    }

    public static AnyValManifest Char()
    {
        return ClassManifestFactory$.MODULE$.Char();
    }

    public static AnyValManifest Short()
    {
        return ClassManifestFactory$.MODULE$.Short();
    }

    public static AnyValManifest Byte()
    {
        return ClassManifestFactory$.MODULE$.Byte();
    }

    // Unreferenced inner class scala/reflect/ClassManifestFactory$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements ClassTag
    {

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


    // Unreferenced inner class scala/reflect/ClassManifestFactory$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements ClassTag
    {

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

}
