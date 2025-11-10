// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Validation.java

package fj.data;

import fj.*;
import fj.function.Effect1;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            Either, Option, List, NonEmptyList, 
//            Array, Stream

public class Validation
    implements Iterable
{
    public final class FailProjection
        implements Iterable
    {

        public Validation validation()
        {
            return v;
        }

        public Object failE(P1 err)
        {
            return v.toEither().left().valueE(err);
        }

        public Object failE(String err)
        {
            return failE(P.p(err));
        }

        public Object orFail(P1 e)
        {
            return v.toEither().left().orValue(e);
        }

        public Object orFail(Object e)
        {
            return orFail(P.p(e));
        }

        public Object on(F f)
        {
            return v.toEither().left().on(f);
        }

        public Unit foreach(F f)
        {
            return v.toEither().left().foreach(f);
        }

        public void foreachDoEffect(Effect1 f)
        {
            v.toEither().left().foreachDoEffect(f);
        }

        public Validation map(F f)
        {
            return Validation.validation(v.toEither().left().map(f));
        }

        public Validation bind(F f)
        {
            return v.isFail() ? (Validation)f.f(v.fail()) : Validation.success(v.success());
        }

        public Validation sequence(Validation v)
        {
            return bind(v. new F() {

                public Validation f(Object e)
                {
                    return v;
                }

                public volatile Object f(Object obj)
                {
                    return f(obj);
                }

                final Validation val$v;
                final FailProjection this$1;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
            }
);
        }

        public Option filter(F f)
        {
            return v.toEither().left().filter(f).map(Validation.validation());
        }

        public Validation apply(Validation v)
        {
            return v.f().bind(new F() {

                public Validation f(F f)
                {
                    return map(f);
                }

                public volatile Object f(Object obj)
                {
                    return f((F)obj);
                }

                final FailProjection this$1;

                
                {
                    this.this$1 = FailProjection.this;
                    super();
                }
            }
);
        }

        public boolean forall(F f)
        {
            return v.toEither().left().forall(f);
        }

        public boolean exists(F f)
        {
            return v.toEither().left().exists(f);
        }

        public List toList()
        {
            return v.toEither().left().toList();
        }

        public Option toOption()
        {
            return v.toEither().left().toOption();
        }

        public Array toArray()
        {
            return v.toEither().left().toArray();
        }

        public Stream toStream()
        {
            return v.toEither().left().toStream();
        }

        public Iterator iterator()
        {
            return v.toEither().left().iterator();
        }

        private final Validation v;
        final Validation this$0;

        private FailProjection(Validation v)
        {
            this.this$0 = Validation.this;
            super();
            this.v = v;
        }

    }


    protected Validation(Either e)
    {
        this.e = e;
    }

    public boolean isFail()
    {
        return e.isLeft();
    }

    public boolean isSuccess()
    {
        return e.isRight();
    }

    public Object fail()
    {
        if(isFail())
            return e.left().value();
        else
            throw Bottom.error("Validation: fail on success value");
    }

    public Object success()
    {
        if(isSuccess())
            return e.right().value();
        else
            throw Bottom.error("Validation: success on fail value");
    }

    public Object validation(F fail, F success)
    {
        return e.either(fail, success);
    }

    public FailProjection f()
    {
        return new FailProjection(this);
    }

    public Either toEither()
    {
        return e;
    }

    public Object successE(P1 err)
    {
        return e.right().valueE(err);
    }

    public Object successE(String err)
    {
        return e.right().valueE(P.p(err));
    }

    public Object orSuccess(P1 t)
    {
        return e.right().orValue(t);
    }

    public Object orSuccess(Object t)
    {
        return e.right().orValue(P.p(t));
    }

    public Object on(F f)
    {
        return e.right().on(f);
    }

    public Unit foreach(F f)
    {
        return e.right().foreach(f);
    }

    public void foreachDoEffect(Effect1 f)
    {
        e.right().foreachDoEffect(f);
    }

    public Validation map(F f)
    {
        return isFail() ? fail(fail()) : success(f.f(success()));
    }

    public Validation bind(F f)
    {
        return isSuccess() ? (Validation)f.f(success()) : fail(fail());
    }

    public Validation sequence(Validation v)
    {
        return bind(Function.constant(v));
    }

    public Option filter(F f)
    {
        return e.right().filter(f).map(validation());
    }

    public Validation apply(Validation v)
    {
        return v.bind(new F() {

            public Validation f(F f)
            {
                return map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
);
    }

    public boolean forall(F f)
    {
        return e.right().forall(f);
    }

    public boolean exists(F f)
    {
        return e.right().exists(f);
    }

    public List toList()
    {
        return e.right().toList();
    }

    public Option toOption()
    {
        return e.right().toOption();
    }

    public Array toArray()
    {
        return e.right().toArray();
    }

    public Stream toStream()
    {
        return e.right().toStream();
    }

    public Validation accumapply(Semigroup s, Validation v)
    {
        return isFail() ? fail(v.isFail() ? s.sum(v.fail(), fail()) : fail()) : v.isFail() ? fail(v.fail()) : success(((F)v.success()).f(success()));
    }

    public Validation accumulate(Semigroup s, Validation va, F f)
    {
        return va.accumapply(s, map(f));
    }

    public Validation accumulate(Semigroup s, Validation va, F2 f)
    {
        return va.accumapply(s, map(Function.curry(f)));
    }

    public Option accumulate(Semigroup s, Validation va)
    {
        return accumulate(s, va, new F2() {

            public Unit f(Object t, Object a)
            {
                return Unit.unit();
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, obj1);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
).f().toOption();
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, F f)
    {
        return vb.accumapply(s, accumulate(s, va, f));
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, F3 f)
    {
        return vb.accumapply(s, accumulate(s, va, Function.curry(f)));
    }

    public Option accumulate(Semigroup s, Validation va, Validation vb)
    {
        return accumulate(s, va, vb, new F3() {

            public Unit f(Object t, Object a, Object b)
            {
                return Unit.unit();
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f(obj, obj1, obj2);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
).f().toOption();
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, F f)
    {
        return vc.accumapply(s, accumulate(s, va, vb, f));
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, F4 f)
    {
        return vc.accumapply(s, accumulate(s, va, vb, Function.curry(f)));
    }

    public Option accumulate(Semigroup s, Validation va, Validation vb, Validation vc)
    {
        return accumulate(s, va, vb, vc, new F4() {

            public Unit f(Object t, Object a, Object b, Object c)
            {
                return Unit.unit();
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3)
            {
                return f(obj, obj1, obj2, obj3);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
).f().toOption();
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, F f)
    {
        return vd.accumapply(s, accumulate(s, va, vb, vc, f));
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, F5 f)
    {
        return vd.accumapply(s, accumulate(s, va, vb, vc, Function.curry(f)));
    }

    public Option accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd)
    {
        return accumulate(s, va, vb, vc, vd, new F5() {

            public Unit f(Object t, Object a, Object b, Object c, Object d)
            {
                return Unit.unit();
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4)
            {
                return f(obj, obj1, obj2, obj3, obj4);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
).f().toOption();
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, F f)
    {
        return ve.accumapply(s, accumulate(s, va, vb, vc, vd, f));
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, F6 f)
    {
        return ve.accumapply(s, accumulate(s, va, vb, vc, vd, Function.curry(f)));
    }

    public Option accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve)
    {
        return accumulate(s, va, vb, vc, vd, ve, new F6() {

            public Unit f(Object t, Object a, Object b, Object c, Object d, Object e)
            {
                return Unit.unit();
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5)
            {
                return f(obj, obj1, obj2, obj3, obj4, obj5);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
).f().toOption();
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, Validation vf, 
            F f)
    {
        return vf.accumapply(s, accumulate(s, va, vb, vc, vd, ve, f));
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, Validation vf, 
            F7 f)
    {
        return vf.accumapply(s, accumulate(s, va, vb, vc, vd, ve, Function.curry(f)));
    }

    public Option accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, Validation vf)
    {
        return accumulate(s, va, vb, vc, vd, ve, vf, new F7() {

            public Unit f(Object t, Object a, Object b, Object c, Object d, Object e, Object f)
            {
                return Unit.unit();
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6)
            {
                return f(obj, obj1, obj2, obj3, obj4, obj5, obj6);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
).f().toOption();
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, Validation vf, 
            Validation vg, F f)
    {
        return vg.accumapply(s, accumulate(s, va, vb, vc, vd, ve, vf, f));
    }

    public Validation accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, Validation vf, 
            Validation vg, F8 f)
    {
        return vg.accumapply(s, accumulate(s, va, vb, vc, vd, ve, vf, Function.curry(f)));
    }

    public Option accumulate(Semigroup s, Validation va, Validation vb, Validation vc, Validation vd, Validation ve, Validation vf, 
            Validation vg)
    {
        return accumulate(s, va, vb, vc, vd, ve, vf, vg, new F8() {

            public Unit f(Object t, Object a, Object b, Object c, Object d, Object e, Object f, 
                    Object g)
            {
                return Unit.unit();
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, 
                    Object obj7)
            {
                return f(obj, obj1, obj2, obj3, obj4, obj5, obj6, obj7);
            }

            final Validation this$0;

            
            {
                this.this$0 = Validation.this;
                super();
            }
        }
).f().toOption();
    }

    public Iterator iterator()
    {
        return toEither().right().iterator();
    }

    public Validation accumulate()
    {
        if(isFail())
            return fail(List.single(fail()));
        else
            return success(success());
    }

    public Validation accumulate(F f)
    {
        if(isFail())
            return fail(List.single(fail()));
        else
            return success(f.f(success()));
    }

    public Validation accumulate(Validation v2, F2 f)
    {
        List list = List.nil();
        if(isFail())
            list = list.cons(fail());
        if(v2.isFail())
            list = list.cons(v2.fail());
        if(!list.isEmpty())
            return fail(list);
        else
            return success(f.f(success(), v2.success()));
    }

    public Validation accumulate(Validation v2, Validation v3, F3 f)
    {
        List list = fails(List.list(new Validation[] {
            this, v2, v3
        }));
        if(!list.isEmpty())
            return fail(list);
        else
            return success(f.f(success(), v2.success(), v3.success()));
    }

    public Validation accumulate(Validation v2, Validation v3, Validation v4, F4 f)
    {
        List list = fails(List.list(new Validation[] {
            this, v2, v3, v4
        }));
        if(!list.isEmpty())
            return fail(list);
        else
            return success(f.f(success(), v2.success(), v3.success(), v4.success()));
    }

    public Validation accumulate(Validation v2, Validation v3, Validation v4, Validation v5, F5 f)
    {
        List list = fails(List.list(new Validation[] {
            this, v2, v3, v4, v5
        }));
        if(!list.isEmpty())
            return fail(list);
        else
            return success(f.f(success(), v2.success(), v3.success(), v4.success(), v5.success()));
    }

    public Validation accumulate(Validation v2, Validation v3, Validation v4, Validation v5, Validation v6, F6 f)
    {
        List list = fails(List.list(new Validation[] {
            this, v2, v3, v4, v5
        }));
        if(!list.isEmpty())
            return fail(list);
        else
            return success(f.f(success(), v2.success(), v3.success(), v4.success(), v5.success(), v6.success()));
    }

    public Validation accumulate(Validation v2, Validation v3, Validation v4, Validation v5, Validation v6, Validation v7, F7 f)
    {
        List list = fails(List.list(new Validation[] {
            this, v2, v3, v4, v5
        }));
        if(!list.isEmpty())
            return fail(list);
        else
            return success(f.f(success(), v2.success(), v3.success(), v4.success(), v5.success(), v6.success(), v7.success()));
    }

    public Validation accumulate(Validation v2, Validation v3, Validation v4, Validation v5, Validation v6, Validation v7, Validation v8, 
            F8 f)
    {
        List list = fails(List.list(new Validation[] {
            this, v2, v3, v4, v5
        }));
        if(!list.isEmpty())
            return fail(list);
        else
            return success(f.f(success(), v2.success(), v3.success(), v4.success(), v5.success(), v6.success(), v7.success(), v8.success()));
    }

    public static Validation sequence(List list)
    {
        class .Lambda._cls1
            implements F2
        {

            public Object f(Object obj, Object obj1)
            {
                return Validation.lambda$sequence$41((Validation)obj, (Validation)obj1);
            }

            public static F2 lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls1 instance = new .Lambda._cls1();


            private .Lambda._cls1()
            {
            }
        }

        F2 f2 = .Lambda._cls1.lambdaFactory.();
        return (Validation)list.foldRight(f2, success(List.nil()));
    }

    public static List fails(List list)
    {
        class .Lambda._cls2
            implements F
        {

            public Object f(Object obj)
            {
                return Validation.lambda$fails$42((Validation)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls2 instance = new .Lambda._cls2();


            private .Lambda._cls2()
            {
            }
        }

        class .Lambda._cls3
            implements F
        {

            public Object f(Object obj)
            {
                return Validation.lambda$fails$43((Validation)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls3 instance = new .Lambda._cls3();


            private .Lambda._cls3()
            {
            }
        }

        return list.filter(.Lambda._cls2.lambdaFactory.()).map(.Lambda._cls3.lambdaFactory.());
    }

    public static List successes(List list)
    {
        class .Lambda._cls4
            implements F
        {

            public Object f(Object obj)
            {
                return Validation.lambda$successes$44((Validation)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls4 instance = new .Lambda._cls4();


            private .Lambda._cls4()
            {
            }
        }

        class .Lambda._cls5
            implements F
        {

            public Object f(Object obj)
            {
                return Validation.lambda$successes$45((Validation)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls5 instance = new .Lambda._cls5();


            private .Lambda._cls5()
            {
            }
        }

        return list.filter(.Lambda._cls4.lambdaFactory.()).map(.Lambda._cls5.lambdaFactory.());
    }

    public Validation nel()
    {
        return isSuccess() ? success(success()) : fail(NonEmptyList.nel(fail()));
    }

    public static Validation validation(Either e)
    {
        return new Validation(e);
    }

    public static F validation()
    {
        return new F() {

            public Validation f(Either e)
            {
                return Validation.validation(e);
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F either()
    {
        return new F() {

            public Either f(Validation v)
            {
                return v.toEither();
            }

            public volatile Object f(Object obj)
            {
                return f((Validation)obj);
            }

        }
;
    }

    public static Validation success(Object t)
    {
        return validation(Either.right(t));
    }

    public static Validation fail(Object e)
    {
        return validation(Either.left(e));
    }

    public static Validation failNEL(Object e)
    {
        return fail(NonEmptyList.nel(e));
    }

    public static Validation condition(boolean c, Object e, Object t)
    {
        return c ? success(t) : fail(e);
    }

    public static Validation parseByte(String s)
    {
        try
        {
            return success(Byte.valueOf(Byte.parseByte(s)));
        }
        catch(NumberFormatException e)
        {
            return fail(e);
        }
    }

    public static Validation parseDouble(String s)
    {
        try
        {
            return success(Double.valueOf(Double.parseDouble(s)));
        }
        catch(NumberFormatException e)
        {
            return fail(e);
        }
    }

    public static Validation parseFloat(String s)
    {
        try
        {
            return success(Float.valueOf(Float.parseFloat(s)));
        }
        catch(NumberFormatException e)
        {
            return fail(e);
        }
    }

    public static Validation parseInt(String s)
    {
        try
        {
            return success(Integer.valueOf(Integer.parseInt(s)));
        }
        catch(NumberFormatException e)
        {
            return fail(e);
        }
    }

    public static Validation parseLong(String s)
    {
        try
        {
            return success(Long.valueOf(Long.parseLong(s)));
        }
        catch(NumberFormatException e)
        {
            return fail(e);
        }
    }

    public static Validation parseShort(String s)
    {
        try
        {
            return success(Short.valueOf(Short.parseShort(s)));
        }
        catch(NumberFormatException e)
        {
            return fail(e);
        }
    }

    public String toString()
    {
        return Show.validationShow(Show.anyShow(), Show.anyShow()).showS(this);
    }

    private static Object lambda$successes$45(Validation v)
    {
        return v.success();
    }

    private static Boolean lambda$successes$44(Validation v)
    {
        return Boolean.valueOf(v.isSuccess());
    }

    private static Object lambda$fails$43(Validation v)
    {
        return v.fail();
    }

    private static Boolean lambda$fails$42(Validation v)
    {
        return Boolean.valueOf(v.isFail());
    }

    private static Validation lambda$sequence$41(Validation v, Validation acc)
    {
        class .Lambda._cls6
            implements F
        {

            private static F get$Lambda(Validation validation1)
            {
                return validation1. new .Lambda._cls6();
            }

            public Object f(Object obj)
            {
                return Validation.lambda$null$39(arg$1, (List)obj);
            }

            public static F lambdaFactory$(Validation validation1)
            {
                return validation1. new .Lambda._cls6();
            }

            private final Validation arg$1;

            private .Lambda._cls6()
            {
                arg$1 = Validation.this;
            }
        }

        if(acc.isFail() && v.isFail())
            return validation(acc.toEither().left().map(.Lambda._cls6.lambdaFactory.(v)));
        class .Lambda._cls7
            implements F
        {

            private static F get$Lambda(Validation validation1)
            {
                return validation1. new .Lambda._cls7();
            }

            public Object f(Object obj)
            {
                return Validation.lambda$null$40(arg$1, (List)obj);
            }

            public static F lambdaFactory$(Validation validation1)
            {
                return validation1. new .Lambda._cls7();
            }

            private final Validation arg$1;

            private .Lambda._cls7()
            {
                arg$1 = Validation.this;
            }
        }

        if(acc.isSuccess() && v.isSuccess())
            return acc.map(.Lambda._cls7.lambdaFactory.(v));
        else
            return acc;
    }

    private static List lambda$null$40(Validation validation1, List l)
    {
        return l.cons(validation1.success());
    }

    private static List lambda$null$39(Validation validation1, List l)
    {
        return l.cons(validation1.fail());
    }

    private final Either e;
    public static final F parseByte = new F() {

        public Validation f(String s)
        {
            return Validation.parseByte(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseDouble = new F() {

        public Validation f(String s)
        {
            return Validation.parseDouble(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseFloat = new F() {

        public Validation f(String s)
        {
            return Validation.parseFloat(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseInt = new F() {

        public Validation f(String s)
        {
            return Validation.parseInt(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseLong = new F() {

        public Validation f(String s)
        {
            return Validation.parseLong(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseShort = new F() {

        public Validation f(String s)
        {
            return Validation.parseShort(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;








}
