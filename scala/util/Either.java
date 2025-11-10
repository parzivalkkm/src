// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Either.scala

package scala.util;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.runtime.*;

// Referenced classes of package scala.util:
//            Either$, Left, Right

public abstract class Either
{
    public static class LeftProjection
        implements Product, Serializable
    {

        public Either e()
        {
            return e;
        }

        public Object get()
        {
            Either either = e();
            if(either instanceof Left)
            {
                Left left1 = (Left)either;
                return left1.a();
            }
            if(either instanceof Right)
                throw new NoSuchElementException("Either.left.value on Right");
            else
                throw new MatchError(either);
        }

        public Object foreach(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = f.apply(left1.a());
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    obj = BoxedUnit.UNIT;
                }
                return obj;
            }
            throw new MatchError(either);
        }

        public Object getOrElse(Function0 or)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = left1.a();
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    obj = or.apply();
                }
                return obj;
            }
            throw new MatchError(either);
        }

        public boolean forall(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                boolean flag;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    flag = BoxesRunTime.unboxToBoolean(f.apply(left1.a()));
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    flag = true;
                }
                return flag;
            }
            throw new MatchError(either);
        }

        public boolean exists(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                boolean flag;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    flag = BoxesRunTime.unboxToBoolean(f.apply(left1.a()));
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    flag = false;
                }
                return flag;
            }
            throw new MatchError(either);
        }

        public Either flatMap(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = (Either)f.apply(left1.a());
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = new Right(right1.b());
                }
                return ((Either) (obj));
            }
            throw new MatchError(either);
        }

        public Either map(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = new Left(f.apply(left1.a()));
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = new Right(right1.b());
                }
                return ((Either) (obj));
            }
            throw new MatchError(either);
        }

        public Option filter(Function1 p)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = BoxesRunTime.unboxToBoolean(p.apply(left1.a())) ? ((Object) (new Some(new Left(left1.a())))) : ((Object) (None$.MODULE$));
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    obj = None$.MODULE$;
                }
                return ((Option) (obj));
            }
            throw new MatchError(either);
        }

        public Seq toSeq()
        {
            Either either;
label0:
            {
                either = e();
                Seq seq;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    seq = (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        left1.a()
                    }))));
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    seq = (Seq)Seq$.MODULE$.empty();
                }
                return seq;
            }
            throw new MatchError(either);
        }

        public Option toOption()
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = new Some(left1.a());
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    obj = None$.MODULE$;
                }
                return ((Option) (obj));
            }
            throw new MatchError(either);
        }

        public LeftProjection copy(Either e)
        {
            return new LeftProjection(e);
        }

        public Either copy$default$1()
        {
            return e();
        }

        public String productPrefix()
        {
            return "LeftProjection";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return e();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof LeftProjection;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if(x$1 instanceof LeftProjection)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Either either;
            Either either1;
            LeftProjection leftprojection = (LeftProjection)x$1;
            either1 = e();
            either1;
            either1;
            either = leftprojection.e();
            JVM INSTR ifnonnull 51;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(either == null) goto _L8; else goto _L7
_L6:
            either;
            equals();
            JVM INSTR ifeq 63;
               goto _L8 _L7
_L8:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L9
_L4:
            false;
_L9:
            return;
        }

        private final Either e;

        public LeftProjection(Either e)
        {
            this.e = e;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public static class LeftProjection.
        implements Serializable
    {

        public final String toString()
        {
            return "LeftProjection";
        }

        public LeftProjection apply(Either e)
        {
            return new LeftProjection(e);
        }

        public Option unapply(LeftProjection x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.e()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final LeftProjection. MODULE$ = this;

        static 
        {
            new LeftProjection.();
        }

        public LeftProjection.()
        {
        }
    }

    public static class MergeableEither
    {

        public Object merge()
        {
            Either either;
label0:
            {
                either = x;
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = left1.a();
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = right1.b();
                }
                return obj;
            }
            throw new MatchError(either);
        }

        private final Either x;

        public MergeableEither(Either x)
        {
            this.x = x;
            super();
        }
    }

    public static class RightProjection
        implements Product, Serializable
    {

        public Either e()
        {
            return e;
        }

        public Object get()
        {
            Either either = e();
            if(either instanceof Left)
                throw new NoSuchElementException("Either.right.value on Left");
            if(either instanceof Right)
            {
                Right right1 = (Right)either;
                return right1.b();
            } else
            {
                throw new MatchError(either);
            }
        }

        public Object foreach(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    obj = BoxedUnit.UNIT;
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = f.apply(right1.b());
                }
                return obj;
            }
            throw new MatchError(either);
        }

        public Object getOrElse(Function0 or)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    obj = or.apply();
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = right1.b();
                }
                return obj;
            }
            throw new MatchError(either);
        }

        public boolean forall(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                boolean flag;
                if(either instanceof Left)
                {
                    flag = true;
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    flag = BoxesRunTime.unboxToBoolean(f.apply(right1.b()));
                }
                return flag;
            }
            throw new MatchError(either);
        }

        public boolean exists(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                boolean flag;
                if(either instanceof Left)
                {
                    flag = false;
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    flag = BoxesRunTime.unboxToBoolean(f.apply(right1.b()));
                }
                return flag;
            }
            throw new MatchError(either);
        }

        public Either flatMap(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = new Left(left1.a());
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = (Either)f.apply(right1.b());
                }
                return ((Either) (obj));
            }
            throw new MatchError(either);
        }

        public Either map(Function1 f)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    Left left1 = (Left)either;
                    obj = new Left(left1.a());
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = new Right(f.apply(right1.b()));
                }
                return ((Either) (obj));
            }
            throw new MatchError(either);
        }

        public Option filter(Function1 p)
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    obj = None$.MODULE$;
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = BoxesRunTime.unboxToBoolean(p.apply(right1.b())) ? ((Object) (new Some(new Right(right1.b())))) : ((Object) (None$.MODULE$));
                }
                return ((Option) (obj));
            }
            throw new MatchError(either);
        }

        public Seq toSeq()
        {
            Either either;
label0:
            {
                either = e();
                Seq seq;
                if(either instanceof Left)
                {
                    seq = (Seq)Seq$.MODULE$.empty();
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    seq = (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        right1.b()
                    }))));
                }
                return seq;
            }
            throw new MatchError(either);
        }

        public Option toOption()
        {
            Either either;
label0:
            {
                either = e();
                Object obj;
                if(either instanceof Left)
                {
                    obj = None$.MODULE$;
                } else
                {
                    if(!(either instanceof Right))
                        break label0;
                    Right right1 = (Right)either;
                    obj = new Some(right1.b());
                }
                return ((Option) (obj));
            }
            throw new MatchError(either);
        }

        public RightProjection copy(Either e)
        {
            return new RightProjection(e);
        }

        public Either copy$default$1()
        {
            return e();
        }

        public String productPrefix()
        {
            return "RightProjection";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return e();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof RightProjection;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if(x$1 instanceof RightProjection)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Either either;
            Either either1;
            RightProjection rightprojection = (RightProjection)x$1;
            either1 = e();
            either1;
            either1;
            either = rightprojection.e();
            JVM INSTR ifnonnull 51;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(either == null) goto _L8; else goto _L7
_L6:
            either;
            equals();
            JVM INSTR ifeq 63;
               goto _L8 _L7
_L8:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L9
_L4:
            false;
_L9:
            return;
        }

        private final Either e;

        public RightProjection(Either e)
        {
            this.e = e;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public static class RightProjection.
        implements Serializable
    {

        public final String toString()
        {
            return "RightProjection";
        }

        public RightProjection apply(Either e)
        {
            return new RightProjection(e);
        }

        public Option unapply(RightProjection x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.e()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final RightProjection. MODULE$ = this;

        static 
        {
            new RightProjection.();
        }

        public RightProjection.()
        {
        }
    }


    public static Either cond(boolean flag, Function0 function0, Function0 function0_1)
    {
        return Either$.MODULE$.cond(flag, function0, function0_1);
    }

    public static MergeableEither either2mergeable(Either either)
    {
        return Either$.MODULE$.either2mergeable(either);
    }

    public static MergeableEither MergeableEither(Either either)
    {
        return Either$.MODULE$.MergeableEither(either);
    }

    public LeftProjection left()
    {
        return new LeftProjection(this);
    }

    public RightProjection right()
    {
        return new RightProjection(this);
    }

    public Object fold(Function1 fa, Function1 fb)
    {
label0:
        {
            Object obj;
            if(this instanceof Left)
            {
                Left left1 = (Left)this;
                obj = fa.apply(left1.a());
            } else
            {
                if(!(this instanceof Right))
                    break label0;
                Right right1 = (Right)this;
                obj = fb.apply(right1.b());
            }
            return obj;
        }
        throw new MatchError(this);
    }

    public Either swap()
    {
label0:
        {
            Object obj;
            if(this instanceof Left)
            {
                Left left1 = (Left)this;
                obj = new Right(left1.a());
            } else
            {
                if(!(this instanceof Right))
                    break label0;
                Right right1 = (Right)this;
                obj = new Left(right1.b());
            }
            return ((Either) (obj));
        }
        throw new MatchError(this);
    }

    public Either joinRight(scala.Predef..less.colon.less ev)
    {
label0:
        {
            Object obj;
            if(this instanceof Left)
            {
                Left left1 = (Left)this;
                obj = new Left(left1.a());
            } else
            {
                if(!(this instanceof Right))
                    break label0;
                Right right1 = (Right)this;
                obj = (Either)ev.apply(right1.b());
            }
            return ((Either) (obj));
        }
        throw new MatchError(this);
    }

    public Either joinLeft(scala.Predef..less.colon.less ev)
    {
label0:
        {
            Object obj;
            if(this instanceof Left)
            {
                Left left1 = (Left)this;
                obj = (Either)ev.apply(left1.a());
            } else
            {
                if(!(this instanceof Right))
                    break label0;
                Right right1 = (Right)this;
                obj = new Right(right1.b());
            }
            return ((Either) (obj));
        }
        throw new MatchError(this);
    }

    public abstract boolean isLeft();

    public abstract boolean isRight();

    public Either()
    {
    }
}
