// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaRunTime.scala

package scala.runtime;

import java.lang.reflect.Method;
import scala.*;
import scala.collection.*;
import scala.reflect.ClassTag;

// Referenced classes of package scala.runtime:
//            ScalaRunTime$, BoxedUnit, AbstractFunction1, IntRef, 
//            BoxesRunTime

public final class ScalaRunTime
{

    public static String replStringOf(Object obj, int i)
    {
        return ScalaRunTime$.MODULE$.replStringOf(obj, i);
    }

    public static String stringOf(Object obj, int i)
    {
        return ScalaRunTime$.MODULE$.stringOf(obj, i);
    }

    public static String stringOf(Object obj)
    {
        return ScalaRunTime$.MODULE$.stringOf(obj);
    }

    public static boolean sameElements(Seq seq, Seq seq1)
    {
        return ScalaRunTime$.MODULE$.sameElements(seq, seq1);
    }

    public static int hash(BoxedUnit boxedunit)
    {
        return ScalaRunTime$.MODULE$.hash(boxedunit);
    }

    public static int hash(boolean flag)
    {
        return ScalaRunTime$.MODULE$.hash(flag);
    }

    public static int hash(char c)
    {
        return ScalaRunTime$.MODULE$.hash(c);
    }

    public static int hash(byte byte0)
    {
        return ScalaRunTime$.MODULE$.hash(byte0);
    }

    public static int hash(short word0)
    {
        return ScalaRunTime$.MODULE$.hash(word0);
    }

    public static int hash(int i)
    {
        return ScalaRunTime$.MODULE$.hash(i);
    }

    public static int hash(Number number)
    {
        return ScalaRunTime$.MODULE$.hash(number);
    }

    public static int hash(long l)
    {
        return ScalaRunTime$.MODULE$.hash(l);
    }

    public static int hash(float f)
    {
        return ScalaRunTime$.MODULE$.hash(f);
    }

    public static int hash(double d)
    {
        return ScalaRunTime$.MODULE$.hash(d);
    }

    public static int hash(Object obj)
    {
        return ScalaRunTime$.MODULE$.hash(obj);
    }

    public static boolean _equals(Product product, Object obj)
    {
        return ScalaRunTime$.MODULE$._equals(product, obj);
    }

    public static boolean inlinedEquals(Object obj, Object obj1)
    {
        return ScalaRunTime$.MODULE$.inlinedEquals(obj, obj1);
    }

