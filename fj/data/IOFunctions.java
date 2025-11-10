// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOFunctions.java

package fj.data;

import fj.*;
import fj.function.Try0;
import java.io.*;
import java.lang.invoke.MethodHandles;
import java.nio.charset.Charset;
import java.util.Arrays;

// Referenced classes of package fj.data:
//            Iteratee, List, IO, Stream, 
//            State, Validation, Option, SafeIO

public class IOFunctions
{

    public IOFunctions()
    {
    }

    public static Try0 toTry(IO io)
    {
        class .Lambda._cls1
            implements Try0
        {

            private static Try0 get$Lambda(IO io1)
            {
                return new .Lambda._cls1(io1);
            }

            public Object f()
            {
                return IOFunctions.lambda$toTry$105(arg$1);
            }

            public static Try0 lambdaFactory$(IO io1)
            {
                return new .Lambda._cls1(io1);
            }

            private final IO arg$1;

            private .Lambda._cls1(IO io1)
            {
                arg$1 = io1;
            }
        }

        return .Lambda._cls1.lambdaFactory.(io);
    }

    public static P1 p(IO io)
    {
        return Try.f(toTry(io));
    }

    public static IO io(P1 p)
    {
        class .Lambda._cls2
            implements IO
        {

            private static IO get$Lambda(P1 p1)
            {
                return new .Lambda._cls2(p1);
            }

            public Object run()
            {
                return IOFunctions.lambda$io$106(arg$1);
            }

            public static IO lambdaFactory$(P1 p1)
            {
                return new .Lambda._cls2(p1);
            }

            private final P1 arg$1;

            private .Lambda._cls2(P1 p1)
            {
                arg$1 = p1;
            }
        }

        return .Lambda._cls2.lambdaFactory.(p);
    }

    public static IO io(Try0 t)
    {
        class .Lambda._cls3
            implements IO
        {

            private static IO get$Lambda(Try0 try0)
            {
                return new .Lambda._cls3(try0);
            }

            public Object run()
            {
                return IOFunctions.lambda$io$107(arg$1);
            }

            public static IO lambdaFactory$(Try0 try0)
            {
                return new .Lambda._cls3(try0);
            }

            private final Try0 arg$1;

            private .Lambda._cls3(Try0 try0)
            {
                arg$1 = try0;
            }
        }

        return .Lambda._cls3.lambdaFactory.(t);
    }

    public static IO closeReader(Reader r)
    {
        return new IO(r) {

            public Unit run()
                throws IOException
            {
                r.close();
                return Unit.unit();
            }

            public volatile Object run()
                throws IOException
            {
                return run();
            }

            final Reader val$r;

            
            {
                r = reader;
                super();
            }
        }
;
    }

    public static IO enumFileLines(File f, Option encoding, Iteratee.IterV i)
    {
        return bracket(bufferedReader(f, encoding), Function.vary(closeReader), Function.partialApply2(lineReader(), i));
    }

    public static IO enumFileCharChunks(File f, Option encoding, Iteratee.IterV i)
    {
        return bracket(fileReader(f, encoding), Function.vary(closeReader), Function.partialApply2(charChunkReader(), i));
    }

    public static IO enumFileChars(File f, Option encoding, Iteratee.IterV i)
    {
        return bracket(fileReader(f, encoding), Function.vary(closeReader), Function.partialApply2(charChunkReader2(), i));
    }

    public static IO bufferedReader(File f, Option encoding)
    {
        return map(fileReader(f, encoding), new F() {

            public BufferedReader f(Reader a)
            {
                return new BufferedReader(a);
            }

            public volatile Object f(Object obj)
            {
                return f((Reader)obj);
            }

        }
);
    }

    public static IO fileReader(File f, Option encoding)
    {
        return new IO(f, encoding) {

            public Reader run()
                throws IOException
            {
                FileInputStream fis = new FileInputStream(f);
                return encoding.isNone() ? new InputStreamReader(fis) : new InputStreamReader(fis, (Charset)encoding.some());
            }

            public volatile Object run()
                throws IOException
            {
                return run();
            }

            final File val$f;
            final Option val$encoding;

            
            {
                f = file;
                encoding = option;
                super();
            }
        }
;
    }

