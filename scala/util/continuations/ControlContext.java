// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ControlContext.scala

package scala.util.continuations;

import scala.*;
import scala.runtime.*;

public final class ControlContext
    implements Serializable
{

    public Function2 fun()
    {
        return fun;
    }

    public Object x()
    {
        return x;
    }

    public final ControlContext map(Function1 f)
    {
        if(fun() != null) goto _L2; else goto _L1
_L1:
        new ControlContext(null, f.apply(x()));
          goto _L3
_L2:
        new ControlContext(new Serializable(f) {

            public final Object apply(Function1 k, Function1 thr)
            {
                return $outer.fun().apply(new Serializable(k, thr) {

                    public final Object apply(Object x)
                    {
                        boolean done = false;
                        Object res;
                        res = $outer._fld1.apply(x);
                        done = true;
                        k$1.apply(res);
                          goto _L1
                        Exception exception2;
                        exception2;
                        if(!(exception2 instanceof Exception)) goto _L3; else goto _L2
_L2:
                        Exception exception1 = (Exception)exception2;
                        if(done) goto _L3; else goto _L4
_L4:
                        thr$1.apply(exception1);
_L1:
                        return;
_L3:
                        throw exception2;
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.map._cls2 $outer;
                    private final Function1 k$1;
                    private final Function1 thr$1;

                    public 
                    {
                        if(.anonfun.map._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.map._cls2.this;
                            this.k$1 = k$1;
                            this.thr$1 = thr$1;
                            super();
                            return;
                        }
                    }
                }
, thr);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final ControlContext $outer;
            public final Function1 f$1;

            public 
            {
                if(ControlContext.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ControlContext.this;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
        }
, null);
          goto _L3
        Exception exception;
        exception;
        new ControlContext(new Serializable(exception) {

            public final Object apply(Function1 k, Function1 thr)
            {
                return thr.apply(ex$1);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final Exception ex$1;

            public 
            {
                this.ex$1 = ex$1;
                super();
            }
        }
, null);
_L3:
        return;
    }

    public final ControlContext flatMap(Function1 f)
    {
        if(fun() != null) goto _L2; else goto _L1
_L1:
        (ControlContext)f.apply(x());
          goto _L3
_L2:
        new ControlContext(new Serializable(f) {

            public final Object apply(Function1 k, Function1 thr)
            {
                return $outer.fun().apply(new Serializable(k, thr) {

                    public final Object apply(Object x)
                    {
                        boolean done = false;
                        Object res;
                        ControlContext ctxR = (ControlContext)$outer._fld2.apply(x);
                        done = true;
                        res = ctxR.foreachFull(k$2, thr$2);
                        res;
                          goto _L1
                        Exception exception2;
                        exception2;
                        if(!(exception2 instanceof Exception)) goto _L3; else goto _L2
_L2:
                        Exception exception1 = (Exception)exception2;
                        if(done) goto _L3; else goto _L4
_L4:
                        thr$2.apply(exception1);
_L1:
                        return;
_L3:
                        throw exception2;
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.flatMap._cls2 $outer;
                    private final Function1 k$2;
                    private final Function1 thr$2;

                    public 
                    {
                        if(.anonfun.flatMap._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.flatMap._cls2.this;
                            this.k$2 = k$2;
                            this.thr$2 = thr$2;
                            super();
                            return;
                        }
                    }
                }
, thr);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final ControlContext $outer;
            public final Function1 f$2;

            public 
            {
                if(ControlContext.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ControlContext.this;
                    this.f$2 = f$2;
                    super();
                    return;
                }
            }
        }
, null);
          goto _L3
        Exception exception;
        exception;
        new ControlContext(new Serializable(exception) {

            public final Object apply(Function1 k, Function1 thr)
            {
                return thr.apply(ex$2);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final Exception ex$2;

            public 
            {
                this.ex$2 = ex$2;
                super();
            }
        }
, null);
_L3:
        return;
    }

    public final Object foreach(Function1 f)
    {
        return foreachFull(f, new Serializable() {

            public final Nothing$ apply(Exception x$1)
            {
                throw x$1;
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((Exception)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public Object foreachFull(Function1 f, Function1 g)
    {
        return fun() != null ? fun().apply(f, g) : f.apply(x());
    }

    public final boolean isTrivial()
    {
        return fun() == null;
    }

    public final Object getTrivialValue()
    {
        return x();
    }

    public final ControlContext flatMapCatch(PartialFunction pf)
    {
        Function2 fun1;
        return fun() != null ? new ControlContext(fun1 = new Serializable(pf) {

            public final Object apply(Function1 ret1, Function1 thr1)
            {
                Function1 thr = new Serializable(ret1, thr1) {

                    public final Object apply(Exception t)
                    {
                        boolean captureExceptions = true;
                        if(!$outer._fld1.isDefinedAt(t)) goto _L2; else goto _L1
_L1:
                        ControlContext cc1;
                        cc1 = (ControlContext)$outer._fld1.apply(t);
                        captureExceptions = false;
                        cc1.foreachFull(ret1$1, thr1$1);
                          goto _L3
_L2:
                        captureExceptions = false;
                        thr1$1.apply(t);
                          goto _L3
                        Exception exception1;
                        exception1;
                        if(!(exception1 instanceof Exception)) goto _L5; else goto _L4
_L4:
                        Exception exception = (Exception)exception1;
                        if(!captureExceptions) goto _L5; else goto _L6
_L6:
                        thr1$1.apply(exception);
_L3:
                        return;
_L5:
                        throw exception1;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Exception)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun._cls1 $outer;
                    private final Function1 ret1$1;
                    private final Function1 thr1$1;

                    public 
                    {
                        if(.anonfun._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun._cls1.this;
                            this.ret1$1 = ret1$1;
                            this.thr1$1 = thr1$1;
                            super();
                            return;
                        }
                    }
                }
;
                return $outer.fun().apply(ret1, thr);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final ControlContext $outer;
            public final PartialFunction pf$1;

            public 
            {
                if(ControlContext.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ControlContext.this;
                    this.pf$1 = pf$1;
                    super();
                    return;
                }
            }
        }
, null) : this;
    }

    public final ControlContext mapFinally(Function0 f)
    {
        if(fun() != null) goto _L2; else goto _L1
_L1:
        f.apply$mcV$sp();
        this;
          goto _L3
_L2:
        Function2 fun1 = new Serializable(f) {

            public final Object apply(Function1 ret1, Function1 thr1)
            {
                Function1 ret = new Serializable(ret1, thr1) {

                    public final Object apply(Object x)
                    {
                        boolean captureExceptions = true;
                        $outer._fld3.apply$mcV$sp();
                        captureExceptions = false;
                        ret1$2.apply(x);
                          goto _L1
                        Exception exception2;
                        exception2;
                        if(!(exception2 instanceof Exception)) goto _L3; else goto _L2
_L2:
                        Exception exception1 = (Exception)exception2;
                        if(!captureExceptions) goto _L3; else goto _L4
_L4:
                        thr1$2.apply(exception1);
_L1:
                        return;
_L3:
                        throw exception2;
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun._cls3 $outer;
                    private final Function1 ret1$2;
                    private final Function1 thr1$2;

                    public 
                    {
                        if(.anonfun._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun._cls3.this;
                            this.ret1$2 = ret1$2;
                            this.thr1$2 = thr1$2;
                            super();
                            return;
                        }
                    }
                }
;
                return $outer.fun().apply(ret, thr1);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final ControlContext $outer;
            public final Function0 f$3;

            public 
            {
                if(ControlContext.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ControlContext.this;
                    this.f$3 = f$3;
                    super();
                    return;
                }
            }
        }
;
        new ControlContext(fun1, null);
          goto _L3
        Exception exception;
        exception;
        new ControlContext(new Serializable(exception) {

            public final Object apply(Function1 k, Function1 thr)
            {
                return thr.apply(ex$3);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Function1)v1, (Function1)v2);
            }

            public static final long serialVersionUID = 0L;
            private final Exception ex$3;

            public 
            {
                this.ex$3 = ex$3;
                super();
            }
        }
, null);
_L3:
        return;
    }

    public ControlContext(Function2 fun, Object x)
    {
        this.fun = fun;
        this.x = x;
        super();
    }

    private final Function2 fun;
    private final Object x;
}
