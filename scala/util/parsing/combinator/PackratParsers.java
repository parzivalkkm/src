// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackratParsers.scala

package scala.util.parsing.combinator;

import scala.*;
import scala.collection.Iterator;
import scala.collection.TraversableLike;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.HashMap$;
import scala.package$;
import scala.runtime.*;
import scala.util.*;
import scala.util.parsing.input.Position;
import scala.util.parsing.input.Reader;

// Referenced classes of package scala.util.parsing.combinator:
//            Parsers

public interface PackratParsers
    extends Parsers
{
    public class LR. extends AbstractFunction3
        implements Serializable
    {

        public final String toString()
        {
            return "LR";
        }

        public LR apply(Parsers.ParseResult seed, Parsers.Parser rule, Option head)
        {
            return $outer. new LR(seed, rule, head);
        }

        public Option unapply(LR x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.seed(), x$0.rule(), x$0.head())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.scala$util$parsing$combinator$PackratParsers$$LR();
        }

        public volatile Object apply(Object v1, Object v2, Object v3)
        {
            return apply((Parsers.ParseResult)v1, (Parsers.Parser)v2, (Option)v3);
        }

        private final PackratParsers $outer;

        public LR.()
        {
            if(PackratParsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PackratParsers.this;
                super();
                return;
            }
        }
    }

    public class LR
        implements Product, Serializable
    {

        public Parsers.ParseResult seed()
        {
            return seed;
        }

        public void seed_$eq(Parsers.ParseResult x$1)
        {
            seed = x$1;
        }

        public Parsers.Parser rule()
        {
            return rule;
        }

        public void rule_$eq(Parsers.Parser x$1)
        {
            rule = x$1;
        }

        public Option head()
        {
            return head;
        }

        public void head_$eq(Option x$1)
        {
            head = x$1;
        }

        public Position getPos()
        {
            return class.scala.util.parsing.combinator.PackratParsers..getPosFromResult(scala$util$parsing$combinator$PackratParsers$LR$$$outer(), seed());
        }

        public LR copy(Parsers.ParseResult seed, Parsers.Parser rule, Option head)
        {
            return scala$util$parsing$combinator$PackratParsers$LR$$$outer(). new LR(seed, rule, head);
        }

        public Parsers.ParseResult copy$default$1()
        {
            return seed();
        }

        public Parsers.Parser copy$default$2()
        {
            return rule();
        }

        public Option copy$default$3()
        {
            return head();
        }

        public String productPrefix()
        {
            return "LR";
        }

        public int productArity()
        {
            return 3;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 2: default 28
        //                       0 57
        //                       1 50
        //                       2 43;
               goto _L1 _L2 _L3 _L4
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L4:
            head();
              goto _L5
_L3:
            rule();
              goto _L5
_L2:
            seed();
_L5:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof LR;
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
            if(x$1 instanceof LR)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Parsers.ParseResult parseresult;
            LR lr;
            Parsers.ParseResult parseresult1;
            lr = (LR)x$1;
            parseresult1 = seed();
            parseresult1;
            parseresult1;
            parseresult = lr.seed();
            JVM INSTR ifnonnull 51;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(parseresult == null) goto _L8; else goto _L7
_L6:
            parseresult;
            equals();
            JVM INSTR ifeq 135;
               goto _L8 _L7
_L8:
            Parsers.Parser parser;
            Parsers.Parser parser1 = rule();
            parser1;
            parser1;
            parser = lr.rule();
            JVM INSTR ifnonnull 82;
               goto _L9 _L10
_L9:
            JVM INSTR pop ;
            if(parser == null) goto _L11; else goto _L7
_L10:
            parser;
            equals();
            JVM INSTR ifeq 135;
               goto _L11 _L7
_L11:
            Option option;
            Option option1 = head();
            option1;
            option1;
            option = lr.head();
            JVM INSTR ifnonnull 114;
               goto _L12 _L13
_L12:
            JVM INSTR pop ;
            if(option == null) goto _L14; else goto _L7
_L13:
            option;
            equals();
            JVM INSTR ifeq 135;
               goto _L14 _L7
_L14:
            if(!lr.canEqual(this)) goto _L7; else goto _L15
_L15:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L16
_L4:
            false;
_L16:
            return;
        }

        public PackratParsers scala$util$parsing$combinator$PackratParsers$LR$$$outer()
        {
            return $outer;
        }

        private Parsers.ParseResult seed;
        private Parsers.Parser rule;
        private Option head;
        public final PackratParsers $outer;

        public LR(Parsers.ParseResult seed, Parsers.Parser rule, Option head)
        {
            this.seed = seed;
            this.rule = rule;
            this.head = head;
            if(PackratParsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PackratParsers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }

        private class class
        {

            public static PackratParser phrase(PackratParsers $this, Parsers.Parser p)
            {
                Parsers.Parser q = $this.scala$util$parsing$combinator$PackratParsers$$super$phrase(p);
                return $this. new PackratParser(q) {

                    public Parsers.ParseResult apply(Reader in)
                    {
                        Parsers.ParseResult parseresult;
                        if((in instanceof PackratReader) && ((PackratReader)in).outer() == $outer)
                        {
                            PackratReader packratreader = (PackratReader)in;
                            parseresult = q$1.apply(packratreader);
                        } else
                        {
                            parseresult = q$1.apply($outer. new PackratReader(in));
                        }
                        return parseresult;
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply((Reader)v1);
                    }

                    private final PackratParsers $outer;
                    private final Parsers.Parser q$1;

            public 
            {
                if(PackratParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PackratParsers.this;
                    this.q$1 = q$1;
                    super();
                    return;
                }
            }
                }
;
            }

            public static Position scala$util$parsing$combinator$PackratParsers$$getPosFromResult(PackratParsers $this, Parsers.ParseResult r)
            {
                return r.next().pos();
            }

            public static PackratParser parser2packrat(PackratParsers $this, Function0 p)
            {
                ObjectRef q$lzy = new ObjectRef(null);
                VolatileByteRef bitmap$0 = new VolatileByteRef((byte)0);
                return $this.memo($this.scala$util$parsing$combinator$PackratParsers$$super$Parser($this. new Serializable(q$lzy, p, bitmap$0) {

                    public final Parsers.ParseResult apply(Reader in)
                    {
                        return class.q._mth2($outer, q$lzy$1, p$3, bitmap$0$1).apply(in);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Reader)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final PackratParsers $outer;
                    private final ObjectRef q$lzy$1;
                    private final Function0 p$3;
                    private final VolatileByteRef bitmap$0$1;

            public 
            {
                if(PackratParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PackratParsers.this;
                    this.q$lzy$1 = q$lzy$1;
                    this.p$3 = p$3;
                    this.bitmap$0$1 = bitmap$0$1;
                    super();
                    return;
                }
            }
                }
));
            }

            public static Option scala$util$parsing$combinator$PackratParsers$$recall(PackratParsers $this, Parsers.Parser p, PackratReader in)
            {
                Option cached;
                Option head;
                cached = in.getFromCache(p);
                head = in.recursionHeads().get(in.pos());
                None$.MODULE$;
                if(None$.MODULE$ != null)
                    break MISSING_BLOCK_LABEL_36;
                JVM INSTR pop ;
                if(head == null)
                    break MISSING_BLOCK_LABEL_258;
                break MISSING_BLOCK_LABEL_44;
                head;
                equals();
                JVM INSTR ifne 258;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_44;
_L2:
                break MISSING_BLOCK_LABEL_258;
                Some some;
                if(!(head instanceof Some))
                    break MISSING_BLOCK_LABEL_261;
                some = (Some)head;
                if(some.x() == null)
                    break MISSING_BLOCK_LABEL_261;
                cached;
                None$ none$;
                none$ = None$.MODULE$;
                if(cached != null)
                    break MISSING_BLOCK_LABEL_85;
                JVM INSTR pop ;
                if(none$ != null)
                    break MISSING_BLOCK_LABEL_166;
                break MISSING_BLOCK_LABEL_92;
                none$;
                equals();
                JVM INSTR ifeq 166;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_92;
_L4:
                break MISSING_BLOCK_LABEL_166;
                Parsers.Parser parser = ((Head)some.x()).headParser();
                if(!((Head)some.x()).involvedSet().$colon$colon(parser).contains(p))
                    return new Some($this. new MemoEntry(package$.MODULE$.Right().apply(new Parsers.Failure($this, "dummy ", in))));
                if(((Head)some.x()).evalSet().contains(p))
                {
                    ((Head)some.x()).eq((List)((Head)some.x()).evalSet().filterNot($this. new Serializable(p) {

                        public final boolean apply(Parsers.Parser x$2)
                        {
                            x$2;
                            Parsers.Parser parser = p$1;
                            if(x$2 != null) goto _L2; else goto _L1
_L1:
                            JVM INSTR pop ;
                            if(parser == null) goto _L4; else goto _L3
_L2:
                            parser;
                            equals();
                            JVM INSTR ifeq 29;
                               goto _L4 _L3
_L4:
                            true;
                              goto _L5
_L3:
                            false;
_L5:
                            return;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((Parsers.Parser)v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final Parsers.Parser p$1;

            public 
            {
                this.p$1 = p$1;
                super();
            }
                    }
));
                    Parsers.ParseResult tempRes = p.apply(in);
                    MemoEntry tempEntry = (MemoEntry)cached.get();
                    tempEntry.eq(package$.MODULE$.Right().apply(tempRes));
                }
                return cached;
                throw new MatchError(head);
            }

            public static void scala$util$parsing$combinator$PackratParsers$$setupLR(PackratParsers $this, Parsers.Parser p, PackratReader in, LR recDetect)
            {
                None$ none$;
                Option option1 = recDetect.head();
                option1;
                option1;
                none$ = None$.MODULE$;
                JVM INSTR ifnonnull 22;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_13;
_L2:
                break MISSING_BLOCK_LABEL_22;
                JVM INSTR pop ;
                if(none$ != null)
                    break MISSING_BLOCK_LABEL_56;
                break MISSING_BLOCK_LABEL_30;
                none$;
                equals();
                JVM INSTR ifeq 56;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_30;
_L4:
                break MISSING_BLOCK_LABEL_56;
                recDetect.eq(new Some($this. new Head(p, Nil$.MODULE$, Nil$.MODULE$)));
                List these1 = in.lrStack().takeWhile($this. new Serializable(p) {

                    public final boolean apply(LR x$3)
                    {
                        Parsers.Parser parser;
                        Parsers.Parser parser1 = x$3.rule();
                        parser1;
                        parser1;
                        parser = p$2;
                        JVM INSTR ifnonnull 21;
                           goto _L1 _L2
_L1:
                        JVM INSTR pop ;
                        if(parser == null) goto _L4; else goto _L3
_L2:
                        parser;
                        equals();
                        JVM INSTR ifeq 32;
                           goto _L4 _L3
_L4:
                        false;
                          goto _L5
_L3:
                        true;
_L5:
                        return;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply((LR)v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final Parsers.Parser p$2;

            public 
            {
                this.p$2 = p$2;
                super();
            }
                }
);
_L9:
                LR lr;
                if(these1.isEmpty())
                    return;
                (lr = (LR)these1.head()).eq(recDetect.head());
                Option option;
                if(!(option = recDetect.head()).isEmpty()) goto _L6; else goto _L5
_L5:
                None$.MODULE$;
                  goto _L7
_L6:
                Head head1 = (Head)option.get();
                Parsers.Parser x$41;
                head1.eq(head1.involvedSet().$colon$colon(x$41 = lr.rule()));
                new Some(BoxedUnit.UNIT);
_L7:
                JVM INSTR pop ;
                these1 = (List)these1.tail();
                if(true) goto _L9; else goto _L8
_L8:
            }

            public static Parsers.ParseResult scala$util$parsing$combinator$PackratParsers$$lrAnswer(PackratParsers $this, Parsers.Parser p, PackratReader in, LR growable)
            {
                if(growable == null || !(growable.head() instanceof Some)) goto _L2; else goto _L1
_L1:
                Some some;
                Parsers.Parser parser;
                some = (Some)growable.head();
                parser = ((Head)some.x()).getHead();
                parser;
                if(parser != null) goto _L4; else goto _L3
_L3:
                JVM INSTR pop ;
                if(p == null) goto _L6; else goto _L5
_L4:
                p;
                equals();
                JVM INSTR ifeq 169;
                   goto _L6 _L5
_L6:
                Parsers.ParseResult parseresult;
                in.updateCacheAndGet(p, $this. new MemoEntry(package$.MODULE$.Right().apply(growable.seed())));
                parseresult = growable.seed();
                if(!(parseresult instanceof Parsers.Failure)) goto _L8; else goto _L7
_L7:
                Object obj;
                Parsers.Failure failure = (Parsers.Failure)parseresult;
                obj = failure;
                  goto _L9
_L8:
                if(!(parseresult instanceof Parsers.Error)) goto _L11; else goto _L10
_L10:
                Parsers.Error error = (Parsers.Error)parseresult;
                obj = error;
                  goto _L9
_L11:
                if(!(parseresult instanceof Parsers.Success)) goto _L13; else goto _L12
_L12:
                obj = grow($this, p, in, (Head)some.x());
_L9:
                obj;
                  goto _L14
_L13:
                throw new MatchError(parseresult);
_L5:
                growable.seed();
_L14:
                return;
_L2:
                throw new Exception("lrAnswer with no head !!");
            }

            public static PackratParser memo(PackratParsers $this, Parsers.Parser p)
            {
                return $this. new PackratParser(p) {

                    public Parsers.ParseResult apply(Reader in)
                    {
                        PackratReader inMem;
                        Option m;
                        inMem = (PackratReader)in;
                        m = class.scala.util.parsing.combinator.PackratParsers..recall($outer, p$4, inMem);
                        None$.MODULE$;
                        if(None$.MODULE$ != null)
                            break MISSING_BLOCK_LABEL_37;
                        JVM INSTR pop ;
                        if(m != null)
                            break MISSING_BLOCK_LABEL_267;
                        break MISSING_BLOCK_LABEL_45;
                        m;
                        equals();
                        JVM INSTR ifeq 267;
                           goto _L1 _L2
_L1:
                        break MISSING_BLOCK_LABEL_45;
_L2:
                        break MISSING_BLOCK_LABEL_267;
                        Parsers.ParseResult tempRes;
                        LR base;
                        Option option;
                        base = $outer. new LR(new Parsers.Failure($outer, "Base Failure", in), p$4, None$.MODULE$);
                        inMem.eq(inMem.lrStack().$colon$colon(base));
                        inMem.updateCacheAndGet(p$4, $outer. new MemoEntry(package$.MODULE$.Left().apply(base)));
                        tempRes = p$4.apply(in);
                        inMem.eq((List)inMem.lrStack().tail());
                        option = base.head();
                        None$.MODULE$;
                        if(None$.MODULE$ != null)
                            break MISSING_BLOCK_LABEL_172;
                        JVM INSTR pop ;
                        if(option != null)
                            break MISSING_BLOCK_LABEL_217;
                        break MISSING_BLOCK_LABEL_180;
                        option;
                        equals();
                        JVM INSTR ifeq 217;
                           goto _L3 _L4
_L3:
                        break MISSING_BLOCK_LABEL_180;
_L4:
                        break MISSING_BLOCK_LABEL_217;
                        Parsers.ParseResult parseresult;
                        inMem.updateCacheAndGet(p$4, $outer. new MemoEntry(package$.MODULE$.Right().apply(tempRes)));
                        parseresult = tempRes;
                        break MISSING_BLOCK_LABEL_250;
                        if(!(option instanceof Some))
                            break MISSING_BLOCK_LABEL_257;
                        base.eq(tempRes);
                        Parsers.ParseResult res = class.scala.util.parsing.combinator.PackratParsers..lrAnswer($outer, p$4, inMem, base);
                        parseresult = res;
                        Parsers.ParseResult parseresult3;
                        parseresult3 = parseresult;
                        break MISSING_BLOCK_LABEL_429;
                        throw new MatchError(option);
                        MemoEntry memoentry;
                        if(!(m instanceof Some))
                            break MISSING_BLOCK_LABEL_442;
                        Some some = (Some)m;
                        memoentry = (MemoEntry)some.x();
                        Parsers.ParseResult parseresult2;
                        if(memoentry != null && (memoentry.r() instanceof Left))
                        {
                            Left left = (Left)memoentry.r();
                            class.scala.util.parsing.combinator.PackratParsers..setupLR($outer, p$4, inMem, (LR)left.a());
                            LR lr = (LR)left.a();
                            if(lr != null)
                                parseresult2 = lr.seed();
                            else
                                throw new MatchError(lr);
                        } else
                        {
                            if(memoentry == null || !(memoentry.r() instanceof Right))
                                break MISSING_BLOCK_LABEL_432;
                            Right right = (Right)memoentry.r();
                            if(!(right.b() instanceof Parsers.ParseResult))
                                break MISSING_BLOCK_LABEL_432;
                            Parsers.ParseResult parseresult1 = (Parsers.ParseResult)right.b();
                            parseresult2 = parseresult1;
                        }
                        parseresult3 = parseresult2;
                        return parseresult3;
                        throw new MatchError(memoentry);
                        throw new MatchError(m);
                    }

                    public volatile Object apply(Object v1)
                    {
                        return apply((Reader)v1);
                    }

                    private final PackratParsers $outer;
                    private final Parsers.Parser p$4;

            public 
            {
                if(PackratParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PackratParsers.this;
                    this.p$4 = p$4;
                    super();
                    return;
                }
            }
                }
;
            }

            private static Parsers.ParseResult grow(PackratParsers $this, Parsers.Parser p, PackratReader rest, Head head)
            {
label0:
                {
                    Parsers.ParseResult parseresult2;
label1:
                    {
                        Parsers.ParseResult parseresult1;
                        do
                        {
                            rest.recursionHeads().put(rest.pos(), head);
                            MemoEntry memoentry = (MemoEntry)rest.getFromCache(p).get();
                            if(memoentry == null || !(memoentry.r() instanceof Right))
                                break label0;
                            Right right = (Right)memoentry.r();
                            parseresult1 = (Parsers.ParseResult)right.b();
                            head.eq(head.involvedSet());
                            Parsers.ParseResult tempRes = p.apply(rest);
                            if(!(tempRes instanceof Parsers.Success))
                                break;
                            Parsers.Success success = (Parsers.Success)tempRes;
                            if(scala$util$parsing$combinator$PackratParsers$$getPosFromResult($this, parseresult1).$less(scala$util$parsing$combinator$PackratParsers$$getPosFromResult($this, tempRes)))
                            {
                                rest.updateCacheAndGet(p, $this. new MemoEntry(package$.MODULE$.Right().apply(success)));
                                $this = $this;
                            } else
                            {
                                rest.recursionHeads().$minus$eq(rest.pos());
                                MemoEntry memoentry1 = (MemoEntry)rest.getFromCache(p).get();
                                if(memoentry1 != null && (memoentry1.r() instanceof Right))
                                {
                                    Right right1 = (Right)memoentry1.r();
                                    if(right1.b() instanceof Parsers.ParseResult)
                                    {
                                        Parsers.ParseResult parseresult = (Parsers.ParseResult)right1.b();
                                        parseresult2 = parseresult;
                                        break label1;
                                    }
                                }
                                throw new Exception("impossible match");
                            }
                        } while(true);
                        rest.recursionHeads().$minus$eq(rest.pos());
                        parseresult2 = parseresult1;
                    }
                    return parseresult2;
                }
                throw new Exception("impossible match");
            }

            private static final Parsers.Parser q$lzycompute$1(PackratParsers $this, ObjectRef q$lzy$1, Function0 p$3, VolatileByteRef bitmap$0$1)
            {
                PackratParsers packratparsers = $this;
                JVM INSTR monitorenter ;
                if((byte)(bitmap$0$1.elem & 1) == 0)
                {
                    q$lzy$1.elem = (Parsers.Parser)p$3.apply();
                    bitmap$0$1.elem = (byte)(bitmap$0$1.elem | 1);
                }
                $this;
                JVM INSTR monitorexit ;
                return (Parsers.Parser)q$lzy$1.elem;
                packratparsers;
                JVM INSTR monitorexit ;
                throw ;
            }

            public static final Parsers.Parser q$2(PackratParsers $this, ObjectRef q$lzy$1, Function0 p$3, VolatileByteRef bitmap$0$1)
            {
                return (byte)(bitmap$0$1.elem & 1) != 0 ? (Parsers.Parser)q$lzy$1.elem : q$lzycompute$1($this, q$lzy$1, p$3, bitmap$0$1);
            }

            public static void $init$(PackratParsers packratparsers)
            {
            }
        }

    }

    public class Head. extends AbstractFunction3
        implements Serializable
    {

        public final String toString()
        {
            return "Head";
        }

        public Head apply(Parsers.Parser headParser, List involvedSet, List evalSet)
        {
            return $outer. new Head(headParser, involvedSet, evalSet);
        }

        public Option unapply(Head x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.headParser(), x$0.involvedSet(), x$0.evalSet())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.scala$util$parsing$combinator$PackratParsers$$Head();
        }

        public volatile Object apply(Object v1, Object v2, Object v3)
        {
            return apply((Parsers.Parser)v1, (List)v2, (List)v3);
        }

        private final PackratParsers $outer;

        public Head.()
        {
            if(PackratParsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PackratParsers.this;
                super();
                return;
            }
        }
    }

    public class Head
        implements Product, Serializable
    {

        public Parsers.Parser headParser()
        {
            return headParser;
        }

        public void headParser_$eq(Parsers.Parser x$1)
        {
            headParser = x$1;
        }

        public List involvedSet()
        {
            return involvedSet;
        }

        public void involvedSet_$eq(List x$1)
        {
            involvedSet = x$1;
        }

        public List evalSet()
        {
            return evalSet;
        }

        public void evalSet_$eq(List x$1)
        {
            evalSet = x$1;
        }

        public Parsers.Parser getHead()
        {
            return headParser();
        }

        public Head copy(Parsers.Parser headParser, List involvedSet, List evalSet)
        {
            return scala$util$parsing$combinator$PackratParsers$Head$$$outer(). new Head(headParser, involvedSet, evalSet);
        }

        public Parsers.Parser copy$default$1()
        {
            return headParser();
        }

        public List copy$default$2()
        {
            return involvedSet();
        }

        public List copy$default$3()
        {
            return evalSet();
        }

        public String productPrefix()
        {
            return "Head";
        }

        public int productArity()
        {
            return 3;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 2: default 28
        //                       0 57
        //                       1 50
        //                       2 43;
               goto _L1 _L2 _L3 _L4
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L4:
            evalSet();
              goto _L5
_L3:
            involvedSet();
              goto _L5
_L2:
            headParser();
_L5:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Head;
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
            if(x$1 instanceof Head)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Parsers.Parser parser;
            Head head;
            Parsers.Parser parser1;
            head = (Head)x$1;
            parser1 = headParser();
            parser1;
            parser1;
            parser = head.headParser();
            JVM INSTR ifnonnull 51;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(parser == null) goto _L8; else goto _L7
_L6:
            parser;
            equals();
            JVM INSTR ifeq 135;
               goto _L8 _L7
_L8:
            List list;
            List list2 = involvedSet();
            list2;
            list2;
            list = head.involvedSet();
            JVM INSTR ifnonnull 82;
               goto _L9 _L10
_L9:
            JVM INSTR pop ;
            if(list == null) goto _L11; else goto _L7
_L10:
            list;
            equals();
            JVM INSTR ifeq 135;
               goto _L11 _L7
_L11:
            List list1;
            List list3 = evalSet();
            list3;
            list3;
            list1 = head.evalSet();
            JVM INSTR ifnonnull 114;
               goto _L12 _L13
_L12:
            JVM INSTR pop ;
            if(list1 == null) goto _L14; else goto _L7
_L13:
            list1;
            equals();
            JVM INSTR ifeq 135;
               goto _L14 _L7
_L14:
            if(!head.canEqual(this)) goto _L7; else goto _L15
_L15:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L16
_L4:
            false;
_L16:
            return;
        }

        public PackratParsers scala$util$parsing$combinator$PackratParsers$Head$$$outer()
        {
            return $outer;
        }

        private Parsers.Parser headParser;
        private List involvedSet;
        private List evalSet;
        public final PackratParsers $outer;

        public Head(Parsers.Parser headParser, List involvedSet, List evalSet)
        {
            this.headParser = headParser;
            this.involvedSet = involvedSet;
            this.evalSet = evalSet;
            if(PackratParsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PackratParsers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class MemoEntry.
        implements Serializable
    {

        public final String toString()
        {
            return "MemoEntry";
        }

        public MemoEntry apply(Either r)
        {
            return $outer. new MemoEntry(r);
        }

        public Option unapply(MemoEntry x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.r()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.scala$util$parsing$combinator$PackratParsers$$MemoEntry();
        }

        private final PackratParsers $outer;

        public MemoEntry.()
        {
            if(PackratParsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PackratParsers.this;
                super();
                return;
            }
        }
    }

    public class MemoEntry
        implements Product, Serializable
    {

        public Either r()
        {
            return r;
        }

        public void r_$eq(Either x$1)
        {
            r = x$1;
        }

        public Parsers.ParseResult getResult()
        {
            Either either;
label0:
            {
                Parsers.ParseResult parseresult;
label1:
                {
                    either = r();
                    if(either instanceof Left)
                    {
                        Left left = (Left)either;
                        if(left.a() != null)
                        {
                            parseresult = ((LR)left.a()).seed();
                            break label1;
                        }
                    }
                    if(!(either instanceof Right))
                        break label0;
                    Right right = (Right)either;
                    parseresult = (Parsers.ParseResult)right.b();
                }
                return parseresult;
            }
            throw new MatchError(either);
        }

        public MemoEntry copy(Either r)
        {
            return scala$util$parsing$combinator$PackratParsers$MemoEntry$$$outer(). new MemoEntry(r);
        }

        public Either copy$default$1()
        {
            return r();
        }

        public String productPrefix()
        {
            return "MemoEntry";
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
                return r();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof MemoEntry;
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
            if(x$1 instanceof MemoEntry)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Either either;
            MemoEntry memoentry;
            Either either1;
            memoentry = (MemoEntry)x$1;
            either1 = r();
            either1;
            either1;
            either = memoentry.r();
            JVM INSTR ifnonnull 51;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(either == null) goto _L8; else goto _L7
_L6:
            either;
            equals();
            JVM INSTR ifeq 71;
               goto _L8 _L7
_L8:
            if(!memoentry.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public PackratParsers scala$util$parsing$combinator$PackratParsers$MemoEntry$$$outer()
        {
            return $outer;
        }

        private Either r;
        public final PackratParsers $outer;

        public MemoEntry(Either r)
        {
            this.r = r;
            if(PackratParsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PackratParsers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public abstract class PackratParser extends Parsers.Parser
    {

        public PackratParsers scala$util$parsing$combinator$PackratParsers$PackratParser$$$outer()
        {
            return (PackratParsers)$outer;
        }

        public PackratParser()
        {
        }
    }

    public class PackratReader extends Reader
    {

        public HashMap scala$util$parsing$combinator$PackratParsers$$cache()
        {
            return scala$util$parsing$combinator$PackratParsers$$cache;
        }

        public Option scala$util$parsing$combinator$PackratParsers$$getFromCache(Parsers.Parser p)
        {
            return scala$util$parsing$combinator$PackratParsers$$cache().get(new Tuple2(p, pos()));
        }

        public MemoEntry scala$util$parsing$combinator$PackratParsers$$updateCacheAndGet(Parsers.Parser p, MemoEntry w)
        {
            scala$util$parsing$combinator$PackratParsers$$cache().put(new Tuple2(p, pos()), w);
            return w;
        }

        public HashMap scala$util$parsing$combinator$PackratParsers$$recursionHeads()
        {
            return scala$util$parsing$combinator$PackratParsers$$recursionHeads;
        }

        public List scala$util$parsing$combinator$PackratParsers$$lrStack()
        {
            return scala$util$parsing$combinator$PackratParsers$$lrStack;
        }

        public void scala$util$parsing$combinator$PackratParsers$$lrStack_$eq(List x$1)
        {
            scala$util$parsing$combinator$PackratParsers$$lrStack = x$1;
        }

        public CharSequence source()
        {
            return scala$util$parsing$combinator$PackratParsers$PackratReader$$underlying.source();
        }

        public int offset()
        {
            return scala$util$parsing$combinator$PackratParsers$PackratReader$$underlying.offset();
        }

        public Object first()
        {
            return scala$util$parsing$combinator$PackratParsers$PackratReader$$underlying.first();
        }

        public Reader rest()
        {
            return new PackratReader() {

                public HashMap scala$util$parsing$combinator$PackratParsers$$cache()
                {
                    return scala$util$parsing$combinator$PackratParsers$$cache;
                }

                public HashMap scala$util$parsing$combinator$PackratParsers$$recursionHeads()
                {
                    return scala$util$parsing$combinator$PackratParsers$$recursionHeads;
                }

                private final HashMap scala$util$parsing$combinator$PackratParsers$$cache;
                private final HashMap scala$util$parsing$combinator$PackratParsers$$recursionHeads;

                public 
                {
                    scala$util$parsing$combinator$PackratParsers$$cache = cache();
                    scala$util$parsing$combinator$PackratParsers$$recursionHeads = recursionHeads();
                    eq(lrStack());
                }
            }
;
        }

        public Position pos()
        {
            return scala$util$parsing$combinator$PackratParsers$PackratReader$$underlying.pos();
        }

        public boolean atEnd()
        {
            return scala$util$parsing$combinator$PackratParsers$PackratReader$$underlying.atEnd();
        }

        public PackratParsers scala$util$parsing$combinator$PackratParsers$PackratReader$$$outer()
        {
            return $outer;
        }

        public final Reader scala$util$parsing$combinator$PackratParsers$PackratReader$$underlying;
        private final HashMap scala$util$parsing$combinator$PackratParsers$$cache;
        private final HashMap scala$util$parsing$combinator$PackratParsers$$recursionHeads;
        private List scala$util$parsing$combinator$PackratParsers$$lrStack;
        public final PackratParsers $outer;

        public PackratReader(Reader underlying)
        {
            scala$util$parsing$combinator$PackratParsers$PackratReader$$underlying = underlying;
            if(PackratParsers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PackratParsers.this;
                super();
                scala$util$parsing$combinator$PackratParsers$$cache = HashMap$.MODULE$.empty();
                scala$util$parsing$combinator$PackratParsers$$recursionHeads = HashMap$.MODULE$.empty();
                scala$util$parsing$combinator$PackratParsers$$lrStack = Nil$.MODULE$;
                return;
            }
        }
    }


    public abstract Parsers.Parser scala$util$parsing$combinator$PackratParsers$$super$phrase(Parsers.Parser parser);

    public abstract Parsers.Parser scala$util$parsing$combinator$PackratParsers$$super$Parser(Function1 function1);

    public abstract PackratParser phrase(Parsers.Parser parser);

    public abstract MemoEntry. scala$util$parsing$combinator$PackratParsers$$MemoEntry();

    public abstract LR. scala$util$parsing$combinator$PackratParsers$$LR();

    public abstract Head. scala$util$parsing$combinator$PackratParsers$$Head();

    public abstract PackratParser parser2packrat(Function0 function0);

    public abstract PackratParser memo(Parsers.Parser parser);
}
