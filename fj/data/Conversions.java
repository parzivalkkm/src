// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Conversions.java

package fj.data;

import fj.*;
import fj.function.*;
import java.io.IOException;
import java.lang.invoke.MethodHandles;

// Referenced classes of package fj.data:
//            Validation, IO, SafeIO, List, 
//            Either, Option, Stream, Array

public final class Conversions
{

    private Conversions()
    {
        throw new UnsupportedOperationException();
    }

    public static F List_Array()
    {
        return new F() {

            public Array f(List as)
            {
                return as.toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static F List_Stream()
    {
        return new F() {

            public Stream f(List as)
            {
                return as.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static F List_Option()
    {
        return new F() {

            public Option f(List as)
            {
                return as.toOption();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static F List_Either()
    {
        return new F() {

            public F f(final P1 a)
            {
                return new F() {

                    public Either f(List bs)
                    {
                        return bs.toEither(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final P1 val$a;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F Array_List()
    {
        return new F() {

            public List f(Array as)
            {
                return as.toList();
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_Stream()
    {
        return new F() {

            public Stream f(Array as)
            {
                return as.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_Option()
    {
        return new F() {

            public Option f(Array as)
            {
                return as.toOption();
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_Either()
    {
        return new F() {

            public F f(final P1 a)
            {
                return new F() {

                    public Either f(Array bs)
                    {
                        return bs.toEither(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Array)obj);
                    }

                    final P1 val$a;
                    final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F Stream_List()
    {
        return new F() {

            public List f(Stream as)
            {
                return as.toList();
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_Array()
    {
        return new F() {

            public Array f(Stream as)
            {
                return as.toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_Option()
    {
        return new F() {

            public Option f(Stream as)
            {
                return as.toOption();
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_Either()
    {
        return new F() {

            public F f(final P1 a)
            {
                return new F() {

                    public Either f(Stream bs)
                    {
                        return bs.toEither(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Stream)obj);
                    }

                    final P1 val$a;
                    final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F Option_List()
    {
        return new F() {

            public List f(Option o)
            {
                return o.toList();
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_Array()
    {
        return new F() {

            public Array f(Option o)
            {
                return o.toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_Stream()
    {
        return new F() {

            public Stream f(Option o)
            {
                return o.toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_Either()
    {
        return new F() {

            public F f(final P1 a)
            {
                return new F() {

                    public Either f(Option o)
                    {
                        return o.toEither(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Option)obj);
                    }

                    final P1 val$a;
                    final _cls25 this$0;

                    
                    {
                        this.this$0 = _cls25.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F Effect0_P1()
    {
        class .Lambda._cls1
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$Effect0_P1$92((Effect0)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls1 instance = new .Lambda._cls1();


            private .Lambda._cls1()
            {
            }
        }

        return .Lambda._cls1.lambdaFactory.();
    }

    public static P1 Effect0_P1(Effect0 e)
    {
        return Effect.f(e);
    }

    public static F Effect1_F(Effect1 e)
    {
        return Effect.f(e);
    }

    public static F Effect1_F()
    {
        class .Lambda._cls2
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$Effect1_F$93((Effect1)obj);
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

        return .Lambda._cls2.lambdaFactory.();
    }

    public static IO Effect_IO(Effect0 e)
    {
        class .Lambda._cls3
            implements IO
        {

            private static IO get$Lambda(Effect0 effect0)
            {
                return new .Lambda._cls3(effect0);
            }

            public Object run()
            {
                return Conversions.lambda$Effect_IO$94(arg$1);
            }

            public static IO lambdaFactory$(Effect0 effect0)
            {
                return new .Lambda._cls3(effect0);
            }

            private final Effect0 arg$1;

            private .Lambda._cls3(Effect0 effect0)
            {
                arg$1 = effect0;
            }
        }

        return .Lambda._cls3.lambdaFactory.(e);
    }

    public static F Effect_IO()
    {
        class .Lambda._cls4
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$Effect_IO$95((Effect0)obj);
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

        return .Lambda._cls4.lambdaFactory.();
    }

    public static SafeIO Effect_SafeIO(Effect0 e)
    {
        class .Lambda._cls5
            implements SafeIO
        {

            private static SafeIO get$Lambda(Effect0 effect0)
            {
                return new .Lambda._cls5(effect0);
            }

            public Object run()
            {
                return Conversions.lambda$Effect_SafeIO$96(arg$1);
            }

            public static SafeIO lambdaFactory$(Effect0 effect0)
            {
                return new .Lambda._cls5(effect0);
            }

            private final Effect0 arg$1;

            private .Lambda._cls5(Effect0 effect0)
            {
                arg$1 = effect0;
            }
        }

        return .Lambda._cls5.lambdaFactory.(e);
    }

    public static F Effect_SafeIO()
    {
        class .Lambda._cls6
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$Effect_SafeIO$97((Effect0)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls6 instance = new .Lambda._cls6();


            private .Lambda._cls6()
            {
            }
        }

        return .Lambda._cls6.lambdaFactory.();
    }

    public static F Either_ListA()
    {
        return new F() {

            public List f(Either e)
            {
                return e.left().toList();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_ListB()
    {
        return new F() {

            public List f(Either e)
            {
                return e.right().toList();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_ArrayA()
    {
        return new F() {

            public Array f(Either e)
            {
                return e.left().toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_ArrayB()
    {
        return new F() {

            public Array f(Either e)
            {
                return e.right().toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StreamA()
    {
        return new F() {

            public Stream f(Either e)
            {
                return e.left().toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StreamB()
    {
        return new F() {

            public Stream f(Either e)
            {
                return e.right().toStream();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_OptionA()
    {
        return new F() {

            public Option f(Either e)
            {
                return e.left().toOption();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_OptionB()
    {
        return new F() {

            public Option f(Either e)
            {
                return e.right().toOption();
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StringA()
    {
        return new F() {

            public String f(Either e)
            {
                return List.asString(e.left().toList());
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StringB()
    {
        return new F() {

            public String f(Either e)
            {
                return List.asString(e.right().toList());
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StringBufferA()
    {
        return new F() {

            public StringBuffer f(Either e)
            {
                return new StringBuffer(List.asString(e.left().toList()));
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StringBufferB()
    {
        return new F() {

            public StringBuffer f(Either e)
            {
                return new StringBuffer(List.asString(e.right().toList()));
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StringBuilderA()
    {
        return new F() {

            public StringBuilder f(Either e)
            {
                return new StringBuilder(List.asString(e.left().toList()));
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static F Either_StringBuilderB()
    {
        return new F() {

            public StringBuilder f(Either e)
            {
                return new StringBuilder(List.asString(e.right().toList()));
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

        }
;
    }

    public static SafeIO F_SafeIO(F f)
    {
        class .Lambda._cls7
            implements SafeIO
        {

            private static SafeIO get$Lambda(F f1)
            {
                return new .Lambda._cls7(f1);
            }

            public Object run()
            {
                return Conversions.lambda$F_SafeIO$98(arg$1);
            }

            public static SafeIO lambdaFactory$(F f1)
            {
                return new .Lambda._cls7(f1);
            }

            private final F arg$1;

            private .Lambda._cls7(F f)
            {
                arg$1 = f;
            }
        }

        return .Lambda._cls7.lambdaFactory.(f);
    }

    public static F F_SafeIO()
    {
        class .Lambda._cls8
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$F_SafeIO$99((F)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls8 instance = new .Lambda._cls8();


            private .Lambda._cls8()
            {
            }
        }

        return .Lambda._cls8.lambdaFactory.();
    }

    public static F String_Either()
    {
        return new F() {

            public F f(final P1 a)
            {
                return new F() {

                    public Either f(String s)
                    {
                        return List.fromString(s).toEither(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((String)obj);
                    }

                    final P1 val$a;
                    final _cls46 this$0;

                    
                    {
                        this.this$0 = _cls46.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F StringBuffer_Either()
    {
        return new F() {

            public F f(final P1 a)
            {
                return new F() {

                    public Either f(StringBuffer s)
                    {
                        return List.fromString(s.toString()).toEither(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((StringBuffer)obj);
                    }

                    final P1 val$a;
                    final _cls54 this$0;

                    
                    {
                        this.this$0 = _cls54.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F StringBuilder_Either()
    {
        return new F() {

            public F f(final P1 a)
            {
                return new F() {

                    public Either f(StringBuilder s)
                    {
                        return List.fromString(s.toString()).toEither(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((StringBuilder)obj);
                    }

                    final P1 val$a;
                    final _cls61 this$0;

                    
                    {
                        this.this$0 = _cls61.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static SafeIO Try_SafeIO(Try0 t)
    {
        class .Lambda._cls9
            implements F
        {

            private static F get$Lambda(Try0 try0)
            {
                return new .Lambda._cls9(try0);
            }

            public Object f(Object obj)
            {
                return Conversions.lambda$Try_SafeIO$100(arg$1, (Unit)obj);
            }

            public static F lambdaFactory$(Try0 try0)
            {
                return new .Lambda._cls9(try0);
            }

            private final Try0 arg$1;

            private .Lambda._cls9(Try0 try0)
            {
                arg$1 = try0;
            }
        }

        return F_SafeIO(.Lambda._cls9.lambdaFactory.(t));
    }

    public static F Try_SafeIO()
    {
        class .Lambda._cls10
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$Try_SafeIO$101((Try0)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls10 instance = new .Lambda._cls10();


            private .Lambda._cls10()
            {
            }
        }

        return .Lambda._cls10.lambdaFactory.();
    }

    public static IO Try_IO(Try0 t)
    {
        class .Lambda._cls11
            implements IO
        {

            private static IO get$Lambda(Try0 try0)
            {
                return new .Lambda._cls11(try0);
            }

            public Object run()
            {
                return Conversions.lambda$Try_IO$102(arg$1);
            }

            public static IO lambdaFactory$(Try0 try0)
            {
                return new .Lambda._cls11(try0);
            }

            private final Try0 arg$1;

            private .Lambda._cls11(Try0 try0)
            {
                arg$1 = try0;
            }
        }

        return .Lambda._cls11.lambdaFactory.(t);
    }

    public static F Try_IO()
    {
        class .Lambda._cls12
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$Try_IO$103((Try0)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls12 instance = new .Lambda._cls12();


            private .Lambda._cls12()
            {
            }
        }

        return .Lambda._cls12.lambdaFactory.();
    }

    public static F Try_F(Try1 t)
    {
        return Try.f(t);
    }

    public static F Try_F()
    {
        class .Lambda._cls13
            implements F
        {

            public Object f(Object obj)
            {
                return Conversions.lambda$Try_F$104((Try1)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls13 instance = new .Lambda._cls13();


            private .Lambda._cls13()
            {
            }
        }

        return .Lambda._cls13.lambdaFactory.();
    }

    public static P1 TryEffect_P(TryEffect0 t)
    {
        return TryEffect.f(t);
    }

    private static F lambda$Try_F$104(Try1 t)
    {
        return Try_F(t);
    }

    private static IO lambda$Try_IO$103(Try0 t)
    {
        return Try_IO(t);
    }

    private static Object lambda$Try_IO$102(Try0 try0)
        throws IOException
    {
        return try0.f();
    }

    private static SafeIO lambda$Try_SafeIO$101(Try0 t)
    {
        return Try_SafeIO(t);
    }

    private static Validation lambda$Try_SafeIO$100(Try0 try0, Unit u)
    {
        return (Validation)Try.f(try0)._1();
    }

    private static SafeIO lambda$F_SafeIO$99(F f)
    {
        return F_SafeIO(f);
    }

    private static Object lambda$F_SafeIO$98(F f)
    {
        return f.f(Unit.unit());
    }

    private static SafeIO lambda$Effect_SafeIO$97(Effect0 e)
    {
        return Effect_SafeIO(e);
    }

    private static Unit lambda$Effect_SafeIO$96(Effect0 effect0)
    {
        effect0.f();
        return Unit.unit();
    }

    private static IO lambda$Effect_IO$95(Effect0 e)
    {
        return Effect_IO(e);
    }

    private static Unit lambda$Effect_IO$94(Effect0 effect0)
        throws IOException
    {
        effect0.f();
        return Unit.unit();
    }

    private static F lambda$Effect1_F$93(Effect1 e)
    {
        return Effect1_F(e);
    }

    private static P1 lambda$Effect0_P1$92(Effect0 e)
    {
        return Effect0_P1(e);
    }

    public static final F List_String = new F() {

        public String f(List cs)
        {
            return List.asString(cs);
        }

        public volatile Object f(Object obj)
        {
            return f((List)obj);
        }

    }
;
    public static final F List_StringBuffer = new F() {

        public StringBuffer f(List cs)
        {
            return new StringBuffer(List.asString(cs));
        }

        public volatile Object f(Object obj)
        {
            return f((List)obj);
        }

    }
;
    public static final F List_StringBuilder = new F() {

        public StringBuilder f(List cs)
        {
            return new StringBuilder(List.asString(cs));
        }

        public volatile Object f(Object obj)
        {
            return f((List)obj);
        }

    }
;
    public static final F Array_String = new F() {

        public String f(Array cs)
        {
            final StringBuilder sb = new StringBuilder();
            cs.foreachDoEffect(new Effect1() {

                public void f(Character c)
                {
                    sb.append(c);
                }

                public volatile void f(Object obj)
                {
                    f((Character)obj);
                }

                final StringBuilder val$sb;
                final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        sb = stringbuilder;
                        super();
                    }
            }
);
            return sb.toString();
        }

        public volatile Object f(Object obj)
        {
            return f((Array)obj);
        }

    }
;
    public static final F Array_StringBuffer = new F() {

        public StringBuffer f(Array cs)
        {
            final StringBuffer sb = new StringBuffer();
            cs.foreachDoEffect(new Effect1() {

                public void f(Character c)
                {
                    sb.append(c);
                }

                public volatile void f(Object obj)
                {
                    f((Character)obj);
                }

                final StringBuffer val$sb;
                final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        sb = stringbuffer;
                        super();
                    }
            }
);
            return sb;
        }

        public volatile Object f(Object obj)
        {
            return f((Array)obj);
        }

    }
;
    public static final F Array_StringBuilder = new F() {

        public StringBuilder f(Array cs)
        {
            StringBuilder sb = new StringBuilder();
            class .Lambda._cls1
                implements Effect1
            {

                private static Effect1 get$Lambda(StringBuilder stringbuilder)
                {
                    return new .Lambda._cls1(stringbuilder);
                }

                public void f(Object obj)
                {
                    _cls14.lambda.f._mth88(arg$1, (Character)obj);
                }

                public static Effect1 lambdaFactory$(StringBuilder stringbuilder)
                {
                    return new .Lambda._cls1(stringbuilder);
                }

                private final StringBuilder arg$1;

                    private .Lambda._cls1(StringBuilder stringbuilder)
                    {
                        arg$1 = stringbuilder;
                    }
            }

            cs.foreachDoEffect(.Lambda._cls1.lambdaFactory.(sb));
            return sb;
        }

        public volatile Object f(Object obj)
        {
            return f((Array)obj);
        }

        private static void lambda$f$88(StringBuilder stringbuilder, Character c)
        {
            stringbuilder.append(c);
        }


    }
;
    public static final F Stream_String = new F() {

        public String f(Stream cs)
        {
            StringBuilder sb = new StringBuilder();
            class .Lambda._cls1
                implements Effect1
            {

                private static Effect1 get$Lambda(StringBuilder stringbuilder)
                {
                    return new .Lambda._cls1(stringbuilder);
                }

                public void f(Object obj)
                {
                    _cls19.lambda.f._mth89(arg$1, (Character)obj);
                }

                public static Effect1 lambdaFactory$(StringBuilder stringbuilder)
                {
                    return new .Lambda._cls1(stringbuilder);
                }

                private final StringBuilder arg$1;

                    private .Lambda._cls1(StringBuilder stringbuilder)
                    {
                        arg$1 = stringbuilder;
                    }
            }

            cs.foreachDoEffect(.Lambda._cls1.lambdaFactory.(sb));
            return sb.toString();
        }

        public volatile Object f(Object obj)
        {
            return f((Stream)obj);
        }

        private static void lambda$f$89(StringBuilder stringbuilder, Character c)
        {
            stringbuilder.append(c);
        }


    }
;
    public static final F Stream_StringBuffer = new F() {

        public StringBuffer f(Stream cs)
        {
            StringBuffer sb = new StringBuffer();
            class .Lambda._cls1
                implements Effect1
            {

                private static Effect1 get$Lambda(StringBuffer stringbuffer)
                {
                    return new .Lambda._cls1(stringbuffer);
                }

                public void f(Object obj)
                {
                    _cls20.lambda.f._mth90(arg$1, (Character)obj);
                }

                public static Effect1 lambdaFactory$(StringBuffer stringbuffer)
                {
                    return new .Lambda._cls1(stringbuffer);
                }

                private final StringBuffer arg$1;

                    private .Lambda._cls1(StringBuffer stringbuffer)
                    {
                        arg$1 = stringbuffer;
                    }
            }

            cs.foreachDoEffect(.Lambda._cls1.lambdaFactory.(sb));
            return sb;
        }

        public volatile Object f(Object obj)
        {
            return f((Stream)obj);
        }

        private static void lambda$f$90(StringBuffer stringbuffer, Character c)
        {
            stringbuffer.append(c);
        }


    }
;
    public static final F Stream_StringBuilder = new F() {

        public StringBuilder f(Stream cs)
        {
            StringBuilder sb = new StringBuilder();
            class .Lambda._cls1
                implements Effect1
            {

                private static Effect1 get$Lambda(StringBuilder stringbuilder)
                {
                    return new .Lambda._cls1(stringbuilder);
                }

                public void f(Object obj)
                {
                    _cls21.lambda.f._mth91(arg$1, (Character)obj);
                }

                public static Effect1 lambdaFactory$(StringBuilder stringbuilder)
                {
                    return new .Lambda._cls1(stringbuilder);
                }

                private final StringBuilder arg$1;

                    private .Lambda._cls1(StringBuilder stringbuilder)
                    {
                        arg$1 = stringbuilder;
                    }
            }

            cs.foreachDoEffect(.Lambda._cls1.lambdaFactory.(sb));
            return sb;
        }

        public volatile Object f(Object obj)
        {
            return f((Stream)obj);
        }

        private static void lambda$f$91(StringBuilder stringbuilder, Character c)
        {
            stringbuilder.append(c);
        }


    }
;
    public static final F Option_String = new F() {

        public String f(Option o)
        {
            return List.asString(o.toList());
        }

        public volatile Object f(Object obj)
        {
            return f((Option)obj);
        }

    }
;
    public static final F Option_StringBuffer = new F() {

        public StringBuffer f(Option o)
        {
            return new StringBuffer(List.asString(o.toList()));
        }

        public volatile Object f(Object obj)
        {
            return f((Option)obj);
        }

    }
;
    public static final F Option_StringBuilder = new F() {

        public StringBuilder f(Option o)
        {
            return new StringBuilder(List.asString(o.toList()));
        }

        public volatile Object f(Object obj)
        {
            return f((Option)obj);
        }

    }
;
    public static final F String_List = new F() {

        public List f(String s)
        {
            return List.fromString(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F String_Array = new F() {

        public Array f(String s)
        {
            return List.fromString(s).toArray();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F String_Option = new F() {

        public Option f(String s)
        {
            return List.fromString(s).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F String_Stream = new F() {

        public Stream f(String s)
        {
            return List.fromString(s).toStream();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F String_StringBuffer = new F() {

        public StringBuffer f(String s)
        {
            return new StringBuffer(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F String_StringBuilder = new F() {

        public StringBuilder f(String s)
        {
            return new StringBuilder(s);
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F StringBuffer_List = new F() {

        public List f(StringBuffer s)
        {
            return List.fromString(s.toString());
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
;
    public static final F StringBuffer_Array = new F() {

        public Array f(StringBuffer s)
        {
            return List.fromString(s.toString()).toArray();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
;
    public static final F StringBuffer_Stream = new F() {

        public Stream f(StringBuffer s)
        {
            return List.fromString(s.toString()).toStream();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
;
    public static final F StringBuffer_Option = new F() {

        public Option f(StringBuffer s)
        {
            return List.fromString(s.toString()).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
;
    public static final F StringBuffer_String = new F() {

        public String f(StringBuffer s)
        {
            return s.toString();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
;
    public static final F StringBuffer_StringBuilder = new F() {

        public StringBuilder f(StringBuffer s)
        {
            return new StringBuilder(s);
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuffer)obj);
        }

    }
;
    public static final F StringBuilder_List = new F() {

        public List f(StringBuilder s)
        {
            return List.fromString(s.toString());
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
;
    public static final F StringBuilder_Array = new F() {

        public Array f(StringBuilder s)
        {
            return List.fromString(s.toString()).toArray();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
;
    public static final F StringBuilder_Stream = new F() {

        public Stream f(StringBuilder s)
        {
            return List.fromString(s.toString()).toStream();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
;
    public static final F StringBuilder_Option = new F() {

        public Option f(StringBuilder s)
        {
            return List.fromString(s.toString()).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
;
    public static final F StringBuilder_String = new F() {

        public String f(StringBuilder s)
        {
            return s.toString();
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
;
    public static final F StringBuilder_StringBuffer = new F() {

        public StringBuffer f(StringBuilder s)
        {
            return new StringBuffer(s);
        }

        public volatile Object f(Object obj)
        {
            return f((StringBuilder)obj);
        }

    }
;














}
