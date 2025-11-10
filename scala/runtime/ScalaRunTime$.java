// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaRunTime.scala

package scala.runtime;

import java.io.PrintStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import scala.Console$;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Predef$;
import scala.Product;
import scala.Product1;
import scala.Serializable;
import scala.StringContext;
import scala.Tuple2;
import scala.UninitializedError;
import scala.collection.AbstractIterator;
import scala.collection.IndexedSeqOptimized;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Map;
import scala.collection.Seq;
import scala.collection.Traversable;
import scala.collection.Traversable$;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.Sorted;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.IndexedSeq$;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.NumericRange;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.immutable.Set;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.WrappedArray$;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.reflect.package$;
import scala.sys.SystemProperties;
import scala.util.hashing.MurmurHash3$;
import scala.xml.MetaData;
import scala.xml.Node;

// Referenced classes of package scala.runtime:
//            BoxedUnit, BoxesRunTime, ArrayRuntime, IntRef, 
//            RichInt$, RichChar$, AbstractFunction1

public final class ScalaRunTime$
{

    public boolean isArray(Object x)
    {
        return isArray(x, 1);
    }

    public boolean isArray(Object x, int atLevel)
    {
        return x != null && isArrayClass(x.getClass(), atLevel);
    }

    private boolean isArrayClass(Class clazz, int atLevel)
    {
_L5:
        if(!clazz.isArray())
            break; /* Loop/switch isn't completed */
        if(atLevel != 1) goto _L2; else goto _L1
_L1:
        true;
          goto _L3
_L2:
        atLevel--;
        clazz = clazz.getComponentType();
        if(true) goto _L5; else goto _L4
_L4:
        false;
_L3:
        return;
    }

    public boolean isValueClass(Class clazz)
    {
        return clazz.isPrimitive();
    }

    public boolean isTuple(Object x)
    {
        return x != null && tupleNames().apply(x.getClass().getName());
    }

    public boolean isAnyVal(Object x)
    {
        boolean flag;
        if(x instanceof Byte)
            flag = true;
        else
        if(x instanceof Short)
            flag = true;
        else
        if(x instanceof Character)
            flag = true;
        else
        if(x instanceof Integer)
            flag = true;
        else
        if(x instanceof Long)
            flag = true;
        else
        if(x instanceof Float)
            flag = true;
        else
        if(x instanceof Double)
            flag = true;
        else
        if(x instanceof Boolean)
            flag = true;
        else
        if(x instanceof BoxedUnit)
            flag = true;
        else
            flag = false;
        boolean flag1;
        if(flag)
            flag1 = true;
        else
            flag1 = false;
        return flag1;
    }

    private Set tupleNames()
    {
        return tupleNames;
    }

