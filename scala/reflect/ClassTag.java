// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassTag.scala

package scala.reflect;

import java.lang.reflect.Array;
import scala.*;
import scala.collection.immutable.List;
import scala.collection.mutable.ArrayBuilder;
import scala.collection.mutable.WrappedArray;
import scala.runtime.*;

// Referenced classes of package scala.reflect:
//            ClassManifestDeprecatedApis, ClassTag$, package$

public interface ClassTag
    extends ClassManifestDeprecatedApis, Equals
{

    public abstract Class runtimeClass();

    public abstract ClassTag wrap();

    public abstract Object newArray(int i);

    public abstract Option unapply(Object obj);

    public abstract Option unapply(byte byte0);

    public abstract Option unapply(short word0);

    public abstract Option unapply(char c);

    public abstract Option unapply(int i);

    public abstract Option unapply(long l);

    public abstract Option unapply(float f);

    public abstract Option unapply(double d);

    public abstract Option unapply(boolean flag);

    public abstract Option unapply(BoxedUnit boxedunit);

    public abstract boolean canEqual(Object obj);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();

    // Unreferenced inner class scala/reflect/ClassTag$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements ClassTag
    {
            private class class
            {

                public static ClassTag wrap(ClassTag $this)
                {
                    return ClassTag$.MODULE$.apply($this.arrayClass($this.runtimeClass()));
                }

                public static Object newArray(ClassTag $this, int len)
                {
                    Class class1 = $this.runtimeClass();
                    Byte.TYPE;
                    if(Byte.TYPE != null)
                        break MISSING_BLOCK_LABEL_22;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_36;
                    break MISSING_BLOCK_LABEL_29;
                    class1;
                    equals();
                    JVM INSTR ifeq 36;
                       goto _L1 _L2
_L1:
                    break MISSING_BLOCK_LABEL_29;
_L2:
                    break MISSING_BLOCK_LABEL_36;
                    Object aobj[];
                    aobj = new byte[len];
                    break MISSING_BLOCK_LABEL_280;
                    Short.TYPE;
                    if(Short.TYPE != null)
                        break MISSING_BLOCK_LABEL_51;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_65;
                    break MISSING_BLOCK_LABEL_58;
                    class1;
                    equals();
                    JVM INSTR ifeq 65;
                       goto _L3 _L4
_L3:
                    break MISSING_BLOCK_LABEL_58;
_L4:
                    break MISSING_BLOCK_LABEL_65;
                    aobj = new short[len];
                    break MISSING_BLOCK_LABEL_280;
                    Character.TYPE;
                    if(Character.TYPE != null)
                        break MISSING_BLOCK_LABEL_80;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_94;
                    break MISSING_BLOCK_LABEL_87;
                    class1;
                    equals();
                    JVM INSTR ifeq 94;
                       goto _L5 _L6
_L5:
                    break MISSING_BLOCK_LABEL_87;
_L6:
                    break MISSING_BLOCK_LABEL_94;
                    aobj = new char[len];
                    break MISSING_BLOCK_LABEL_280;
                    Integer.TYPE;
                    if(Integer.TYPE != null)
                        break MISSING_BLOCK_LABEL_109;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_123;
                    break MISSING_BLOCK_LABEL_116;
                    class1;
                    equals();
                    JVM INSTR ifeq 123;
                       goto _L7 _L8
_L7:
                    break MISSING_BLOCK_LABEL_116;
_L8:
                    break MISSING_BLOCK_LABEL_123;
                    aobj = new int[len];
                    break MISSING_BLOCK_LABEL_280;
                    Long.TYPE;
                    if(Long.TYPE != null)
                        break MISSING_BLOCK_LABEL_138;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_152;
                    break MISSING_BLOCK_LABEL_145;
                    class1;
                    equals();
                    JVM INSTR ifeq 152;
                       goto _L9 _L10
_L9:
                    break MISSING_BLOCK_LABEL_145;
_L10:
                    break MISSING_BLOCK_LABEL_152;
                    aobj = new long[len];
                    break MISSING_BLOCK_LABEL_280;
                    Float.TYPE;
                    if(Float.TYPE != null)
                        break MISSING_BLOCK_LABEL_167;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_181;
                    break MISSING_BLOCK_LABEL_174;
                    class1;
                    equals();
                    JVM INSTR ifeq 181;
                       goto _L11 _L12
_L11:
                    break MISSING_BLOCK_LABEL_174;
_L12:
                    break MISSING_BLOCK_LABEL_181;
                    aobj = new float[len];
                    break MISSING_BLOCK_LABEL_280;
                    Double.TYPE;
                    if(Double.TYPE != null)
                        break MISSING_BLOCK_LABEL_196;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_210;
                    break MISSING_BLOCK_LABEL_203;
                    class1;
                    equals();
                    JVM INSTR ifeq 210;
                       goto _L13 _L14
_L13:
                    break MISSING_BLOCK_LABEL_203;
_L14:
                    break MISSING_BLOCK_LABEL_210;
                    aobj = new double[len];
                    break MISSING_BLOCK_LABEL_280;
                    Boolean.TYPE;
                    if(Boolean.TYPE != null)
                        break MISSING_BLOCK_LABEL_225;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_239;
                    break MISSING_BLOCK_LABEL_232;
                    class1;
                    equals();
                    JVM INSTR ifeq 239;
                       goto _L15 _L16
_L15:
                    break MISSING_BLOCK_LABEL_232;
_L16:
                    break MISSING_BLOCK_LABEL_239;
                    aobj = new boolean[len];
                    break MISSING_BLOCK_LABEL_280;
                    Void.TYPE;
                    if(Void.TYPE != null)
                        break MISSING_BLOCK_LABEL_254;
                    JVM INSTR pop ;
                    if(class1 != null)
                        break MISSING_BLOCK_LABEL_269;
                    break MISSING_BLOCK_LABEL_261;
                    class1;
                    equals();
                    JVM INSTR ifeq 269;
                       goto _L17 _L18
_L17:
                    break MISSING_BLOCK_LABEL_261;
_L18:
                    break MISSING_BLOCK_LABEL_269;
                    aobj = new BoxedUnit[len];
                    break MISSING_BLOCK_LABEL_280;
                    aobj = ((Object []) (Array.newInstance($this.runtimeClass(), len)));
                    return ((Object) (aobj));
                }

                public static Option unapply(ClassTag $this, Object x)
                {
                    return unapply_impl($this, x, ClassTag$.MODULE$.Any());
                }

                public static Option unapply(ClassTag $this, byte x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToByte(x), ClassTag$.MODULE$.Byte());
                }

                public static Option unapply(ClassTag $this, short x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToShort(x), ClassTag$.MODULE$.Short());
                }

                public static Option unapply(ClassTag $this, char x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToCharacter(x), ClassTag$.MODULE$.Char());
                }

                public static Option unapply(ClassTag $this, int x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToInteger(x), ClassTag$.MODULE$.Int());
                }

                public static Option unapply(ClassTag $this, long x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToLong(x), ClassTag$.MODULE$.Long());
                }

                public static Option unapply(ClassTag $this, float x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToFloat(x), ClassTag$.MODULE$.Float());
                }

                public static Option unapply(ClassTag $this, double x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToDouble(x), ClassTag$.MODULE$.Double());
                }

                public static Option unapply(ClassTag $this, boolean x)
                {
                    return unapply_impl($this, BoxesRunTime.boxToBoolean(x), ClassTag$.MODULE$.Boolean());
                }

                public static Option unapply(ClassTag $this, BoxedUnit x)
                {
                    return unapply_impl($this, x, ClassTag$.MODULE$.Unit());
                }

                private static Option unapply_impl(ClassTag $this, Object x, ClassTag evidence$1)
                {
                    if(x != null) goto _L2; else goto _L1
_L1:
                    None$.MODULE$;
                      goto _L3
_L2:
                    boolean conforms;
                    Class staticClass = package$.MODULE$.classTag(evidence$1).runtimeClass();
                    Class dynamicClass = x.getClass();
                    Class effectiveClass = staticClass.isPrimitive() ? staticClass : dynamicClass;
                    conforms = $this.runtimeClass().isAssignableFrom(effectiveClass);
                    conforms ? new Some(x) : None$.MODULE$;
_L3:
                    return;
                }

                public static boolean canEqual(ClassTag $this, Object x)
                {
                    return x instanceof ClassTag;
                }

                public static boolean equals(ClassTag $this, Object x)
                {
                    if(!(x instanceof ClassTag)) goto _L2; else goto _L1
_L1:
                    Class class1;
                    Class class2 = $this.runtimeClass();
                    class2;
                    class2;
                    class1 = ((ClassTag)x).runtimeClass();
                    JVM INSTR ifnonnull 35;
                       goto _L3 _L4
_L3:
                    JVM INSTR pop ;
                    if(class1 == null) goto _L5; else goto _L2
_L4:
                    class1;
                    equals();
                    JVM INSTR ifeq 46;
                       goto _L5 _L2
_L5:
                    true;
                      goto _L6
_L2:
                    false;
_L6:
                    return;
                }

                public static int hashCode(ClassTag $this)
                {
                    return ScalaRunTime$.MODULE$.hash($this.runtimeClass());
                }

                public static String toString(ClassTag $this)
                {
                    return prettyprint$1($this, $this.runtimeClass());
                }

                private static final String prettyprint$1(ClassTag $this, Class clazz)
                {
                    return clazz.isArray() ? (new StringContext(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
                        "Array[", "]"
                    })))).s(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        prettyprint$1($this, ScalaRunTime$.MODULE$.arrayElementClass(clazz))
                    })))) : clazz.getName();
                }

                public static void $init$(ClassTag classtag)
                {
                }
            }


        public ClassTag wrap()
        {
            return class.wrap(this);
        }

        public Object newArray(int len)
        {
            return class.newArray(this, len);
        }

        public Option unapply(Object x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(byte x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(short x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(char x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(int x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(long x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(float x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(double x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(boolean x)
        {
            return class.unapply(this, x);
        }

        public Option unapply(BoxedUnit x)
        {
            return class.unapply(this, x);
        }

        public boolean canEqual(Object x)
        {
            return class.canEqual(this, x);
        }

        public boolean equals(Object x)
        {
            return class.equals(this, x);
        }

        public int hashCode()
        {
            return class.hashCode(this);
        }

        public String toString()
        {
            return class.toString(this);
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
                class..init.(this);
            }
    }

}
