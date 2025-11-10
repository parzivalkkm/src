// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Deep.java

package fj.data.fingertrees;

import fj.*;
import fj.data.List;
import fj.data.vector.*;

// Referenced classes of package fj.data.fingertrees:
//            FingerTree, Node, Digit, Measured, 
//            Four, MakeTree, Three, Two, 
//            One, Single, Empty

public final class Deep extends FingerTree
{

    Deep(Measured m, Object v, Digit prefix, FingerTree middle, Digit suffix)
    {
        super(m);
        this.v = v;
        this.prefix = prefix;
        this.middle = middle;
        this.suffix = suffix;
    }

    public Digit prefix()
    {
        return prefix;
    }

    public FingerTree middle()
    {
        return middle;
    }

    public Digit suffix()
    {
        return suffix;
    }

    public Object foldRight(F aff, Object z)
    {
        return prefix.foldRight(aff, middle.foldRight(Function.flip(Node.foldRight_(aff)), suffix.foldRight(aff, z)));
    }

    public Object reduceRight(F aff)
    {
        return prefix.foldRight(aff, middle.foldRight(Function.flip(Node.foldRight_(aff)), suffix.reduceRight(aff)));
    }

    public Object foldLeft(F bff, Object z)
    {
        return suffix.foldLeft(bff, middle.foldLeft(Node.foldLeft_(bff), prefix.foldLeft(bff, z)));
    }

    public Object reduceLeft(F aff)
    {
        return suffix.foldLeft(aff, middle.foldLeft(Node.foldLeft_(aff), prefix.reduceLeft(aff)));
    }

    public FingerTree map(F abf, Measured m)
    {
        return new Deep(m, v, prefix.map(abf, m), middle.map(Node.liftM(abf, m), m.nodeMeasured()), suffix.map(abf, m));
    }

    public Object measure()
    {
        return v;
    }

    public Object match(F empty, F single, F deep)
    {
        return deep.f(this);
    }