    public static final IO bracket(IO init, F fin, F body)
    {
        return new IO(init, body, fin) {

            public Object run()
                throws IOException
            {
                Object a = init.run();
                Object obj;
                try
                {
                    obj = ((IO)body.f(a)).run();
                }
                catch(IOException e)
                {
                    throw e;
                }
                fin.f(a);
                return obj;
                Exception exception;
                exception;
                fin.f(a);
                throw exception;
            }

            final IO val$init;
            final F val$body;
            final F val$fin;

            
            {
                init = io1;
                body = f;
                fin = f1;
                super();
            }
        }
;
    }

    public static final IO unit(Object a)
    {
        return new IO(a) {

            public Object run()
                throws IOException
            {
                return a;
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
;
    }

    public static final IO lazy(P1 p)
    {
        class .Lambda._cls4
            implements IO
        {

            private static IO get$Lambda(P1 p1)
            {
                return new .Lambda._cls4(p1);
            }

            public Object run()
            {
                return IOFunctions.lambda$lazy$108(arg$1);
            }

            public static IO lambdaFactory$(P1 p1)
            {
                return new .Lambda._cls4(p1);
            }

            private final P1 arg$1;

            private .Lambda._cls4(P1 p1)
            {
                arg$1 = p1;
            }
        }

        return .Lambda._cls4.lambdaFactory.(p);
    }

    public static final IO lazy(F f)
    {
        class .Lambda._cls5
            implements IO
        {

            private static IO get$Lambda(F f1)
            {
                return new .Lambda._cls5(f1);
            }

            public Object run()
            {
                return IOFunctions.lambda$lazy$109(arg$1);
            }

            public static IO lambdaFactory$(F f1)
            {
                return new .Lambda._cls5(f1);
            }

            private final F arg$1;

            private .Lambda._cls5(F f)
            {
                arg$1 = f;
            }
        }

        return .Lambda._cls5.lambdaFactory.(f);
    }

    public static final SafeIO lazySafe(F f)
    {
        class .Lambda._cls6
            implements SafeIO
        {

            private static SafeIO get$Lambda(F f1)
            {
                return new .Lambda._cls6(f1);
            }

            public Object run()
            {
                return IOFunctions.lambda$lazySafe$110(arg$1);
            }

            public static SafeIO lambdaFactory$(F f1)
            {
                return new .Lambda._cls6(f1);
            }

            private final F arg$1;

            private .Lambda._cls6(F f)
            {
                arg$1 = f;
            }
        }

        return .Lambda._cls6.lambdaFactory.(f);
    }

    public static final SafeIO lazySafe(P1 f)
    {
        class .Lambda._cls7
            implements SafeIO
        {

            private static SafeIO get$Lambda(P1 p1)
            {
                return new .Lambda._cls7(p1);
            }

            public Object run()
            {
                return IOFunctions.lambda$lazySafe$111(arg$1);
            }

            public static SafeIO lambdaFactory$(P1 p1)
            {
                return new .Lambda._cls7(p1);
            }

            private final P1 arg$1;

            private .Lambda._cls7(P1 p1)
            {
                arg$1 = p1;
            }
        }

        return .Lambda._cls7.lambdaFactory.(f);
    }

    public static F lineReader()
    {
        F isDone = new F() {

            public Boolean f(Iteratee.IterV i)
            {
                return (Boolean)((P1)i.fold(done, cont))._1();
            }

            public volatile Object f(Object obj)
            {
                return f((Iteratee.IterV)obj);
            }

            final F done = Function.constant(P.p(Boolean.valueOf(true)));
            final F cont = Function.constant(P.p(Boolean.valueOf(false)));

        }
;
        return new F(isDone) {

            public F f(final BufferedReader r)
            {
                return new F() {

                    public IO f(final Iteratee.IterV it)
                    {
                        return new IO() {

                            public Iteratee.IterV run()
                                throws IOException
                            {
                                Iteratee.IterV i;
                                F cont;
                                for(i = it; !((Boolean)isDone.f(i)).booleanValue(); i = (Iteratee.IterV)((P1)i.fold(done, cont))._1())
                                {
                                    String s = r.readLine();
                                    if(s == null)
                                        return i;
                                    Iteratee.Input input = Iteratee.Input.el(s);
                                    cont = F1Functions.lazy(Function.apply(input));
                                }

                                return i;
                            }

                            public volatile Object run()
                                throws IOException
                            {
                                return run();
                            }

                            final Iteratee.IterV val$it;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            it = iterv;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Iteratee.IterV)obj);
                    }

                    final F done = Bottom.errorF("iteratee is done");
                    final BufferedReader val$r;
                    final _cls8 this$0;

                    
                    {
                        this.this$0 = _cls8.this;
                        r = bufferedreader;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((BufferedReader)obj);
            }

            final F val$isDone;

            
            {
                isDone = f1;
                super();
            }
        }
;
    }

    public static F charChunkReader()
    {
        F isDone = new F() {

            public Boolean f(Iteratee.IterV i)
            {
                return (Boolean)((P1)i.fold(done, cont))._1();
            }

            public volatile Object f(Object obj)
            {
                return f((Iteratee.IterV)obj);
            }

            final F done = Function.constant(P.p(Boolean.valueOf(true)));
            final F cont = Function.constant(P.p(Boolean.valueOf(false)));

        }
;
        return new F(isDone) {

            public F f(final Reader r)
            {
                return new F() {

                    public IO f(final Iteratee.IterV it)
                    {
                        return new IO() {

                            public Iteratee.IterV run()
                                throws IOException
                            {
                                Iteratee.IterV i;
                                F cont;
                                for(i = it; !((Boolean)isDone.f(i)).booleanValue(); i = (Iteratee.IterV)((P1)i.fold(done, cont))._1())
                                {
                                    char buffer[] = new char[4096];
                                    int numRead = r.read(buffer);
                                    if(numRead == -1)
                                        return i;
                                    if(numRead < buffer.length)
                                        buffer = Arrays.copyOfRange(buffer, 0, numRead);
                                    Iteratee.Input input = Iteratee.Input.el(buffer);
                                    cont = F1Functions.lazy(Function.apply(input));
                                }

                                return i;
                            }

                            public volatile Object run()
                                throws IOException
                            {
                                return run();
                            }

                            final Iteratee.IterV val$it;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            it = iterv;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Iteratee.IterV)obj);
                    }

                    final F done = Bottom.errorF("iteratee is done");
                    final Reader val$r;
                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
                        r = reader;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Reader)obj);
            }

            final F val$isDone;

            
            {
                isDone = f1;
                super();
            }
        }
;
    }

    public static F charChunkReader2()
    {
        F isDone = new F() {

            public Boolean f(Iteratee.IterV i)
            {
                return (Boolean)((P1)i.fold(done, cont))._1();
            }

            public volatile Object f(Object obj)
            {
                return f((Iteratee.IterV)obj);
            }

            final F done = Function.constant(P.p(Boolean.valueOf(true)));
            final F cont = Function.constant(P.p(Boolean.valueOf(false)));

        }
;
        return new F(isDone) {

            public F f(final Reader r)
            {
                return new F() {

                    public IO f(final Iteratee.IterV it)
                    {
                        return new IO() {

                            public Iteratee.IterV run()
                                throws IOException
                            {
                                Iteratee.IterV i;
                                for(i = it; !((Boolean)isDone.f(i)).booleanValue();)
                                {
                                    char buffer[] = new char[4096];
                                    int numRead = r.read(buffer);
                                    if(numRead == -1)
                                        return i;
                                    if(numRead < buffer.length)
                                        buffer = Arrays.copyOfRange(buffer, 0, numRead);
                                    int c = 0;
                                    while(c < buffer.length) 
                                    {
                                        Iteratee.Input input = Iteratee.Input.el(Character.valueOf(buffer[c]));
                                        F cont = Function.apply(input);
                                        i = (Iteratee.IterV)i.fold(done, cont);
                                        c++;
                                    }
                                }

                                return i;
                            }

                            public volatile Object run()
                                throws IOException
                            {
                                return run();
                            }

                            final Iteratee.IterV val$it;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            it = iterv;
                            super();
                        }
                        }
;
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Iteratee.IterV)obj);
                    }

                    final F done = Bottom.errorF("iteratee is done");
                    final Reader val$r;
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        r = reader;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Reader)obj);
            }

            final F val$isDone;

            
            {
                isDone = f1;
                super();
            }
        }
