// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   List.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.runtime.*;
import scala.util.*;

// Referenced classes of package scala.collection.immutable:
//            Nil$, List, Stream

public final class List$ extends SeqFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ListBuffer();
    }

    public List empty()
    {
        return Nil$.MODULE$;
    }

    public List apply(Seq xs)
    {
        return xs.toList();
    }

    /**
     * @deprecated Method range is deprecated
     */

    public List range(int start, int end, Function1 step)
    {
        boolean up = step.apply$mcII$sp(start) > start;
        boolean down = step.apply$mcII$sp(start) < start;
        ListBuffer b = new ListBuffer();
        int i = start;
        do
        {
            if(up && i >= end || down && i <= end)
                return b.toList();
            b.$plus$eq(BoxesRunTime.boxToInteger(i));
            int next = step.apply$mcII$sp(i);
            if(i == next)
                throw new IllegalArgumentException((new StringBuilder()).append("the step function did not make any progress on ").append(BoxesRunTime.boxToInteger(i)).toString());
            i = next;
        } while(true);
    }

    /**
     * @deprecated Method make is deprecated
     */

    public List make(int n, Object elem)
    {
        ListBuffer b = new ListBuffer();
        for(int i = 0; i < n; i++)
            b.$plus$eq(elem);

        return b.toList();
    }

    /**
     * @deprecated Method flatten is deprecated
     */

    public List flatten(List xss)
    {
        List these1;
        ListBuffer b;
        b = new ListBuffer();
        these1 = xss;
_L2:
        if(these1.isEmpty())
            return b.toList();
        List xc1 = (List)these1.head();
        do
        {
label0:
            {
                if(!xc1.isEmpty())
                    break label0;
                these1 = (List)these1.tail();
            }
            if(true)
                continue;
            b.$plus$eq(xc1.head());
            xc1 = (List)xc1.tail();
        } while(true);
        if(true) goto _L2; else goto _L1
_L1:
    }

    /**
     * @deprecated Method unzip is deprecated
     */

    public Tuple2 unzip(List xs)
    {
        ListBuffer b1 = new ListBuffer();
        ListBuffer b2 = new ListBuffer();
        List xc = xs;
        do
        {
            if(xc.isEmpty())
                return new Tuple2(b1.toList(), b2.toList());
            b1.$plus$eq(((Tuple2)xc.head())._1());
            b2.$plus$eq(((Tuple2)xc.head())._2());
            xc = (List)xc.tail();
        } while(true);
    }

    /**
     * @deprecated Method unzip is deprecated
     */

    public Tuple2 unzip(Iterable xs)
    {
        return (Tuple2)xs.foldRight(new Tuple2(Nil$.MODULE$, Nil$.MODULE$), new Serializable() {

            public final Tuple2 apply(Tuple2 x0$1, Tuple2 x1$1)
            {
                Tuple2 tuple2 = new Tuple2(x0$1, x1$1);
                if(tuple2 != null && tuple2._1() != null && tuple2._2() != null)
                {
                    Object obj = ((Tuple2)tuple2._1())._1();
                    Object obj1;
                    return new Tuple2(((List)((Tuple2)tuple2._2())._1()).$colon$colon(obj), ((List)((Tuple2)tuple2._2())._2()).$colon$colon(obj1 = ((Tuple2)tuple2._1())._2()));
                } else
                {
                    throw new MatchError(tuple2);
                }
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Tuple2)v1, (Tuple2)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    /**
     * @deprecated Method lefts is deprecated
     */

    public List lefts(Iterable es)
    {
        return (List)es.foldRight(Nil$.MODULE$, new Serializable() {

            public final List apply(Either e, List as)
            {
label0:
                {
                    List list;
                    if(e instanceof Left)
                    {
                        Left left = (Left)e;
                        Object obj = left.a();
                        list = as.$colon$colon(obj);
                    } else
                    {
                        if(!(e instanceof Right))
                            break label0;
                        list = as;
                    }
                    return list;
                }
                throw new MatchError(e);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Either)v1, (List)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    /**
     * @deprecated Method rights is deprecated
     */

    public List rights(Iterable es)
    {
        return (List)es.foldRight(Nil$.MODULE$, new Serializable() {

            public final List apply(Either e, List bs)
            {
label0:
                {
                    List list;
                    if(e instanceof Left)
                    {
                        list = bs;
                    } else
                    {
                        if(!(e instanceof Right))
                            break label0;
                        Right right = (Right)e;
                        Object obj = right.b();
                        list = bs.$colon$colon(obj);
                    }
                    return list;
                }
                throw new MatchError(e);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Either)v1, (List)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    /**
     * @deprecated Method separate is deprecated
     */

    public Tuple2 separate(Iterable es)
    {
        return (Tuple2)es.foldRight(new Tuple2(Nil$.MODULE$, Nil$.MODULE$), new Serializable() {

            public final Tuple2 apply(Either x0$2, Tuple2 x1$2)
            {
                Tuple2 tuple2;
label0:
                {
                    Tuple2 tuple2_1;
label1:
                    {
                        tuple2 = new Tuple2(x0$2, x1$2);
                        if(tuple2 != null && (tuple2._1() instanceof Left))
                        {
                            Left left = (Left)tuple2._1();
                            if(tuple2._2() != null)
                            {
                                Object obj = left.a();
                                tuple2_1 = new Tuple2(((List)((Tuple2)tuple2._2())._1()).$colon$colon(obj), ((Tuple2)tuple2._2())._2());
                                break label1;
                            }
                        }
                        if(tuple2 == null || !(tuple2._1() instanceof Right))
                            break label0;
                        Right right = (Right)tuple2._1();
                        if(tuple2._2() == null)
                            break label0;
                        Object obj1;
                        tuple2_1 = new Tuple2(((Tuple2)tuple2._2())._1(), ((List)((Tuple2)tuple2._2())._2()).$colon$colon(obj1 = right.b()));
                    }
                    return tuple2_1;
                }
                throw new MatchError(tuple2);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Either)v1, (Tuple2)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    /**
     * @deprecated Method fromIterator is deprecated
     */

    public List fromIterator(Iterator it)
    {
        return it.toList();
    }

    /**
     * @deprecated Method fromArray is deprecated
     */

    public List fromArray(Object arr)
    {
        return fromArray(arr, 0, ScalaRunTime$.MODULE$.array_length(arr));
    }

    /**
     * @deprecated Method fromArray is deprecated
     */

    public List fromArray(Object arr, int start, int len)
    {
        List res = Nil$.MODULE$;
        for(int i = start + len; i > start;)
        {
            i--;
            Object obj = ScalaRunTime$.MODULE$.array_apply(arr, i);
            res = res.$colon$colon(obj);
        }

        return res;
    }

    /**
     * @deprecated Method map2 is deprecated
     */

    public List map2(List xs, List ys, Function2 f)
    {
        ListBuffer b = new ListBuffer();
        List xc = xs;
        List yc = ys;
        do
        {
            if(xc.isEmpty() || yc.isEmpty())
                return b.toList();
            b.$plus$eq(f.apply(xc.head(), yc.head()));
            xc = (List)xc.tail();
            yc = (List)yc.tail();
        } while(true);
    }

    /**
     * @deprecated Method forall2 is deprecated
     */

    public boolean forall2(List xs, List ys, Function2 f)
    {
        List xc = xs;
        List yc = ys;
        do
        {
            if(xc.isEmpty() || yc.isEmpty())
                return true;
            if(BoxesRunTime.unboxToBoolean(f.apply(xc.head(), yc.head())))
            {
                xc = (List)xc.tail();
                yc = (List)yc.tail();
            } else
            {
                return false;
            }
        } while(true);
    }

    /**
     * @deprecated Method exists2 is deprecated
     */

    public boolean exists2(List xs, List ys, Function2 f)
    {
        List xc = xs;
        List yc = ys;
        do
        {
            if(xc.isEmpty() || yc.isEmpty())
                return false;
            if(BoxesRunTime.unboxToBoolean(f.apply(xc.head(), yc.head())))
                return true;
            xc = (List)xc.tail();
            yc = (List)yc.tail();
        } while(true);
    }

    /**
     * @deprecated Method transpose is deprecated
     */

    public List transpose(List xss)
    {
        ListBuffer buf = new ListBuffer();
        List yss = xss;
        do
        {
            if(((SeqLike)yss.head()).isEmpty())
                return buf.toList();
            buf.$plus$eq(yss.map(new Serializable() {

                public final Object apply(List x$12)
                {
                    return x$12.head();
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((List)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, canBuildFrom()));
            yss = (List)yss.map(new Serializable() {

                public final List apply(List x$13)
                {
                    return (List)x$13.tail();
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((List)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, canBuildFrom());
        } while(true);
    }

    public volatile GenTraversable apply(Seq elems)
    {
        return apply(elems);
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private List$()
    {
    }

    public static final List$ MODULE$ = this;

    static 
    {
        new List$();
    }

    // Unreferenced inner class scala/collection/immutable/List$$anonfun$toStream$1

/* anonymous class */
    public class anonfun.toStream._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return ((List)$outer.tail()).toStream();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final List $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/List$$anonfun$foldRight$1

/* anonymous class */
    public class anonfun.foldRight._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object right, Object left)
        {
            return op$1.apply(left, right);
        }

        public static final long serialVersionUID = 0L;
        private final Function2 op$1;

            public 
            {
                this.op$1 = op$1;
                super();
            }
    }

}