    public Class arrayClass(Class clazz)
    {
        clazz;
        Class class1 = Void.TYPE;
        if(clazz != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(class1 == null) goto _L4; else goto _L3
_L2:
        class1;
        equals();
        JVM INSTR ifeq 29;
           goto _L4 _L3
_L4:
        [Lscala/runtime/BoxedUnit;;
          goto _L5
_L3:
        Array.newInstance(clazz, 0).getClass();
_L5:
        return;
    }

    public Class arrayElementClass(Object schematic)
    {
label0:
        {
            Class class2;
            if(schematic instanceof Class)
            {
                Class class1 = (Class)schematic;
                class2 = class1.getComponentType();
            } else
            {
                if(!(schematic instanceof ClassTag))
                    break label0;
                ClassTag classtag = (ClassTag)schematic;
                class2 = classtag.runtimeClass();
            }
            return class2;
        }
        throw new UnsupportedOperationException((new StringContext(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
            "unsupported schematic ", " (", ")"
        })))).s(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            schematic, schematic.getClass()
        })))));
    }

    public Class anyValClass(Object value, ClassTag evidence$1)
    {
        return package$.MODULE$.classTag(evidence$1).runtimeClass();
    }

    public Object array_apply(Object xs, int idx)
    {
label0:
        {
            Object obj;
            if(xs instanceof Object[])
            {
                Object aobj[] = (Object[])xs;
                obj = aobj[idx];
            } else
            if(xs instanceof int[])
            {
                int ai[] = (int[])xs;
                obj = BoxesRunTime.boxToInteger(ai[idx]);
            } else
            if(xs instanceof double[])
            {
                double ad[] = (double[])xs;
                obj = BoxesRunTime.boxToDouble(ad[idx]);
            } else
            if(xs instanceof long[])
            {
                long al[] = (long[])xs;
                obj = BoxesRunTime.boxToLong(al[idx]);
            } else
            if(xs instanceof float[])
            {
                float af[] = (float[])xs;
                obj = BoxesRunTime.boxToFloat(af[idx]);
            } else
            if(xs instanceof char[])
            {
                char ac[] = (char[])xs;
                obj = BoxesRunTime.boxToCharacter(ac[idx]);
            } else
            if(xs instanceof byte[])
            {
                byte abyte0[] = (byte[])xs;
                obj = BoxesRunTime.boxToByte(abyte0[idx]);
            } else
            if(xs instanceof short[])
            {
                short aword0[] = (short[])xs;
                obj = BoxesRunTime.boxToShort(aword0[idx]);
            } else
            if(xs instanceof boolean[])
            {
                boolean aflag[] = (boolean[])xs;
                obj = BoxesRunTime.boxToBoolean(aflag[idx]);
            } else
            {
                if(!(xs instanceof BoxedUnit[]))
                    break label0;
                BoxedUnit aboxedunit[] = (BoxedUnit[])xs;
                obj = aboxedunit[idx];
            }
            return obj;
        }
        if(xs == null)
            throw new NullPointerException();
        else
            throw new MatchError(xs);
    }

    public void array_update(Object xs, int idx, Object value)
    {
label0:
        {
            if(xs instanceof Object[])
            {
                Object aobj[] = (Object[])xs;
                aobj[idx] = value;
            } else
            if(xs instanceof int[])
            {
                int ai[] = (int[])xs;
                ai[idx] = BoxesRunTime.unboxToInt(value);
            } else
            if(xs instanceof double[])
            {
                double ad[] = (double[])xs;
                ad[idx] = BoxesRunTime.unboxToDouble(value);
            } else
            if(xs instanceof long[])
            {
                long al[] = (long[])xs;
                al[idx] = BoxesRunTime.unboxToLong(value);
            } else
            if(xs instanceof float[])
            {
                float af[] = (float[])xs;
                af[idx] = BoxesRunTime.unboxToFloat(value);
            } else
            if(xs instanceof char[])
            {
                char ac[] = (char[])xs;
                ac[idx] = BoxesRunTime.unboxToChar(value);
            } else
            if(xs instanceof byte[])
            {
                byte abyte0[] = (byte[])xs;
                abyte0[idx] = BoxesRunTime.unboxToByte(value);
            } else
            if(xs instanceof short[])
            {
                short aword0[] = (short[])xs;
                aword0[idx] = BoxesRunTime.unboxToShort(value);
            } else
            if(xs instanceof boolean[])
            {
                boolean aflag[] = (boolean[])xs;
                aflag[idx] = BoxesRunTime.unboxToBoolean(value);
            } else
            {
                if(!(xs instanceof BoxedUnit[]))
                    break label0;
                BoxedUnit aboxedunit[] = (BoxedUnit[])xs;
                aboxedunit[idx] = (BoxedUnit)value;
            }
            return;
        }
        if(xs == null)
            throw new NullPointerException();
        else
            throw new MatchError(xs);
    }

    public int array_length(Object xs)
    {
label0:
        {
            int i;
            if(xs instanceof Object[])
            {
                Object aobj[] = (Object[])xs;
                i = aobj.length;
            } else
            if(xs instanceof int[])
            {
                int ai[] = (int[])xs;
                i = ai.length;
            } else
            if(xs instanceof double[])
            {
                double ad[] = (double[])xs;
                i = ad.length;
            } else
            if(xs instanceof long[])
            {
                long al[] = (long[])xs;
                i = al.length;
            } else
            if(xs instanceof float[])
            {
                float af[] = (float[])xs;
                i = af.length;
            } else
            if(xs instanceof char[])
            {
                char ac[] = (char[])xs;
                i = ac.length;
            } else
            if(xs instanceof byte[])
            {
                byte abyte0[] = (byte[])xs;
                i = abyte0.length;
            } else
            if(xs instanceof short[])
            {
                short aword0[] = (short[])xs;
                i = aword0.length;
            } else
            if(xs instanceof boolean[])
            {
                boolean aflag[] = (boolean[])xs;
                i = aflag.length;
            } else
            {
                if(!(xs instanceof BoxedUnit[]))
                    break label0;
                BoxedUnit aboxedunit[] = (BoxedUnit[])xs;
                i = aboxedunit.length;
            }
            return i;
        }
        if(xs == null)
            throw new NullPointerException();
        else
            throw new MatchError(xs);
    }

    public Object array_clone(Object xs)
    {
label0:
        {
            Object aobj1[];
            if(xs instanceof Object[])
            {
                Object aobj[] = (Object[])xs;
                aobj1 = ArrayRuntime.cloneArray(aobj);
            } else
            if(xs instanceof int[])
            {
                int ai[] = (int[])xs;
                aobj1 = ArrayRuntime.cloneArray(ai);
            } else
            if(xs instanceof double[])
            {
                double ad[] = (double[])xs;
                aobj1 = ArrayRuntime.cloneArray(ad);
            } else
            if(xs instanceof long[])
            {
                long al[] = (long[])xs;
                aobj1 = ArrayRuntime.cloneArray(al);
            } else
            if(xs instanceof float[])
            {
                float af[] = (float[])xs;
                aobj1 = ArrayRuntime.cloneArray(af);
            } else
            if(xs instanceof char[])
            {
                char ac[] = (char[])xs;
                aobj1 = ArrayRuntime.cloneArray(ac);
            } else
            if(xs instanceof byte[])
            {
                byte abyte0[] = (byte[])xs;
                aobj1 = ArrayRuntime.cloneArray(abyte0);
            } else
            if(xs instanceof short[])
            {
                short aword0[] = (short[])xs;
                aobj1 = ArrayRuntime.cloneArray(aword0);
            } else
            if(xs instanceof boolean[])
            {
                boolean aflag[] = (boolean[])xs;
                aobj1 = ArrayRuntime.cloneArray(aflag);
            } else
            {
                if(!(xs instanceof BoxedUnit[]))
                    break label0;
                BoxedUnit aboxedunit[] = (BoxedUnit[])xs;
                aobj1 = aboxedunit;
            }
            return ((Object) (aobj1));
        }
        if(xs == null)
            throw new NullPointerException();
        else
            throw new MatchError(xs);
    }

    public Object[] toObjectArray(Object src)
    {
        Object aobj1[];
        Range range1;
        if(src instanceof Object[])
        {
            Object aobj[] = (Object[])src;
            aobj1 = aobj;
        } else
        {
            int length = array_length(src);
            Object dest[] = new Object[length];
            Predef$ predef$ = Predef$.MODULE$;
            Range$ range$ = Range$.MODULE$;
            Serializable serializable;
            Range range;
            range1 = new Range(0, length, 1);
            serializable = new Serializable(src, dest) {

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
;
            range = range1;
            if(range1.validateRangeBoundaries(serializable))
            {
                int i1 = range.start();
                int terminal1 = range.terminalElement();
                int step1 = range.step();
                for(; i1 != terminal1; i1 += step1)
                    MODULE$.array_update(((Object) (dest)), i1, MODULE$.array_apply(src, i1));

            }
            aobj1 = dest;
        }
        return aobj1;
    }

    public Object[] toArray(Seq xs)
    {
        Object arr[] = new Object[xs.length()];
        IntRef i = new IntRef(0);
        xs.foreach(new Serializable(arr, i) {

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
);
        return arr;
    }

    public Method ensureAccessible(Method m)
    {
        if(!m.isAccessible())
            try
            {
                m.setAccessible(true);
            }
            catch(SecurityException _ex) { }
        return m;
    }

    public Object checkInitialized(Object x)
    {
        if(x == null)
            throw new UninitializedError();
        else
            return x;
    }

    public String _toString(Product x)
    {
        return x.productIterator().mkString((new StringBuilder()).append(x.productPrefix()).append("(").toString(), ",", ")");
    }

    public int _hashCode(Product x)
    {
        return MurmurHash3$.MODULE$.productHash(x);
    }

    public Iterator typedProductIterator(Product x)
    {
        return new AbstractIterator(x) {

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
;
    }

    public boolean inlinedEquals(Object x, Object y)
    {
        return x != y ? x != null ? (x instanceof Number) ? BoxesRunTime.equalsNumObject((Number)x, y) : (x instanceof Character) ? BoxesRunTime.equalsCharObject((Character)x, y) : x.equals(y) : false : true;
    }

    public boolean _equals(Product x, Object y)
    {
        boolean flag;
label0:
        {
            if(y instanceof Product)
            {
                Product product = (Product)y;
                if(x.productArity() == product.productArity())
                {
                    flag = x.productIterator().sameElements(product.productIterator());
                    break label0;
                }
            }
            flag = false;
        }
        return flag;
    }

    public int hash(Object x)
    {
        return x != null ? (x instanceof Number) ? BoxesRunTime.hashFromNumber((Number)x) : x.hashCode() : 0;
    }

    public int hash(double dv)
    {
        int iv = (int)dv;
        if((double)iv == dv)
            return iv;
        long lv = (long)dv;
        if((double)lv == dv)
        {
            return BoxesRunTime.boxToLong(lv).hashCode();
        } else
        {
            float fv = (float)dv;
            return (double)fv != dv ? BoxesRunTime.boxToDouble(dv).hashCode() : BoxesRunTime.boxToFloat(fv).hashCode();
        }
    }

    public int hash(float fv)
    {
        int iv = (int)fv;
        if((float)iv == fv)
            return iv;
        long lv = (long)fv;
        if((double)lv == (double)fv)
            return hash(lv);
        else
            return BoxesRunTime.boxToFloat(fv).hashCode();
    }

    public int hash(long lv)
    {
        int low = (int)lv;
        int lowSign = low >>> 31;
        int high = (int)(lv >>> 32);
        return low ^ high + lowSign;
    }

    public int hash(Number x)
    {
        return BoxesRunTime.hashFromNumber(x);
    }

    public int hash(int x)
    {
        return x;
    }

    public int hash(short x)
    {
        return x;
    }

    public int hash(byte x)
    {
        return x;
    }

    public int hash(char x)
    {
        return x;
    }

    public int hash(boolean x)
    {
        return x ? BoxesRunTime.boxToBoolean(true).hashCode() : BoxesRunTime.boxToBoolean(false).hashCode();
    }

    public int hash(BoxedUnit x)
    {
        return 0;
    }

    public boolean sameElements(Seq xs1, Seq xs2)
    {
        return xs1.sameElements(xs2);
    }

    public String stringOf(Object arg)
    {
        return stringOf(arg, 0x7fffffff);
    }

    public String stringOf(Object arg, int maxElements)
    {
        scala$runtime$ScalaRunTime$$inner$1(arg, maxElements);
          goto _L1
        Exception exception;
        exception;
        boolean flag;
        if(exception instanceof StackOverflowError)
            flag = true;
        else
        if(exception instanceof UnsupportedOperationException)
            flag = true;
        else
        if(exception instanceof AssertionError)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L3; else goto _L2
_L2:
        String.valueOf(arg);
_L1:
        return;
_L3:
        throw exception;
    }

    public String replStringOf(Object arg, int maxElements)
    {
        String s = stringOf(arg, maxElements);
        String nl = s.contains("\n") ? "\n" : "";
        return (new StringBuilder()).append(nl).append(s).append("\n").toString();
    }

    public void checkZip(String what, TraversableOnce coll1, TraversableOnce coll2)
    {
        if(scala.sys.package$.MODULE$.props().contains("scala.debug.zip"))
        {
            IndexedSeq xs = coll1.toIndexedSeq();
            IndexedSeq ys = coll2.toIndexedSeq();
            if(xs.length() != ys.length())
            {
                Console$.MODULE$.err().println((new StringBuilder()).append("Mismatched zip in ").append(what).append(":\n").append("  this: ").append(xs.mkString(", ")).append("\n").append("  that: ").append(ys.mkString(", ")).toString());
                Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])(new Exception()).getStackTrace()).drop(2)).take(10)).foreach(new Serializable() {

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
);
            }
        }
    }

    private final String packageOf$1(Object x)
    {
        Package package1 = x.getClass().getPackage();
        String s;
        if(package1 == null)
            s = "";
        else
            s = package1.getName();
        return s;
    }

    private final boolean isScalaClass$1(Object x)
    {
        return packageOf$1(x).startsWith("scala.");
    }

    private final boolean isScalaCompilerClass$1(Object x)
    {
        return packageOf$1(x).startsWith("scala.tools.nsc.");
    }

    private final boolean useOwnToString$1(Object x)
    {
        boolean flag;
        if(x instanceof Node)
            flag = true;
        else
        if(x instanceof MetaData)
            flag = true;
        else
            flag = false;
        boolean flag2;
        if(flag)
        {
            flag2 = true;
        } else
        {
            boolean flag1;
            if(x instanceof Range)
                flag1 = true;
            else
            if(x instanceof NumericRange)
                flag1 = true;
            else
                flag1 = false;
            if(flag1)
                flag2 = true;
            else
            if(x instanceof Sorted)
                flag2 = true;
            else
            if(x instanceof StringLike)
                flag2 = true;
            else
            if(x instanceof TraversableView)
                flag2 = true;
            else
            if(x instanceof Traversable)
            {
                Traversable traversable = (Traversable)x;
                flag2 = !traversable.hasDefiniteSize() || !isScalaClass$1(traversable) || isScalaCompilerClass$1(traversable);
            } else
            {
                flag2 = false;
            }
        }
        return flag2;
    }

    public final String scala$runtime$ScalaRunTime$$mapInner$1(Object arg, int maxElements$1)
    {
        String s;
        if(arg instanceof Tuple2)
        {
            Tuple2 tuple2 = (Tuple2)arg;
            s = (new StringBuilder()).append(scala$runtime$ScalaRunTime$$inner$1(tuple2._1(), maxElements$1)).append(" -> ").append(scala$runtime$ScalaRunTime$$inner$1(tuple2._2(), maxElements$1)).toString();
        } else
        {
            s = scala$runtime$ScalaRunTime$$inner$1(arg, maxElements$1);
        }
        return s;
    }

    private final String arrayToString$1(Object x, int maxElements$1)
    {
        Class class1 = x.getClass().getComponentType();
        class1;
        if(class1 != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(scala/runtime/BoxedUnit == null) goto _L4; else goto _L3
_L2:
        scala/runtime/BoxedUnit;
        equals();
        JVM INSTR ifeq 97;
           goto _L4 _L3
_L4:
        int i;
        Predef$ predef$ = Predef$.MODULE$;
        i = array_length(x);
        Predef$ predef$1 = Predef$.MODULE$;
        ((TraversableOnce)RichInt$.MODULE$.until$extension0(0, RichInt$.MODULE$.min$extension(i, maxElements$1)).map(new Serializable() {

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
, IndexedSeq$.MODULE$.canBuildFrom())).mkString("Array(", ", ", ")");
          goto _L5
_L3:
        ((TraversableOnce)((TraversableLike)WrappedArray$.MODULE$.make(x).take(maxElements$1)).map(new Serializable(maxElements$1) {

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
, WrappedArray$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(java/lang/String)))).mkString("Array(", ", ", ")");
_L5:
        return;
    }

    public final String scala$runtime$ScalaRunTime$$inner$1(Object arg, int maxElements$1)
    {
        String s1;
        if(arg == null)
        {
            s1 = "null";
            break MISSING_BLOCK_LABEL_591;
        }
        "";
        if("" != null)
            break MISSING_BLOCK_LABEL_27;
        JVM INSTR pop ;
        if(arg != null)
            break MISSING_BLOCK_LABEL_42;
        break MISSING_BLOCK_LABEL_34;
        arg;
        equals();
        JVM INSTR ifeq 42;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_34;
_L2:
        break MISSING_BLOCK_LABEL_42;
        s1 = "\"\"";
        break MISSING_BLOCK_LABEL_591;
label0:
        {
            String s;
label1:
            {
                if(!(arg instanceof String))
                    break label0;
                s = (String)arg;
                Predef$ predef$ = Predef$.MODULE$;
                char c = BoxesRunTime.unboxToChar((new StringOps(s)).head());
                Predef$ predef$1 = Predef$.MODULE$;
                if(!RichChar$.MODULE$.isWhitespace$extension(c))
                {
                    Predef$ predef$2 = Predef$.MODULE$;
                    char c1 = BoxesRunTime.unboxToChar((new StringOps(s)).last());
                    Predef$ predef$3 = Predef$.MODULE$;
                    if(!RichChar$.MODULE$.isWhitespace$extension(c1))
                        break label1;
                }
                s1 = (new StringBuilder()).append("\"").append(s).append("\"").toString();
                break MISSING_BLOCK_LABEL_591;
            }
            s1 = s;
            break MISSING_BLOCK_LABEL_591;
        }
        if(useOwnToString$1(arg))
        {
            s1 = arg.toString();
            break MISSING_BLOCK_LABEL_591;
        }
        if((arg instanceof Object) && isArray(arg))
        {
            s1 = arrayToString$1(arg, maxElements$1);
            break MISSING_BLOCK_LABEL_591;
        }
        if(arg instanceof Map)
        {
            Map map = (Map)arg;
            s1 = map.iterator().take(maxElements$1).map(new Serializable(maxElements$1) {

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
).mkString((new StringBuilder()).append(map.stringPrefix()).append("(").toString(), ", ", ")");
            break MISSING_BLOCK_LABEL_591;
        }
        if(arg instanceof Iterable)
        {
            Iterable iterable = (Iterable)arg;
            s1 = iterable.iterator().take(maxElements$1).map(new Serializable(maxElements$1) {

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
).mkString((new StringBuilder()).append(iterable.stringPrefix()).append("(").toString(), ", ", ")");
            break MISSING_BLOCK_LABEL_591;
        }
        if(arg instanceof Traversable)
        {
            Traversable traversable = (Traversable)arg;
            s1 = ((TraversableOnce)((TraversableLike)traversable.take(maxElements$1)).map(new Serializable(maxElements$1) {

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
, Traversable$.MODULE$.canBuildFrom())).mkString((new StringBuilder()).append(traversable.stringPrefix()).append("(").toString(), ", ", ")");
            break MISSING_BLOCK_LABEL_591;
        }
        if(arg instanceof Product1)
        {
            Product1 product1 = (Product1)arg;
            if(isTuple(product1))
            {
                s1 = (new StringBuilder()).append("(").append(scala$runtime$ScalaRunTime$$inner$1(product1._1(), maxElements$1)).append(",)").toString();
                break MISSING_BLOCK_LABEL_591;
            }
        }
        if(arg instanceof Product)
        {
            Product product = (Product)arg;
            if(isTuple(product))
            {
                s1 = product.productIterator().map(new Serializable(maxElements$1) {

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
).mkString("(", ",", ")");
                break MISSING_BLOCK_LABEL_591;
            }
        }
        s1 = arg.toString();
        return s1;
    }

    private ScalaRunTime$()
    {
        int i = 22;
        List names = Nil$.MODULE$;
        for(; i >= 1; i--)
            names = names.$colon$colon((new StringBuilder()).append("scala.Tuple").append(String.valueOf(i)).toString());

        tupleNames = names.toSet();
    }

    public static final ScalaRunTime$ MODULE$ = this;
    private final Set tupleNames;

    static 
    {
        new ScalaRunTime$();
    }
}