    public FingerTree cons(final Object a)
    {
        final Measured m = measured();
        final Object measure = m.sum(m.measure(a), v);
        final MakeTree mk = mkTree(m);
        return (FingerTree)prefix.match(new F() {

            public FingerTree f(One one)
            {
                return new Deep(m, measure, mk.two(a, one.value()), middle, suffix);
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
, new F() {

            public FingerTree f(Two two)
            {
                return new Deep(m, measure, mk.three(a, two.values()._1(), two.values()._2()), middle, suffix);
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
, new F() {

            public FingerTree f(Three three)
            {
                return new Deep(m, measure, mk.four(a, three.values()._1(), three.values()._2(), three.values()._3()), middle, suffix);
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
, new F() {

            public FingerTree f(Four four)
            {
                return new Deep(m, measure, mk.two(a, four.values()._1()), middle.cons(mk.node3(four.values()._2(), four.values()._3(), four.values()._4())), suffix);
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
);
    }

    public FingerTree snoc(final Object a)
    {
        final Measured m = measured();
        final Object measure = m.sum(m.measure(a), v);
        final MakeTree mk = mkTree(m);
        return (FingerTree)suffix.match(new F() {

            public FingerTree f(One one)
            {
                return new Deep(m, measure, prefix, middle, mk.two(one.value(), a));
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
, new F() {

            public FingerTree f(Two two)
            {
                return new Deep(m, measure, prefix, middle, mk.three(two.values()._1(), two.values()._2(), a));
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
, new F() {

            public FingerTree f(Three three)
            {
                return new Deep(m, measure, prefix, middle, mk.four(three.values()._1(), three.values()._2(), three.values()._3(), a));
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
, new F() {

            public FingerTree f(Four four)
            {
                return new Deep(m, measure, prefix, middle.snoc(mk.node3(four.values()._1(), four.values()._2(), four.values()._3())), mk.two(four.values()._4(), a));
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Measured val$m;
            final Object val$measure;
            final MakeTree val$mk;
            final Object val$a;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                measure = obj;
                mk = maketree;
                a = obj1;
                super();
            }
        }
);
    }

    public FingerTree append(final FingerTree t)
    {
        final Measured m = measured();
        return (FingerTree)t.match(Function.constant(t), new F() {

            public FingerTree f(Single single)
            {
                return t.snoc(single.value());
            }

            public volatile Object f(Object obj)
            {
                return f((Single)obj);
            }

            final FingerTree val$t;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                t = fingertree;
                super();
            }
        }
, new F() {

            public FingerTree f(Deep deep)
            {
                return new Deep(m, m.sum(measure(), deep.measure()), prefix, Deep.addDigits0(m, middle, suffix, deep.prefix, deep.middle), deep.suffix);
            }

            public volatile Object f(Object obj)
            {
                return f((Deep)obj);
            }

            final Measured val$m;
            final Deep this$0;

            
            {
                this.this$0 = Deep.this;
                m = measured;
                super();
            }
        }
);
    }

    public P2 lookup(F o, int i)
    {
        int spr = ((Integer)o.f(prefix.measure())).intValue();
        int spm = ((Integer)o.f(middle.measure())).intValue();
        if(i < spr)
            return null;
        if(i < spm)
            return null;
        else
            return null;
    }

    private static FingerTree addDigits0(Measured m, FingerTree m1, Digit s1, Digit p2, FingerTree m2)
    {
        MakeTree mk = mkTree(m);
        return (FingerTree)s1.match(new F(p2, m, m1, mk, m2) {

            public FingerTree f(final One one1)
            {
                return (FingerTree)p2.match(new F() {

                    public FingerTree f(One one2)
                    {
                        return Deep.append1(m, m1, mk.node2(one1.value(), one2.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final One val$one1;
                    final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
                        one1 = one;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two2)
                    {
                        V2 vs = two2.values();
                        return Deep.append1(m, m1, mk.node3(one1.value(), vs._1(), vs._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final One val$one1;
                    final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
                        one1 = one;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 vs = three.values();
                        return Deep.append2(m, m1, mk.node2(one1.value(), vs._1()), mk.node2(vs._2(), vs._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final One val$one1;
                    final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
                        one1 = one;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 vs = four.values();
                        return Deep.append2(m, m1, mk.node3(one1.value(), vs._1(), vs._2()), mk.node2(vs._3(), vs._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final One val$one1;
                    final _cls11 this$0;

                    
                    {
                        this.this$0 = _cls11.this;
                        one1 = one;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Digit val$p2;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final FingerTree val$m2;

            
            {
                p2 = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                m2 = fingertree1;
                super();
            }
        }
, new F(p2, m, m1, mk, m2) {

            public FingerTree f(Two two1)
            {
                final V2 v1 = two1.values();
                return (FingerTree)p2.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append1(m, m1, mk.node3(v1._1(), v1._2(), one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V2 val$v1;
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two2)
                    {
                        V2 v2 = two2.values();
                        return Deep.append2(m, m1, mk.node2(v1._1(), v1._2()), mk.node2(v2._1(), v2._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V2 val$v1;
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V2 val$v1;
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), v2._1()), mk.node3(v2._2(), v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V2 val$v1;
                    final _cls12 this$0;

                    
                    {
                        this.this$0 = _cls12.this;
                        v1 = v2;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Digit val$p2;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final FingerTree val$m2;

            
            {
                p2 = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                m2 = fingertree1;
                super();
            }
        }
, new F(p2, m, m1, mk, m2) {

            public FingerTree f(Three three1)
            {
                final V3 v1 = three1.values();
                return (FingerTree)p2.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node2(v1._1(), v1._2()), mk.node2(v1._3(), one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V3 val$v1;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        V2 v2 = two.values();
                        return Deep.append2(m, m1, mk.node3(v1), mk.node2(v2), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V3 val$v1;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three2)
                    {
                        return Deep.append2(m, m1, mk.node3(v1), mk.node3(three2.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V3 val$v1;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        return Deep.append3(m, m1, mk.node3(v1), mk.node2(four.values()._1(), four.values()._2()), mk.node2(four.values()._3(), four.values()._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V3 val$v1;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        v1 = v3;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Digit val$p2;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final FingerTree val$m2;

            
            {
                p2 = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                m2 = fingertree1;
                super();
            }
        }
, new F(p2, m, m1, mk, m2) {

            public FingerTree f(Four four1)
            {
                final V4 v1 = four1.values();
                return (FingerTree)p2.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node2(v1._4(), one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V4 val$v1;
                    final _cls14 this$0;

                    
                    {
                        this.this$0 = _cls14.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        V2 v2 = two.values();
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), v2._1(), v2._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V4 val$v1;
                    final _cls14 this$0;

                    
                    {
                        this.this$0 = _cls14.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node2(v1._4(), v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V4 val$v1;
                    final _cls14 this$0;

                    
                    {
                        this.this$0 = _cls14.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four2)
                    {
                        V4 v2 = four2.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V4 val$v1;
                    final _cls14 this$0;

                    
                    {
                        this.this$0 = _cls14.this;
                        v1 = v4;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Digit val$p2;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final FingerTree val$m2;

            
            {
                p2 = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                m2 = fingertree1;
                super();
            }
        }
);
    }

    private static FingerTree append1(Measured m, FingerTree xs, Node a, FingerTree ys)
    {
        return (FingerTree)xs.match(new F(ys, a) {

            public FingerTree f(Empty empty)
            {
                return ys.cons(a);
            }

            public volatile Object f(Object obj)
            {
                return f((Empty)obj);
            }

            final FingerTree val$ys;
            final Node val$a;

            
            {
                ys = fingertree;
                a = node;
                super();
            }
        }
, new F(ys, a) {

            public FingerTree f(Single single)
            {
                return ys.cons(a).cons(single.value());
            }

            public volatile Object f(Object obj)
            {
                return f((Single)obj);
            }

            final FingerTree val$ys;
            final Node val$a;

            
            {
                ys = fingertree;
                a = node;
                super();
            }
        }
, new F(ys, xs, a, m) {

            public FingerTree f(Deep deep1)
            {
                return (FingerTree)ys.match(new F() {

                    public FingerTree f(Empty empty)
                    {
                        return xs.snoc(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Empty)obj);
                    }

                    final _cls17 this$0;

                    
                    {
                        this.this$0 = _cls17.this;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Single single)
                    {
                        return xs.snoc(a).snoc(single.value());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Single)obj);
                    }

                    final _cls17 this$0;

                    
                    {
                        this.this$0 = _cls17.this;
                        super();
                    }
                }
, deep1. new F() {

                    public FingerTree f(Deep deep2)
                    {
                        Measured nm = m.nodeMeasured();
                        return new Deep(nm, m.sum(m.sum(deep1.v, nm.measure(a)), deep2.v), deep1.prefix, Deep.addDigits1(nm, deep1.middle, deep1.suffix, a, deep2.prefix, deep2.middle), deep2.suffix);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Deep)obj);
                    }

                    final Deep val$deep1;
                    final _cls17 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Deep)obj);
            }

            final FingerTree val$ys;
            final FingerTree val$xs;
            final Node val$a;
            final Measured val$m;

            
            {
                ys = fingertree;
                xs = fingertree1;
                a = node;
                m = measured;
                super();
            }
        }
);
    }

    private static FingerTree addDigits1(Measured m, FingerTree m1, Digit x, Node n, Digit y, FingerTree m2)
    {
        MakeTree mk = mkTree(m);
        return (FingerTree)x.match(new F(y, m, m1, mk, n, m2) {

            public FingerTree f(final One one1)
            {
                return (FingerTree)y.match(new F() {

                    public FingerTree f(One one2)
                    {
                        return Deep.append1(m, m1, mk.node3(one1.value(), n, one2.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final One val$one1;
                    final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
                        one1 = one;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append2(m, m1, mk.node2(one1.value(), n), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final One val$one1;
                    final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
                        one1 = one;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append2(m, m1, mk.node3(one1.value(), n, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final One val$one1;
                    final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
                        one1 = one;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append2(m, m1, mk.node3(one1.value(), n, v2._1()), mk.node3(v2._2(), v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final One val$one1;
                    final _cls18 this$0;

                    
                    {
                        this.this$0 = _cls18.this;
                        one1 = one;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Digit val$y;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n;
            final FingerTree val$m2;

            
            {
                y = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n = node;
                m2 = fingertree1;
                super();
            }
        }
, new F(y, m, m1, mk, n, m2) {

            public FingerTree f(Two two1)
            {
                final V2 v1 = two1.values();
                return (FingerTree)y.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node2(v1), mk.node2(n, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V2 val$v1;
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), n), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V2 val$v1;
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), n), mk.node3(three.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V2 val$v1;
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n), mk.node2(v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V2 val$v1;
                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        v1 = v2;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Digit val$y;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n;
            final FingerTree val$m2;

            
            {
                y = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n = node;
                m2 = fingertree1;
                super();
            }
        }
, new F(y, m, m1, mk, n, m2) {

            public FingerTree f(Three three)
            {
                final V3 v1 = three.values();
                return (FingerTree)y.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node3(v1), mk.node2(n, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V3 val$v1;
                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        V2 v2 = two.values();
                        return Deep.append2(m, m1, mk.node3(v1), mk.node3(n, v2._1(), v2._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V3 val$v1;
                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append3(m, m1, mk.node3(v1), mk.node2(n, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V3 val$v1;
                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(v1), mk.node3(n, v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V3 val$v1;
                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        v1 = v3;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Digit val$y;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n;
            final FingerTree val$m2;

            
            {
                y = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n = node;
                m2 = fingertree1;
                super();
            }
        }
, new F(y, m, m1, mk, n, m2) {

            public FingerTree f(Four four)
            {
                final V4 v1 = four.values();
                return (FingerTree)y.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V4 val$v1;
                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node2(v1._4(), n), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V4 val$v1;
                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V4 val$v1;
                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n, v2._1()), mk.node3(v2._2(), v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V4 val$v1;
                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
                        v1 = v4;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Digit val$y;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n;
            final FingerTree val$m2;

            
            {
                y = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n = node;
                m2 = fingertree1;
                super();
            }
        }
);
    }

    private static FingerTree append2(Measured m, FingerTree t1, Node n1, Node n2, FingerTree t2)
    {
        return (FingerTree)t1.match(new F(t2, n2, n1) {

            public FingerTree f(Empty empty)
            {
                return t2.cons(n2).cons(n1);
            }

            public volatile Object f(Object obj)
            {
                return f((Empty)obj);
            }

            final FingerTree val$t2;
            final Node val$n2;
            final Node val$n1;

            
            {
                t2 = fingertree;
                n2 = node;
                n1 = node1;
                super();
            }
        }
, new F(t2, n2, n1) {

            public FingerTree f(Single single)
            {
                return t2.cons(n2).cons(n1).cons(single.value());
            }

            public volatile Object f(Object obj)
            {
                return f((Single)obj);
            }

            final FingerTree val$t2;
            final Node val$n2;
            final Node val$n1;

            
            {
                t2 = fingertree;
                n2 = node;
                n1 = node1;
                super();
            }
        }
, new F(t2, n1, n2, m) {

            public FingerTree f(Deep deep)
            {
                return (FingerTree)t2.match(deep. new F() {

                    public FingerTree f(Empty empty)
                    {
                        return deep.snoc(n1).snoc(n2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Empty)obj);
                    }

                    final Deep val$deep;
                    final _cls24 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
, deep. new F() {

                    public FingerTree f(Single single)
                    {
                        return deep.snoc(n1).snoc(n2).snoc(single.value());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Single)obj);
                    }

                    final Deep val$deep;
                    final _cls24 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
, deep. new F() {

                    public FingerTree f(Deep deep2)
                    {
                        return new Deep(m.nodeMeasured(), m.sum(m.sum(m.sum(deep.measure(), n1.measure()), n2.measure()), deep2.measure()), deep.prefix, Deep.addDigits2(m.nodeMeasured(), deep.middle, deep.suffix, n1, n2, deep2.prefix, deep2.middle), deep2.suffix);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Deep)obj);
                    }

                    final Deep val$deep;
                    final _cls24 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Deep)obj);
            }

            final FingerTree val$t2;
            final Node val$n1;
            final Node val$n2;
            final Measured val$m;

            
            {
                t2 = fingertree;
                n1 = node;
                n2 = node1;
                m = measured;
                super();
            }
        }
);
    }

    private static FingerTree addDigits2(Measured m, FingerTree m1, Digit suffix, Node n1, Node n2, Digit prefix, FingerTree m2)
    {
        MakeTree mk = mkTree(m);
        return (FingerTree)suffix.match(new F(prefix, m, m1, mk, n1, n2, m2) {

            public FingerTree f(final One one)
            {
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one2)
                    {
                        return Deep.append2(m, m1, mk.node2(one.value(), n1), mk.node2(n2, one2.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final One val$one;
                    final _cls25 this$0;

                    
                    {
                        this.this$0 = _cls25.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append2(m, m1, mk.node3(one.value(), n1, n2), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final One val$one;
                    final _cls25 this$0;

                    
                    {
                        this.this$0 = _cls25.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        return Deep.append2(m, m1, mk.node3(one.value(), n1, n2), mk.node3(three.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final One val$one;
                    final _cls25 this$0;

                    
                    {
                        this.this$0 = _cls25.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(one.value(), n1, n2), mk.node2(v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final One val$one;
                    final _cls25 this$0;

                    
                    {
                        this.this$0 = _cls25.this;
                        one = one1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, m2) {

            public FingerTree f(Two two)
            {
                final V2 v1 = two.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node2(n2, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V2 val$v1;
                    final _cls26 this$0;

                    
                    {
                        this.this$0 = _cls26.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two2)
                    {
                        V2 v2 = two2.values();
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, v2._1(), v2._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V2 val$v1;
                    final _cls26 this$0;

                    
                    {
                        this.this$0 = _cls26.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node2(n2, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V2 val$v1;
                    final _cls26 this$0;

                    
                    {
                        this.this$0 = _cls26.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V2 val$v1;
                    final _cls26 this$0;

                    
                    {
                        this.this$0 = _cls26.this;
                        v1 = v2;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, m2) {

            public FingerTree f(Three three)
            {
                final V3 v1 = three.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node3(v1), mk.node3(n1, n2, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V3 val$v1;
                    final _cls27 this$0;

                    
                    {
                        this.this$0 = _cls27.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append3(m, m1, mk.node3(v1), mk.node2(n1, n2), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V3 val$v1;
                    final _cls27 this$0;

                    
                    {
                        this.this$0 = _cls27.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three2)
                    {
                        V3 v2 = three2.values();
                        return Deep.append3(m, m1, mk.node3(v1), mk.node3(n1, n2, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V3 val$v1;
                    final _cls27 this$0;

                    
                    {
                        this.this$0 = _cls27.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(v1), mk.node3(n1, n2, v2._1()), mk.node3(v2._2(), v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V3 val$v1;
                    final _cls27 this$0;

                    
                    {
                        this.this$0 = _cls27.this;
                        v1 = v3;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, m2) {

            public FingerTree f(Four four)
            {
                final V4 v1 = four.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node2(v1._4(), n1), mk.node2(n2, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V4 val$v1;
                    final _cls28 this$0;

                    
                    {
                        this.this$0 = _cls28.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V4 val$v1;
                    final _cls28 this$0;

                    
                    {
                        this.this$0 = _cls28.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node3(three.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V4 val$v1;
                    final _cls28 this$0;

                    
                    {
                        this.this$0 = _cls28.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four2)
                    {
                        V4 v2 = four2.values();
                        return Deep.append4(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node2(v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V4 val$v1;
                    final _cls28 this$0;

                    
                    {
                        this.this$0 = _cls28.this;
                        v1 = v4;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                m2 = fingertree1;
                super();
            }
        }
);
    }

    private static FingerTree append3(Measured m, FingerTree t1, Node n1, Node n2, Node n3, FingerTree t2)
    {
        Measured nm = m.nodeMeasured();
        return (FingerTree)t1.match(new F(t2, n3, n2, n1) {

            public FingerTree f(Empty empty)
            {
                return t2.cons(n3).cons(n2).cons(n1);
            }

            public volatile Object f(Object obj)
            {
                return f((Empty)obj);
            }

            final FingerTree val$t2;
            final Node val$n3;
            final Node val$n2;
            final Node val$n1;

            
            {
                t2 = fingertree;
                n3 = node;
                n2 = node1;
                n1 = node2;
                super();
            }
        }
, new F(t2, n3, n2, n1) {

            public FingerTree f(Single single)
            {
                return t2.cons(n3).cons(n2).cons(n1).cons(single.value());
            }

            public volatile Object f(Object obj)
            {
                return f((Single)obj);
            }

            final FingerTree val$t2;
            final Node val$n3;
            final Node val$n2;
            final Node val$n1;

            
            {
                t2 = fingertree;
                n3 = node;
                n2 = node1;
                n1 = node2;
                super();
            }
        }
, new F(t2, n1, n2, n3, nm) {

            public FingerTree f(Deep deep)
            {
                return (FingerTree)t2.match(deep. new F() {

                    public FingerTree f(Empty empty)
                    {
                        return deep.snoc(n1).snoc(n2).snoc(n3);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Empty)obj);
                    }

                    final Deep val$deep;
                    final _cls31 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
, deep. new F() {

                    public FingerTree f(Single single)
                    {
                        return deep.snoc(n1).snoc(n2).snoc(n3).snoc(single.value());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Single)obj);
                    }

                    final Deep val$deep;
                    final _cls31 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
, deep. new F() {

                    public FingerTree f(Deep deep2)
                    {
                        return new Deep(nm, nm.monoid().sumLeft(List.list(new Object[] {
                            deep.v, n1.measure(), n2.measure(), n3.measure(), deep2.v
                        })), deep.prefix, Deep.addDigits3(nm, deep.middle, deep.suffix, n1, n2, n3, deep2.prefix, deep2.middle), deep2.suffix);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Deep)obj);
                    }

                    final Deep val$deep;
                    final _cls31 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Deep)obj);
            }

            final FingerTree val$t2;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final Measured val$nm;

            
            {
                t2 = fingertree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                nm = measured;
                super();
            }
        }
);
    }

    private static FingerTree addDigits3(Measured m, FingerTree m1, Digit suffix, Node n1, Node n2, Node n3, Digit prefix, FingerTree m2)
    {
        MakeTree mk = mkTree(m);
        return (FingerTree)suffix.match(new F(prefix, m, m1, mk, n1, n2, n3, m2) {

            public FingerTree f(final One one)
            {
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one2)
                    {
                        return Deep.append2(m, m1, mk.node3(one.value(), n1, n2), mk.node2(n3, one2.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final One val$one;
                    final _cls32 this$0;

                    
                    {
                        this.this$0 = _cls32.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        V2 v2 = two.values();
                        return Deep.append2(m, m1, mk.node3(one.value(), n1, n2), mk.node3(n3, v2._1(), v2._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final One val$one;
                    final _cls32 this$0;

                    
                    {
                        this.this$0 = _cls32.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append3(m, m1, mk.node3(one.value(), n1, n2), mk.node2(n3, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final One val$one;
                    final _cls32 this$0;

                    
                    {
                        this.this$0 = _cls32.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(one.value(), n1, n2), mk.node3(n3, v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final One val$one;
                    final _cls32 this$0;

                    
                    {
                        this.this$0 = _cls32.this;
                        one = one1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, n3, m2) {

            public FingerTree f(Two two)
            {
                final V2 v1 = two.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append2(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, n3, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V2 val$v1;
                    final _cls33 this$0;

                    
                    {
                        this.this$0 = _cls33.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node2(n2, n3), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V2 val$v1;
                    final _cls33 this$0;

                    
                    {
                        this.this$0 = _cls33.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, n3, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V2 val$v1;
                    final _cls33 this$0;

                    
                    {
                        this.this$0 = _cls33.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, n3, v2._1()), mk.node3(v2._2(), v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V2 val$v1;
                    final _cls33 this$0;

                    
                    {
                        this.this$0 = _cls33.this;
                        v1 = v2;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, n3, m2) {

            public FingerTree f(final Three three)
            {
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append3(m, m1, mk.node3(three.values()), mk.node2(n1, n2), mk.node2(n3, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final Three val$three;
                    final _cls34 this$0;

                    
                    {
                        this.this$0 = _cls34.this;
                        three = three1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append3(m, m1, mk.node3(three.values()), mk.node3(n1, n2, n3), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final Three val$three;
                    final _cls34 this$0;

                    
                    {
                        this.this$0 = _cls34.this;
                        three = three1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three2)
                    {
                        return Deep.append3(m, m1, mk.node3(three.values()), mk.node3(n1, n2, n3), mk.node3(three2.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final Three val$three;
                    final _cls34 this$0;

                    
                    {
                        this.this$0 = _cls34.this;
                        three = three1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append4(m, m1, mk.node3(three.values()), mk.node3(n1, n2, n3), mk.node2(v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final Three val$three;
                    final _cls34 this$0;

                    
                    {
                        this.this$0 = _cls34.this;
                        three = three1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, n3, m2) {

            public FingerTree f(Four four)
            {
                final V4 v1 = four.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node2(n3, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V4 val$v1;
                    final _cls35 this$0;

                    
                    {
                        this.this$0 = _cls35.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        V2 v2 = two.values();
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node3(n3, v2._1(), v2._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V4 val$v1;
                    final _cls35 this$0;

                    
                    {
                        this.this$0 = _cls35.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append4(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node2(n3, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V4 val$v1;
                    final _cls35 this$0;

                    
                    {
                        this.this$0 = _cls35.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four2)
                    {
                        V4 v2 = four2.values();
                        return Deep.append4(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node3(n3, v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V4 val$v1;
                    final _cls35 this$0;

                    
                    {
                        this.this$0 = _cls35.this;
                        v1 = v4;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                m2 = fingertree1;
                super();
            }
        }
);
    }

    private static FingerTree append4(Measured m, FingerTree t1, Node n1, Node n2, Node n3, Node n4, FingerTree t2)
    {
        Measured nm = m.nodeMeasured();
        return (FingerTree)t1.match(new F(t2, n4, n3, n2, n1) {

            public FingerTree f(Empty empty)
            {
                return t2.cons(n4).cons(n3).cons(n2).cons(n1);
            }

            public volatile Object f(Object obj)
            {
                return f((Empty)obj);
            }

            final FingerTree val$t2;
            final Node val$n4;
            final Node val$n3;
            final Node val$n2;
            final Node val$n1;

            
            {
                t2 = fingertree;
                n4 = node;
                n3 = node1;
                n2 = node2;
                n1 = node3;
                super();
            }
        }
, new F(t2, n4, n3, n2, n1) {

            public FingerTree f(Single single)
            {
                return t2.cons(n4).cons(n3).cons(n2).cons(n1).cons(single.value());
            }

            public volatile Object f(Object obj)
            {
                return f((Single)obj);
            }

            final FingerTree val$t2;
            final Node val$n4;
            final Node val$n3;
            final Node val$n2;
            final Node val$n1;

            
            {
                t2 = fingertree;
                n4 = node;
                n3 = node1;
                n2 = node2;
                n1 = node3;
                super();
            }
        }
, new F(t2, t1, n1, n2, n3, n4, nm, m) {

            public FingerTree f(Deep deep)
            {
                return (FingerTree)t2.match(new F() {

                    public FingerTree f(Empty empty)
                    {
                        return t1.snoc(n1).snoc(n2).snoc(n3).snoc(n4);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Empty)obj);
                    }

                    final _cls38 this$0;

                    
                    {
                        this.this$0 = _cls38.this;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Single single)
                    {
                        return t1.snoc(n1).snoc(n2).snoc(n3).snoc(n4).snoc(single.value());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Single)obj);
                    }

                    final _cls38 this$0;

                    
                    {
                        this.this$0 = _cls38.this;
                        super();
                    }
                }
, deep. new F() {

                    public FingerTree f(Deep deep2)
                    {
                        return new Deep(nm, m.monoid().sumLeft(List.list(new Object[] {
                            deep.v, n1.measure(), n2.measure(), n3.measure(), n4.measure(), deep2.v
                        })), deep.prefix, Deep.addDigits4(nm, deep.middle, deep.suffix, n1, n2, n3, n4, deep2.prefix, deep2.middle), deep2.suffix);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Deep)obj);
                    }

                    final Deep val$deep;
                    final _cls38 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Deep)obj);
            }

            final FingerTree val$t2;
            final FingerTree val$t1;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final Node val$n4;
            final Measured val$nm;
            final Measured val$m;

            
            {
                t2 = fingertree;
                t1 = fingertree1;
                n1 = node;
                n2 = node1;
                n3 = node2;
                n4 = node3;
                nm = measured;
                m = measured1;
                super();
            }
        }
);
    }

    private static FingerTree addDigits4(Measured m, FingerTree m1, Digit suffix, Node n1, Node n2, Node n3, Node n4, Digit prefix, 
            FingerTree m2)
    {
        MakeTree mk = mkTree(m);
        return (FingerTree)suffix.match(new F(prefix, m, m1, mk, n1, n2, n3, n4, m2) {

            public FingerTree f(final One one)
            {
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one2)
                    {
                        return Deep.append2(m, m1, mk.node3(one.value(), n1, n2), mk.node3(n3, n4, one2.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final One val$one;
                    final _cls39 this$0;

                    
                    {
                        this.this$0 = _cls39.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append3(m, m1, mk.node3(one.value(), n1, n2), mk.node2(n3, n4), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final One val$one;
                    final _cls39 this$0;

                    
                    {
                        this.this$0 = _cls39.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append3(m, m1, mk.node3(one.value(), n1, n2), mk.node3(n3, n4, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final One val$one;
                    final _cls39 this$0;

                    
                    {
                        this.this$0 = _cls39.this;
                        one = one1;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append3(m, m1, mk.node3(one.value(), n1, n2), mk.node3(n3, n4, v2._1()), mk.node3(v2._2(), v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final One val$one;
                    final _cls39 this$0;

                    
                    {
                        this.this$0 = _cls39.this;
                        one = one1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((One)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final Node val$n4;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                n4 = node3;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, n3, n4, m2) {

            public FingerTree f(Two two)
            {
                final V2 v1 = two.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node2(n2, n3), mk.node2(n4, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V2 val$v1;
                    final _cls40 this$0;

                    
                    {
                        this.this$0 = _cls40.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two2)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, n3, n4), mk.node2(two2.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V2 val$v1;
                    final _cls40 this$0;

                    
                    {
                        this.this$0 = _cls40.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, n3, n4), mk.node3(three.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V2 val$v1;
                    final _cls40 this$0;

                    
                    {
                        this.this$0 = _cls40.this;
                        v1 = v2;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append4(m, m1, mk.node3(v1._1(), v1._2(), n1), mk.node3(n2, n3, n4), mk.node2(v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V2 val$v1;
                    final _cls40 this$0;

                    
                    {
                        this.this$0 = _cls40.this;
                        v1 = v2;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Two)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final Node val$n4;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                n4 = node3;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, n3, n4, m2) {

            public FingerTree f(Three three)
            {
                final V3 v1 = three.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append3(m, m1, mk.node3(v1), mk.node3(n1, n2, n3), mk.node2(n4, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V3 val$v1;
                    final _cls41 this$0;

                    
                    {
                        this.this$0 = _cls41.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        V2 v2 = two.values();
                        return Deep.append3(m, m1, mk.node3(v1), mk.node3(n1, n2, n3), mk.node3(n4, v2._1(), v2._2()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V3 val$v1;
                    final _cls41 this$0;

                    
                    {
                        this.this$0 = _cls41.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append4(m, m1, mk.node3(v1), mk.node3(n1, n2, n3), mk.node2(n4, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V3 val$v1;
                    final _cls41 this$0;

                    
                    {
                        this.this$0 = _cls41.this;
                        v1 = v3;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append4(m, m1, mk.node3(v1), mk.node3(n1, n2, n3), mk.node3(n4, v2._1(), v2._2()), mk.node2(v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V3 val$v1;
                    final _cls41 this$0;

                    
                    {
                        this.this$0 = _cls41.this;
                        v1 = v3;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Three)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final Node val$n4;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                n4 = node3;
                m2 = fingertree1;
                super();
            }
        }
, new F(prefix, m, m1, mk, n1, n2, n3, n4, m2) {

            public FingerTree f(Four four)
            {
                final V4 v1 = four.values();
                return (FingerTree)prefix.match(new F() {

                    public FingerTree f(One one)
                    {
                        return Deep.append3(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node3(n3, n4, one.value()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((One)obj);
                    }

                    final V4 val$v1;
                    final _cls42 this$0;

                    
                    {
                        this.this$0 = _cls42.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Two two)
                    {
                        return Deep.append4(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node2(n3, n4), mk.node2(two.values()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Two)obj);
                    }

                    final V4 val$v1;
                    final _cls42 this$0;

                    
                    {
                        this.this$0 = _cls42.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Three three)
                    {
                        V3 v2 = three.values();
                        return Deep.append4(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node3(n3, n4, v2._1()), mk.node2(v2._2(), v2._3()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Three)obj);
                    }

                    final V4 val$v1;
                    final _cls42 this$0;

                    
                    {
                        this.this$0 = _cls42.this;
                        v1 = v4;
                        super();
                    }
                }
, new F() {

                    public FingerTree f(Four four)
                    {
                        V4 v2 = four.values();
                        return Deep.append4(m, m1, mk.node3(v1._1(), v1._2(), v1._3()), mk.node3(v1._4(), n1, n2), mk.node3(n3, n4, v2._1()), mk.node3(v2._2(), v2._3(), v2._4()), m2);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Four)obj);
                    }

                    final V4 val$v1;
                    final _cls42 this$0;

                    
                    {
                        this.this$0 = _cls42.this;
                        v1 = v4;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((Four)obj);
            }

            final Digit val$prefix;
            final Measured val$m;
            final FingerTree val$m1;
            final MakeTree val$mk;
            final Node val$n1;
            final Node val$n2;
            final Node val$n3;
            final Node val$n4;
            final FingerTree val$m2;

            
            {
                prefix = digit;
                m = measured;
                m1 = fingertree;
                mk = maketree;
                n1 = node;
                n2 = node1;
                n3 = node2;
                n4 = node3;
                m2 = fingertree1;
                super();
            }
        }
);
    }

    private final Object v;
    private final Digit prefix;
    private final FingerTree middle;
    private final Digit suffix;













}
