// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Either.java

package fj.data;

import fj.*;
import fj.function.Effect1;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            List, Option, Array, Stream

public abstract class Either
{
    public final class RightProjection
        implements Iterable
    {

        public Iterator iterator()
        {
            return toCollection().iterator();
        }

        public Either either()
        {
            return e;
        }

        public Object valueE(P1 err)
        {
            if(e.isRight())
                return ((Right)e).b;
            else
                throw Bottom.error((String)err._1());
        }

        public Object value()
        {
            return valueE(P.p("right.value on Left"));
        }

        public Object orValue(P1 b)
        {
            return isRight() ? value() : b._1();
        }

        public Object on(F f)
        {
            return isRight() ? value() : f.f(e.left().value());
        }

        public Unit foreach(F f)
        {
            if(isRight())
                f.f(value());
            return Unit.unit();
        }

        public void foreachDoEffect(Effect1 f)
        {
            if(isRight())
                f.f(value());
        }

        public Either map(F f)
        {
            return ((Either) (isRight() ? new Right(f.f(value())) : new Left(e.left().value())));
        }

        public Either bind(F f)
        {
            return ((Either) (isRight() ? (Either)f.f(value()) : new Left(e.left().value())));
        }

        public Either sequence(Either e)
        {
            return bind(Function.constant(e));
        }

        public Option filter(F f)
        {
            return isRight() ? ((Boolean)f.f(value())).booleanValue() ? Option.some(new Right(value())) : Option.none() : Option.none();
        }

        public Either apply(Either e)
        {
            return e.right().bind(new F() {

                public Either f(F f)
                {
                    return map(f);
                }

                public volatile Object f(Object obj)
                {
                    return f((F)obj);
                }

                final RightProjection this$1;

                
                {
                    this.this$1 = RightProjection.this;
                    super();
                }
            }
);
        }

        public boolean forall(F f)
        {
            return isLeft() || ((Boolean)f.f(value())).booleanValue();
        }

        public boolean exists(F f)
        {
            return isRight() && ((Boolean)f.f(value())).booleanValue();
        }

        public List toList()
        {
            return isRight() ? List.single(value()) : List.nil();
        }

        public Option toOption()
        {
            return isRight() ? Option.some(value()) : Option.none();
        }

        public Array toArray()
        {
            if(isRight())
            {
                Object a[] = new Object[1];
                a[0] = value();
                return Array.mkArray(a);
            } else
            {
                return Array.empty();
            }
        }

        public Stream toStream()
        {
            return isRight() ? Stream.single(value()) : Stream.nil();
        }

        public Collection toCollection()
        {
            return toList().toCollection();
        }

        private final Either e;
        final Either this$0;

        private RightProjection(Either e)
        {
            this.this$0 = Either.this;
            super();
            this.e = e;
        }

    }

    public final class LeftProjection
        implements Iterable
    {

        public Iterator iterator()
        {
            return toCollection().iterator();
        }

        public Either either()
        {
            return e;
        }

        public Object valueE(P1 err)
        {
            if(e.isLeft())
                return ((Left)e).a;
            else
                throw Bottom.error((String)err._1());
        }

        public Object valueE(String err)
        {
            return valueE(P.p(err));
        }

        public Object value()
        {
            return valueE(P.p("left.value on Right"));
        }

        public Object orValue(P1 a)
        {
            return isLeft() ? value() : a._1();
        }

        public Object orValue(Object a)
        {
            return isLeft() ? value() : a;
        }

        public Object on(F f)
        {
            return isLeft() ? value() : f.f(e.right().value());
        }

        public Unit foreach(F f)
        {
            if(isLeft())
                f.f(value());
            return Unit.unit();
        }

        public void foreachDoEffect(Effect1 f)
        {
            if(isLeft())
                f.f(value());
        }

        public Either map(F f)
        {
            return ((Either) (isLeft() ? new Left(f.f(value())) : new Right(e.right().value())));
        }

        public Either bind(F f)
        {
            return ((Either) (isLeft() ? (Either)f.f(value()) : new Right(e.right().value())));
        }

        public Either sequence(Either e)
        {
            return bind(Function.constant(e));
        }

        public Option filter(F f)
        {
            return isLeft() ? ((Boolean)f.f(value())).booleanValue() ? Option.some(new Left(value())) : Option.none() : Option.none();
        }

        public Either apply(Either e)
        {
            return e.left().bind(new F() {

                public Either f(F f)
                {
                    return map(f);
                }

                public volatile Object f(Object obj)
                {
                    return f((F)obj);
                }

                final LeftProjection this$1;

                
                {
                    this.this$1 = LeftProjection.this;
                    super();
                }
            }
);
        }

        public boolean forall(F f)
        {
            return isRight() || ((Boolean)f.f(value())).booleanValue();
        }

        public boolean exists(F f)
        {
            return isLeft() && ((Boolean)f.f(value())).booleanValue();
        }

        public List toList()
        {
            return isLeft() ? List.single(value()) : List.nil();
        }

        public Option toOption()
        {
            return isLeft() ? Option.some(value()) : Option.none();
        }

        public Array toArray()
        {
            if(isLeft())
            {
                Object a[] = new Object[1];
                a[0] = value();
                return Array.mkArray(a);
            } else
            {
                return Array.mkArray(new Object[0]);
            }
        }

        public Stream toStream()
        {
            return isLeft() ? Stream.single(value()) : Stream.nil();
        }

        public Collection toCollection()
        {
            return toList().toCollection();
        }

        private final Either e;
        final Either this$0;

        private LeftProjection(Either e)
        {
            this.this$0 = Either.this;
            super();
            this.e = e;
        }

    }

