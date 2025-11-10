// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Binders.scala

package scala.util.parsing.ast;

import scala.*;
import scala.collection.TraversableLike;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.runtime.AbstractFunction1;

/**
 * @deprecated Interface scala.util.parsing.ast.Mappable is deprecated
 */

public interface scala.util.parsing.ast.Mappable
{
    public interface Mapper
    {

        public abstract Object apply(Object obj, Function1 function1);
    }

    public interface Mappable
    {

        public abstract Object gmap(Mapper mapper);

        public abstract Object everywhere(Mapper mapper, Function1 function1);

        public abstract scala.util.parsing.ast.Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer();

        // Unreferenced inner class scala/util/parsing/ast/Mappable$Mappable$$anon$1

/* anonymous class */
        public class .anon._cls1
            implements Mapper
        {

            public Object apply(Object x, Function1 evidence$2)
            {
                return ((Mappable)evidence$2.apply(x)).everywhere(f$4, evidence$2);
            }

            private final Mapper f$4;

                public 
                {
                    this.f$4 = f$4;
                    super();
                }
        }

    }

    public abstract class Mappable.class
    {

        public static Object everywhere(Mappable $this, Mapper f, Function1 c)
        {
            return f.apply($this.gmap($this. new Mapper(f)         public class .anon._cls1
            implements Mapper
        {

            public Object apply(Object x, Function1 evidence$2)
            {
                return ((Mappable)evidence$2.apply(x)).everywhere(f$4, evidence$2);
            }

            private final Mapper f$4;

                public 
                {
                    this.f$4 = f$4;
                    super();
                }
        }
), c);
        }

        public static void $init$(Mappable mappable)
        {
        }
    }


    public abstract Mappable StringIsMappable(String s);

    public abstract Mappable ListIsMappable(List list, Function1 function1);

    public abstract Mappable OptionIsMappable(Option option, Function1 function1);

    // Unreferenced inner class scala/util/parsing/ast/Mappable$$anon$2

/* anonymous class */
    public class .anon._cls2
        implements Mappable
    {

        public Object everywhere(Mapper f, Function1 c)
        {
            return Mappable.class.everywhere(this, f, c);
        }

        public String gmap(Mapper f)
        {
            return (String)f.apply(s$1, new Serializable() {

                public final Mappable apply(String s)
                {
    public class .anon._cls2
        implements Mappable
    {

        public Object everywhere(Mapper f, Function1 c)
        {
            return Mappable.class.everywhere(this, f, c);
        }

        public String gmap(Mapper f)
        {
            return (String)f.apply(s$1, new Serializable()                     return $outer.outer().StringIsMappable(s);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((String)v1);
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls2 $outer;

                    public 
                    {
                        if(.anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls2.this;
                            super();
                            return;
                        }
                    }
            }
);
        }

        public scala.util.parsing.ast.Mappable scala$util$parsing$ast$Mappable$$anon$$$outer()
        {
            return $outer;
        }

        public scala.util.parsing.ast.Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer()
        {
            return $outer;
        }

        public volatile Object gmap(Mapper f)
        {
            return gmap(f);
        }

        private final scala.util.parsing.ast.Mappable $outer;
        private final String s$1;

            public 
            {
                if(scala.util.parsing.ast.Mappable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = scala.util.parsing.ast.Mappable.this;
                    this.s$1 = s$1;
                    super();
                    Mappable.class..init.(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/ast/Mappable$$anon$3

/* anonymous class */
    public class .anon._cls3
        implements Mappable
    {

        public Object everywhere(Mapper f, Function1 c)
        {
            return Mappable.class.everywhere(this, f, c);
        }

        public List gmap(Mapper f)
        {
            return ((List)xs$1.map(new Serializable(f) {

                public final Object apply(Object x)
                {
    public class .anon._cls3
        implements Mappable
    {

        public Object everywhere(Mapper f, Function1 c)
        {
            return Mappable.class.everywhere(this, f, c);
        }

        public List gmap(Mapper f)
        {
            return ((List)xs$1.map(new Serializable(f)                     return f$1.apply(x, $outer._fld1);
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls3 $outer;
                private final Mapper f$1;

                    public 
                    {
                        if(.anon._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls3.this;
                            this.f$1 = f$1;
                            super();
                            return;
                        }
                    }
            }
, List$.MODULE$.canBuildFrom())).toList();
        }

        public scala.util.parsing.ast.Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer()
        {
            return $outer;
        }

        public volatile Object gmap(Mapper f)
        {
            return gmap(f);
        }

        private final scala.util.parsing.ast.Mappable $outer;
        private final List xs$1;
        public final Function1 evidence$3$1;

            public 
            {
                if(scala.util.parsing.ast.Mappable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = scala.util.parsing.ast.Mappable.this;
                    this.xs$1 = xs$1;
                    this.evidence$3$1 = evidence$3$1;
                    super();
                    Mappable.class..init.(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/ast/Mappable$$anon$4

/* anonymous class */
    public class .anon._cls4
        implements Mappable
    {

        public Object everywhere(Mapper f, Function1 c)
        {
            return Mappable.class.everywhere(this, f, c);
        }

        public Option gmap(Mapper f)
        {
            Option option;
            Object obj;
            return ((Option) ((option = xs$2).isEmpty() ? None$.MODULE$ : new Some(f.apply(obj = option.get(), evidence$4$1))));
        }

        public scala.util.parsing.ast.Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer()
        {
            return $outer;
        }

        public volatile Object gmap(Mapper f)
        {
            return gmap(f);
        }

        private final scala.util.parsing.ast.Mappable $outer;
        private final Option xs$2;
        public final Function1 evidence$4$1;

            public 
            {
                if(scala.util.parsing.ast.Mappable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = scala.util.parsing.ast.Mappable.this;
                    this.xs$2 = xs$2;
                    this.evidence$4$1 = evidence$4$1;
                    super();
                    Mappable.class..init.(this);
                    return;
                }
            }
    }

}