    public static Iterator typedProductIterator(Product product)
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(product);
    }

    public static int _hashCode(Product product)
    {
        return ScalaRunTime$.MODULE$._hashCode(product);
    }

    public static String _toString(Product product)
    {
        return ScalaRunTime$.MODULE$._toString(product);
    }

    public static Object checkInitialized(Object obj)
    {
        return ScalaRunTime$.MODULE$.checkInitialized(obj);
    }

    public static Method ensureAccessible(Method method)
    {
        return ScalaRunTime$.MODULE$.ensureAccessible(method);
    }

    public static Object[] toArray(Seq seq)
    {
        return ScalaRunTime$.MODULE$.toArray(seq);
    }

    public static Object[] toObjectArray(Object obj)
    {
        return ScalaRunTime$.MODULE$.toObjectArray(obj);
    }

    public static Object array_clone(Object obj)
    {
        return ScalaRunTime$.MODULE$.array_clone(obj);
    }

    public static int array_length(Object obj)
    {
        return ScalaRunTime$.MODULE$.array_length(obj);
    }

    public static void array_update(Object obj, int i, Object obj1)
    {
        ScalaRunTime$.MODULE$.array_update(obj, i, obj1);
    }

    public static Object array_apply(Object obj, int i)
    {
        return ScalaRunTime$.MODULE$.array_apply(obj, i);
    }

    public static Class anyValClass(Object obj, ClassTag classtag)
    {
        return ScalaRunTime$.MODULE$.anyValClass(obj, classtag);
    }

    public static Class arrayElementClass(Object obj)
    {
        return ScalaRunTime$.MODULE$.arrayElementClass(obj);
    }

    public static Class arrayClass(Class class1)
    {
        return ScalaRunTime$.MODULE$.arrayClass(class1);
    }

    public static boolean isAnyVal(Object obj)
    {
        return ScalaRunTime$.MODULE$.isAnyVal(obj);
    }

    public static boolean isTuple(Object obj)
    {
        return ScalaRunTime$.MODULE$.isTuple(obj);
    }

    public static boolean isValueClass(Class class1)
    {
        return ScalaRunTime$.MODULE$.isValueClass(class1);
    }

    public static boolean isArray(Object obj, int i)
    {
        return ScalaRunTime$.MODULE$.isArray(obj, i);
    }

    public static boolean isArray(Object obj)
    {
        return ScalaRunTime$.MODULE$.isArray(obj);
    }

    // Unreferenced inner class scala/runtime/ScalaRunTime$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends AbstractIterator
    {

        private int c()
        {
            return c;
        }

        private void c_$eq(int x$1)
        {
            c = x$1;
        }

        private int cmax()
        {
            return cmax;
        }

        public boolean hasNext()
        {
            return c() < cmax();
        }

        public Object next()
        {
            Object result = x$2.productElement(c());
            c_$eq(c() + 1);
            return result;
        }

        private int c;
        private final int cmax;
        private final Product x$2;

            public 
            {
                this.x$2 = x$2;
                super();
                c = 0;
                cmax = x$2.productArity();
            }
    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$toArray$1

/* anonymous class */
    public static class .anonfun.toArray._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            arr$1[i$1.elem] = x;
            i$1.elem = i$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Object arr$1[];
        private final IntRef i$1;

            public 
            {
                this.arr$1 = arr$1;
                this.i$1 = i$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$checkZip$1

/* anonymous class */
    public static class .anonfun.checkZip._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            Predef$.MODULE$.println(x);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$toObjectArray$1

/* anonymous class */
    public static class .anonfun.toObjectArray._cls1 extends AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            ScalaRunTime$.MODULE$.array_update(((Object) (dest$1)), i, ScalaRunTime$.MODULE$.array_apply(src$1, i));
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final Object src$1;
        public final Object dest$1[];

            public 
            {
                this.src$1 = src$1;
                this.dest$1 = dest$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$arrayToString$1$1

/* anonymous class */
    public static class .anonfun.arrayToString._cls1._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(int x$1)
        {
            return "()";
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$arrayToString$1$2

/* anonymous class */
    public static class .anonfun.arrayToString._cls1._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object arg)
        {
            return ScalaRunTime$.MODULE$.scala$runtime$ScalaRunTime$$inner$1(arg, maxElements$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final int maxElements$1;

            public 
            {
                this.maxElements$1 = maxElements$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$scala$runtime$ScalaRunTime$$inner$1$1

/* anonymous class */
    public static class .anonfun.scala.runtime.ScalaRunTime..inner._cls1._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object arg)
        {
            return ScalaRunTime$.MODULE$.scala$runtime$ScalaRunTime$$mapInner$1(arg, maxElements$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final int maxElements$1;

            public 
            {
                this.maxElements$1 = maxElements$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$scala$runtime$ScalaRunTime$$inner$1$2

/* anonymous class */
    public static class .anonfun.scala.runtime.ScalaRunTime..inner._cls1._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object arg)
        {
            return ScalaRunTime$.MODULE$.scala$runtime$ScalaRunTime$$inner$1(arg, maxElements$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final int maxElements$1;

            public 
            {
                this.maxElements$1 = maxElements$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$scala$runtime$ScalaRunTime$$inner$1$3

/* anonymous class */
    public static class .anonfun.scala.runtime.ScalaRunTime..inner._cls1._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object arg)
        {
            return ScalaRunTime$.MODULE$.scala$runtime$ScalaRunTime$$inner$1(arg, maxElements$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final int maxElements$1;

            public 
            {
                this.maxElements$1 = maxElements$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/ScalaRunTime$$anonfun$scala$runtime$ScalaRunTime$$inner$1$4

/* anonymous class */
    public static class .anonfun.scala.runtime.ScalaRunTime..inner._cls1._cls4 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object arg)
        {
            return ScalaRunTime$.MODULE$.scala$runtime$ScalaRunTime$$inner$1(arg, maxElements$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final int maxElements$1;

            public 
            {
                this.maxElements$1 = maxElements$1;
                super();
            }
    }

}