    private static final class Right extends Either
    {

        public boolean isLeft()
        {
            return false;
        }

        public boolean isRight()
        {
            return true;
        }

        private final Object b;


        Right(Object b)
        {
            this.b = b;
        }
    }

    private static final class Left extends Either
    {

        public boolean isLeft()
        {
            return true;
        }

        public boolean isRight()
        {
            return false;
        }

        private final Object a;


        Left(Object a)
        {
            this.a = a;
        }
    }


    private Either()
    {
    }

    public final LeftProjection left()
    {
        return new LeftProjection(this);
    }

    public final RightProjection right()
    {
        return new RightProjection(this);
    }

    public abstract boolean isLeft();

    public abstract boolean isRight();

    public final Object either(F left, F right)
    {
        return isLeft() ? left.f(left().value()) : right.f(right().value());
    }

    public final Either swap()
    {
        return ((Either) (isLeft() ? new Right(((Left)this).a) : new Left(((Right)this).b)));
    }

    public static Either left(Object a)
    {
        return new Left(a);
    }

    public static F left_()
    {
        return new F() {

            public Either f(Object a)
            {
                return Either.left(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static F right_()
    {
        return new F() {

            public Either f(Object b)
            {
                return Either.right(b);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static Either right(Object b)
    {
        return new Right(b);
    }

    public static F leftMap_()
    {
        return new F() {

            public F f(final F axf)
            {
                return new F() {

                    public Either f(Either e)
                    {
                        return e.left().map(axf);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Either)obj);
                    }

                    final F val$axf;
                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        axf = f1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static F rightMap_()
    {
        return new F() {

            public F f(final F axf)
            {
                return new F() {

                    public Either f(Either e)
                    {
                        return e.right().map(axf);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Either)obj);
                    }

                    final F val$axf;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        axf = f1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public static Either joinLeft(Either e)
    {
        F id = Function.identity();
        return e.left().bind(id);
    }

    public static Either joinRight(Either e)
    {
        F id = Function.identity();
        return e.right().bind(id);
    }

    public static Either sequenceLeft(List a)
    {
        return a.isEmpty() ? left(List.nil()) : ((Either)a.head()).left().bind(new F(a) {

            public Either f(Object aa)
            {
                return Either.sequenceLeft(a.tail()).left().map(List.cons_(aa));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final List val$a;

            
            {
                a = list;
                super();
            }
        }
);
    }

    public static Either sequenceRight(List a)
    {
        return a.isEmpty() ? right(List.nil()) : ((Either)a.head()).right().bind(new F(a) {

            public Either f(Object bb)
            {
                return Either.sequenceRight(a.tail()).right().map(List.cons_(bb));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final List val$a;

            
            {
                a = list;
                super();
            }
        }
);
    }

    public static Object reduce(Either e)
    {
        return e.isLeft() ? e.left().value() : e.right().value();
    }

    public static Either iif(boolean c, P1 right, P1 left)
    {
        return ((Either) (c ? new Right(right._1()) : new Left(left._1())));
    }

    public static List lefts(List es)
    {
        return (List)es.foldRight(new F() {

            public F f(Either e)
            {
                return e. new F() {

                    public List f(List as)
                    {
                        return e.isLeft() ? as.cons(e.left().value()) : as;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final Either val$e;
                    final _cls7 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
, List.nil());
    }

    public static List rights(List es)
    {
        return (List)es.foldRight(new F() {

            public F f(Either e)
            {
                return e. new F() {

                    public List f(List bs)
                    {
                        return e.isRight() ? bs.cons(e.right().value()) : bs;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final Either val$e;
                    final _cls8 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
, List.nil());
    }

    public String toString()
    {
        return Show.eitherShow(Show.anyShow(), Show.anyShow()).showS(this);
    }

}