;
    }

    public static final IO map(IO io, F f)
    {
        return new IO(f, io) {

            public Object run()
                throws IOException
            {
                return f.f(io.run());
            }

            final F val$f;
            final IO val$io;

            
            {
                f = f1;
                io = io1;
                super();
            }
        }
;
    }

    public static final IO bind(IO io, F f)
    {
        return new IO(f, io) {

            public Object run()
                throws IOException
            {
                return ((IO)f.f(io.run())).run();
            }

            final F val$f;
            final IO val$io;

            
            {
                f = f1;
                io = io1;
                super();
            }
        }
;
    }

    public static IO sequence(List list)
    {
        class .Lambda._cls8
            implements F2
        {

            public Object f(Object obj, Object obj1)
            {
                return IOFunctions.lambda$sequence$114((IO)obj, (IO)obj1);
            }

            public static F2 lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls8 instance = new .Lambda._cls8();


            private .Lambda._cls8()
            {
            }
        }

        F2 f2 = .Lambda._cls8.lambdaFactory.();
        return (IO)list.foldRight(f2, unit(List.nil()));
    }

    public static IO sequence(Stream stream)
    {
        class .Lambda._cls9
            implements F2
        {

            public Object f(Object obj, Object obj1)
            {
                return IOFunctions.lambda$sequence$118((IO)obj, (IO)obj1);
            }

            public static F2 lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls9 instance = new .Lambda._cls9();


            private .Lambda._cls9()
            {
            }
        }

        F2 f2 = .Lambda._cls9.lambdaFactory.();
        return (IO)stream.foldLeft(f2, unit(Stream.nil()));
    }

    public static IO traverse(List list, F f)
    {
        class .Lambda._cls10
            implements F2
        {

            private static F2 get$Lambda(F f1)
            {
                return new .Lambda._cls10(f1);
            }

            public Object f(Object obj, Object obj1)
            {
                return IOFunctions.lambda$traverse$121(arg$1, obj, (IO)obj1);
            }

            public static F2 lambdaFactory$(F f1)
            {
                return new .Lambda._cls10(f1);
            }

            private final F arg$1;

            private .Lambda._cls10(F f1)
            {
                arg$1 = f1;
            }
        }

        F2 f2 = .Lambda._cls10.lambdaFactory.(f);
        return (IO)list.foldRight(f2, unit(List.nil()));
    }

    public static IO join(IO io1)
    {
        class .Lambda._cls11
            implements F
        {

            public Object f(Object obj)
            {
                return IOFunctions.lambda$join$122((IO)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls11 instance = new .Lambda._cls11();


            private .Lambda._cls11()
            {
            }
        }

        return bind(io1, .Lambda._cls11.lambdaFactory.());
    }

    public static SafeIO toSafeIO(IO io)
    {
        class .Lambda._cls12
            implements SafeIO
        {

            private static SafeIO get$Lambda(IO io1)
            {
                return new .Lambda._cls12(io1);
            }

            public Object run()
            {
                return IOFunctions.lambda$toSafeIO$124(arg$1);
            }

            public static SafeIO lambdaFactory$(IO io1)
            {
                return new .Lambda._cls12(io1);
            }

            private final IO arg$1;

            private .Lambda._cls12(IO io1)
            {
                arg$1 = io1;
            }
        }

        return .Lambda._cls12.lambdaFactory.(io);
    }

    public static IO append(IO io1, IO io2)
    {
        class .Lambda._cls13
            implements IO
        {

            private static IO get$Lambda(IO io3, IO io4)
            {
                return new .Lambda._cls13(io3, io4);
            }

            public Object run()
            {
                return IOFunctions.lambda$append$125(arg$1, arg$2);
            }

            public static IO lambdaFactory$(IO io3, IO io4)
            {
                return new .Lambda._cls13(io3, io4);
            }

            private final IO arg$1;
            private final IO arg$2;

            private .Lambda._cls13(IO io1, IO io2)
            {
                arg$1 = io1;
                arg$2 = io2;
            }
        }

        return .Lambda._cls13.lambdaFactory.(io1, io2);
    }

    public static IO left(IO io1, IO io2)
    {
        class .Lambda._cls14
            implements IO
        {

            private static IO get$Lambda(IO io3, IO io4)
            {
                return new .Lambda._cls14(io3, io4);
            }

            public Object run()
            {
                return IOFunctions.lambda$left$126(arg$1, arg$2);
            }

            public static IO lambdaFactory$(IO io3, IO io4)
            {
                return new .Lambda._cls14(io3, io4);
            }

            private final IO arg$1;
            private final IO arg$2;

            private .Lambda._cls14(IO io1, IO io2)
            {
                arg$1 = io1;
                arg$2 = io2;
            }
        }

        return .Lambda._cls14.lambdaFactory.(io1, io2);
    }

    public static IO flatMap(IO io, F f)
    {
        return bind(io, f);
    }

    static IO sequenceWhile(Stream stream, F f)
    {
        return new IO(stream, f) {

            public Stream run()
                throws IOException
            {
                boolean loop = true;
                Stream input = stream;
                Stream result = Stream.nil();
                while(loop) 
                    if(input.isEmpty())
                    {
                        loop = false;
                    } else
                    {
                        Object a = ((IO)input.head()).run();
                        if(!((Boolean)f.f(a)).booleanValue())
                        {
                            loop = false;
                        } else
                        {
                            input = (Stream)input.tail()._1();
                            result = result.cons(a);
                        }
                    }
                return result.reverse();
            }

            public volatile Object run()
                throws IOException
            {
                return run();
            }

            final Stream val$stream;
            final F val$f;

            
            {
                stream = stream1;
                f = f1;
                super();
            }
        }
;
    }

    public static IO apply(IO io, IO iof)
    {
        class .Lambda._cls15
            implements F
        {

            private static F get$Lambda(IO io1)
            {
                return new .Lambda._cls15(io1);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$apply$128(arg$1, (F)obj);
            }

            public static F lambdaFactory$(IO io1)
            {
                return new .Lambda._cls15(io1);
            }

            private final IO arg$1;

            private .Lambda._cls15(IO io1)
            {
                arg$1 = io1;
            }
        }

        return bind(iof, .Lambda._cls15.lambdaFactory.(io));
    }

    public static IO liftM2(IO ioa, IO iob, F2 f)
    {
        class .Lambda._cls16
            implements F
        {

            private static F get$Lambda(IO io1, F2 f2)
            {
                return new .Lambda._cls16(io1, f2);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$liftM2$130(arg$1, arg$2, obj);
            }

            public static F lambdaFactory$(IO io1, F2 f2)
            {
                return new .Lambda._cls16(io1, f2);
            }

            private final IO arg$1;
            private final F2 arg$2;

            private .Lambda._cls16(IO io1, F2 f2)
            {
                arg$1 = io1;
                arg$2 = f2;
            }
        }

        return bind(ioa, .Lambda._cls16.lambdaFactory.(iob, f));
    }

    public static IO replicateM(IO ioa, int n)
    {
        return sequence(List.replicate(n, ioa));
    }

    public static IO readerState()
    {
        class .Lambda._cls17
            implements IO
        {

            public Object run()
            {
                return IOFunctions.lambda$readerState$133();
            }

            public static IO lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls17 instance = new .Lambda._cls17();


            private .Lambda._cls17()
            {
            }
        }

        return .Lambda._cls17.lambdaFactory.();
    }

    public static IO stdinReadLine()
    {
        class .Lambda._cls18
            implements IO
        {

            public Object run()
            {
                return IOFunctions.lambda$stdinReadLine$134();
            }

            public static IO lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls18 instance = new .Lambda._cls18();


            private .Lambda._cls18()
            {
            }
        }

        return .Lambda._cls18.lambdaFactory.();
    }

    public static IO stdoutPrintln(String s)
    {
        class .Lambda._cls19
            implements IO
        {

            private static IO get$Lambda(String s1)
            {
                return new .Lambda._cls19(s1);
            }

            public Object run()
            {
                return IOFunctions.lambda$stdoutPrintln$135(arg$1);
            }

            public static IO lambdaFactory$(String s1)
            {
                return new .Lambda._cls19(s1);
            }

            private final String arg$1;

            private .Lambda._cls19(String s)
            {
                arg$1 = s;
            }
        }

        return .Lambda._cls19.lambdaFactory.(s);
    }

    private static Unit lambda$stdoutPrintln$135(String s)
        throws IOException
    {
        System.out.println(s);
        return Unit.unit();
    }

    private static String lambda$stdinReadLine$134()
        throws IOException
    {
        return stdinBufferedReader.readLine();
    }

    private static State lambda$readerState$133()
        throws IOException
    {
        class .Lambda._cls20
            implements F
        {

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$132((BufferedReader)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls20 instance = new .Lambda._cls20();


            private .Lambda._cls20()
            {
            }
        }

        return State.unit(.Lambda._cls20.lambdaFactory.());
    }

    private static P2 lambda$null$132(BufferedReader r)
    {
        class .Lambda._cls21
            implements Try1
        {

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$131((BufferedReader)obj);
            }

            public static Try1 lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls21 instance = new .Lambda._cls21();


            private .Lambda._cls21()
            {
            }
        }

        return P.p(r, Try.f(.Lambda._cls21.lambdaFactory.()).f(r));
    }

    private static String lambda$null$131(BufferedReader r2)
        throws IOException
    {
        return r2.readLine();
    }

    private static IO lambda$liftM2$130(IO io1, F2 f2, Object a)
    {
        class .Lambda._cls22
            implements F
        {

            private static F get$Lambda(F2 f2_1, Object obj)
            {
                return new .Lambda._cls22(f2_1, obj);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$129(arg$1, arg$2, obj);
            }

            public static F lambdaFactory$(F2 f2_1, Object obj)
            {
                return new .Lambda._cls22(f2_1, obj);
            }

            private final F2 arg$1;
            private final Object arg$2;

            private .Lambda._cls22(F2 f2, Object obj)
            {
                arg$1 = f2;
                arg$2 = obj;
            }
        }

        return map(io1, .Lambda._cls22.lambdaFactory.(f2, a));
    }

    private static Object lambda$null$129(F2 f2, Object obj, Object b)
    {
        return f2.f(obj, b);
    }

    private static IO lambda$apply$128(IO io1, F f)
    {
        class .Lambda._cls23
            implements F
        {

            private static F get$Lambda(F f1)
            {
                return new .Lambda._cls23(f1);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$127(arg$1, obj);
            }

            public static F lambdaFactory$(F f1)
            {
                return new .Lambda._cls23(f1);
            }

            private final F arg$1;

            private .Lambda._cls23(F f1)
            {
                arg$1 = f1;
            }
        }

        return map(io1, .Lambda._cls23.lambdaFactory.(f));
    }

    private static Object lambda$null$127(F f, Object a)
    {
        return f.f(a);
    }

    private static Object lambda$left$126(IO io1, IO io2)
        throws IOException
    {
        Object a = io1.run();
        io2.run();
        return a;
    }

    private static Object lambda$append$125(IO io1, IO io2)
        throws IOException
    {
        io1.run();
        return io2.run();
    }

    private static Validation lambda$toSafeIO$124(IO io1)
    {
        class .Lambda._cls24
            implements Try0
        {

            private static Try0 get$Lambda(IO io2)
            {
                return new .Lambda._cls24(io2);
            }

            public Object f()
            {
                return IOFunctions.lambda$null$123(arg$1);
            }

            public static Try0 lambdaFactory$(IO io2)
            {
                return new .Lambda._cls24(io2);
            }

            private final IO arg$1;

            private .Lambda._cls24(IO io1)
            {
                arg$1 = io1;
            }
        }

        return (Validation)Try.f(.Lambda._cls24.lambdaFactory.(io1))._1();
    }

    private static Object lambda$null$123(IO io1)
        throws IOException
    {
        return io1.run();
    }

    private static IO lambda$join$122(IO io2)
    {
        return io2;
    }

    private static IO lambda$traverse$121(F f, Object a, IO acc)
    {
        class .Lambda._cls25
            implements F
        {

            private static F get$Lambda(F f1, Object obj)
            {
                return new .Lambda._cls25(f1, obj);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$120(arg$1, arg$2, (List)obj);
            }

            public static F lambdaFactory$(F f1, Object obj)
            {
                return new .Lambda._cls25(f1, obj);
            }

            private final F arg$1;
            private final Object arg$2;

            private .Lambda._cls25(F f1, Object obj)
            {
                arg$1 = f1;
                arg$2 = obj;
            }
        }

        return bind(acc, .Lambda._cls25.lambdaFactory.(f, a));
    }

    private static IO lambda$null$120(F f, Object obj, List bs)
    {
        class .Lambda._cls26
            implements F
        {

            private static F get$Lambda(List list)
            {
                return new .Lambda._cls26(list);
            }

            public Object f(Object obj1)
            {
                return IOFunctions.lambda$null$119(arg$1, obj1);
            }

            public static F lambdaFactory$(List list)
            {
                return new .Lambda._cls26(list);
            }

            private final List arg$1;

            private .Lambda._cls26(List list)
            {
                arg$1 = list;
            }
        }

        return map((IO)f.f(obj), .Lambda._cls26.lambdaFactory.(bs));
    }

    private static List lambda$null$119(List list, Object b)
    {
        return list.append(List.list(new Object[] {
            b
        }));
    }

    private static IO lambda$sequence$118(IO ioList, IO io)
    {
        class .Lambda._cls27
            implements F
        {

            private static F get$Lambda(IO io1)
            {
                return new .Lambda._cls27(io1);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$117(arg$1, (Stream)obj);
            }

            public static F lambdaFactory$(IO io1)
            {
                return new .Lambda._cls27(io1);
            }

            private final IO arg$1;

            private .Lambda._cls27(IO io1)
            {
                arg$1 = io1;
            }
        }

        return bind(ioList, .Lambda._cls27.lambdaFactory.(io));
    }

    private static IO lambda$null$117(IO io1, Stream xs)
    {
        class .Lambda._cls28
            implements F
        {

            private static F get$Lambda(Stream stream)
            {
                return new .Lambda._cls28(stream);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$116(arg$1, obj);
            }

            public static F lambdaFactory$(Stream stream)
            {
                return new .Lambda._cls28(stream);
            }

            private final Stream arg$1;

            private .Lambda._cls28(Stream stream)
            {
                arg$1 = stream;
            }
        }

        return map(io1, .Lambda._cls28.lambdaFactory.(xs));
    }

    private static Stream lambda$null$116(Stream stream, Object x)
    {
        class .Lambda._cls29
            implements F
        {

            private static F get$Lambda(Stream stream1)
            {
                return new .Lambda._cls29(stream1);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$115(arg$1, (Unit)obj);
            }

            public static F lambdaFactory$(Stream stream1)
            {
                return new .Lambda._cls29(stream1);
            }

            private final Stream arg$1;

            private .Lambda._cls29(Stream stream)
            {
                arg$1 = stream;
            }
        }

        return Stream.cons(x, P.lazy(.Lambda._cls29.lambdaFactory.(stream)));
    }

    private static Stream lambda$null$115(Stream stream, Unit u)
    {
        return stream;
    }

    private static IO lambda$sequence$114(IO io, IO ioList)
    {
        class .Lambda._cls30
            implements F
        {

            private static F get$Lambda(IO io1)
            {
                return new .Lambda._cls30(io1);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$113(arg$1, (List)obj);
            }

            public static F lambdaFactory$(IO io1)
            {
                return new .Lambda._cls30(io1);
            }

            private final IO arg$1;

            private .Lambda._cls30(IO io1)
            {
                arg$1 = io1;
            }
        }

        return bind(ioList, .Lambda._cls30.lambdaFactory.(io));
    }

    private static IO lambda$null$113(IO io1, List xs)
    {
        class .Lambda._cls31
            implements F
        {

            private static F get$Lambda(List list)
            {
                return new .Lambda._cls31(list);
            }

            public Object f(Object obj)
            {
                return IOFunctions.lambda$null$112(arg$1, obj);
            }

            public static F lambdaFactory$(List list)
            {
                return new .Lambda._cls31(list);
            }

            private final List arg$1;

            private .Lambda._cls31(List list)
            {
                arg$1 = list;
            }
        }

        return map(io1, .Lambda._cls31.lambdaFactory.(xs));
    }

    private static List lambda$null$112(List list, Object x)
    {
        return List.cons(x, list);
    }

    private static Object lambda$lazySafe$111(P1 p1)
    {
        return p1._1();
    }

    private static Object lambda$lazySafe$110(F f)
    {
        return f.f(Unit.unit());
    }

    private static Object lambda$lazy$109(F f)
        throws IOException
    {
        return f.f(Unit.unit());
    }

    private static Object lambda$lazy$108(P1 p1)
        throws IOException
    {
        return p1._1();
    }

    private static Object lambda$io$107(Try0 try0)
        throws IOException
    {
        return try0.f();
    }

    private static Object lambda$io$106(P1 p1)
        throws IOException
    {
        return p1._1();
    }

    private static Object lambda$toTry$105(IO io1)
        throws IOException
    {
        return io1.run();
    }

    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final F closeReader = new F() {

        public IO f(Reader r)
        {
            return IOFunctions.closeReader(r);
        }

        public volatile Object f(Object obj)
        {
            return f((Reader)obj);
        }

    }
;
    public static final BufferedReader stdinBufferedReader;

    static 
    {
        stdinBufferedReader = new BufferedReader(new InputStreamReader(System.in));
    }































}
