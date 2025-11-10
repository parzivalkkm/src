// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMap.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            AbstractMap, IntMap$, IntMapEntryIterator, IntMapKeyIterator, 
//            IntMapValueIterator, IntMapUtils$, MapLike, Map, 
//            List

public abstract class IntMap extends AbstractMap
{
    public static class Nil. extends IntMap
        implements Product, Serializable
    {

        public boolean equals(Object that)
        {
            boolean flag;
            if(that == this)
                flag = true;
            else
            if(that instanceof IntMap)
                flag = false;
            else
                flag = scala.collection.GenMapLike.class.equals(this, that);
            return flag;
        }

        public String productPrefix()
        {
            return "Nil";
        }

        public int productArity()
        {
            return 0;
        }

        public Object productElement(int x$1)
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final Nil. MODULE$ = this;

        static 
        {
            new Nil.();
        }

        public Nil.()
        {
            scala.Product.class.$init$(this);
        }
    }

    public static class Bin extends IntMap
        implements Product, Serializable
    {

        public int prefix()
        {
            return prefix;
        }

        public int mask()
        {
            return mask;
        }

        public IntMap left()
        {
            return left;
        }

        public IntMap right()
        {
            return right;
        }

        public IntMap bin(IntMap left, IntMap right)
        {
            return left() != left || right() != right ? new Bin(prefix(), mask(), left, right) : this;
        }

        public Bin copy(int prefix, int mask, IntMap left, IntMap right)
        {
            return new Bin(prefix, mask, left, right);
        }

        public int copy$default$1()
        {
            return prefix();
        }

        public int copy$default$2()
        {
            return mask();
        }

        public IntMap copy$default$3()
        {
            return left();
        }

        public IntMap copy$default$4()
        {
            return right();
        }

        public String productPrefix()
        {
            return "Bin";
        }

        public int productArity()
        {
            return 4;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 3: default 32
        //                       0 71
        //                       1 61
        //                       2 54
        //                       3 47;
               goto _L1 _L2 _L3 _L4 _L5
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L5:
            right();
              goto _L6
_L4:
            left();
              goto _L6
_L3:
            BoxesRunTime.boxToInteger(mask());
              goto _L6
_L2:
            BoxesRunTime.boxToInteger(prefix());
_L6:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        private final int prefix;
        private final int mask;
        private final IntMap left;
        private final IntMap right;

        public Bin(int prefix, int mask, IntMap left, IntMap right)
        {
            this.prefix = prefix;
            this.mask = mask;
            this.left = left;
            this.right = right;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public static class Tip extends IntMap
        implements Product, Serializable
    {

        public int key()
        {
            return key;
        }

        public Object value()
        {
            return value;
        }

        public Tip withValue(Object s)
        {
            return s != value() ? new Tip(key(), s) : this;
        }

        public Tip copy(int key, Object value)
        {
            return new Tip(key, value);
        }

        public int copy$default$1()
        {
            return key();
        }

        public Object copy$default$2()
        {
            return value();
        }

        public String productPrefix()
        {
            return "Tip";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            value();
              goto _L4
_L2:
            BoxesRunTime.boxToInteger(key());
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        private final int key;
        private final Object value;

        public Tip(int key, Object value)
        {
            this.key = key;
            this.value = value;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public static class Tip.
        implements Serializable
    {

        public final String toString()
        {
            return "Tip";
        }

        public Tip apply(int key, Object value)
        {
            return new Tip(key, value);
        }

        public Option unapply(Tip x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(BoxesRunTime.boxToInteger(x$0.key()), x$0.value())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final Tip. MODULE$ = this;

        static 
        {
            new Tip.();
        }

        public Tip.()
        {
        }
    }

    public static class Bin.
        implements Serializable
    {

        public final String toString()
        {
            return "Bin";
        }

        public Bin apply(int prefix, int mask, IntMap left, IntMap right)
        {
            return new Bin(prefix, mask, left, right);
        }

        public Option unapply(Bin x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple4(BoxesRunTime.boxToInteger(x$0.prefix()), BoxesRunTime.boxToInteger(x$0.mask()), x$0.left(), x$0.right())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final Bin. MODULE$ = this;

        static 
        {
            new Bin.();
        }

        public Bin.()
        {
        }
    }


    public static IntMap singleton(int i, Object obj)
    {
        return IntMap$.MODULE$.singleton(i, obj);
    }

    public static CanBuildFrom canBuildFrom()
    {
        return IntMap$.MODULE$.canBuildFrom();
    }

    public IntMap empty()
    {
        return Nil..MODULE.;
    }

    public List toList()
    {
        ListBuffer buffer = new ListBuffer();
        foreach(new Serializable(buffer) {

            public final ListBuffer apply(Tuple2 x$1)
            {
                return buffer$1.$plus$eq(x$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple2)v1);
            }

            public static final long serialVersionUID = 0L;
            private final ListBuffer buffer$1;

            public 
            {
                this.buffer$1 = buffer$1;
                super();
            }
        }
);
        return buffer.toList();
    }

    public Iterator iterator()
    {
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_32;
        break MISSING_BLOCK_LABEL_22;
        this;
        equals();
        JVM INSTR ifeq 32;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_32;
        Object obj;
        obj = Iterator$.MODULE$.empty();
        break MISSING_BLOCK_LABEL_41;
        obj = new IntMapEntryIterator(this);
        return ((Iterator) (obj));
    }

    public final void foreach(Function1 f)
    {
        Bin bin;
        for(; this instanceof Bin; this = bin.right())
        {
            bin = (Bin)this;
            bin.left().foreach(f);
        }

        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            f.apply(new Tuple2(BoxesRunTime.boxToInteger(tip.key()), tip.value()));
            break MISSING_BLOCK_LABEL_90;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_83;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_91;
        break MISSING_BLOCK_LABEL_90;
        this;
        equals();
        JVM INSTR ifeq 91;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_90;
_L2:
        break MISSING_BLOCK_LABEL_91;
        return;
        throw new MatchError(this);
    }

    public Iterator keysIterator()
    {
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_32;
        break MISSING_BLOCK_LABEL_22;
        this;
        equals();
        JVM INSTR ifeq 32;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_32;
        Object obj;
        obj = Iterator$.MODULE$.empty();
        break MISSING_BLOCK_LABEL_41;
        obj = new IntMapKeyIterator(this);
        return ((Iterator) (obj));
    }

    public final void foreachKey(Function1 f)
    {
        Bin bin;
        for(; this instanceof Bin; this = bin.right())
        {
            bin = (Bin)this;
            bin.left().foreachKey(f);
        }

        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            f.apply$mcVI$sp(tip.key());
            break MISSING_BLOCK_LABEL_75;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_68;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_76;
        break MISSING_BLOCK_LABEL_75;
        this;
        equals();
        JVM INSTR ifeq 76;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_75;
_L2:
        break MISSING_BLOCK_LABEL_76;
        return;
        throw new MatchError(this);
    }

    public Iterator valuesIterator()
    {
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_32;
        break MISSING_BLOCK_LABEL_22;
        this;
        equals();
        JVM INSTR ifeq 32;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_32;
        Object obj;
        obj = Iterator$.MODULE$.empty();
        break MISSING_BLOCK_LABEL_41;
        obj = new IntMapValueIterator(this);
        return ((Iterator) (obj));
    }

    public final void foreachValue(Function1 f)
    {
        Bin bin;
        for(; this instanceof Bin; this = bin.right())
        {
            bin = (Bin)this;
            bin.left().foreachValue(f);
        }

        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            f.apply(tip.value());
            break MISSING_BLOCK_LABEL_76;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_69;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_77;
        break MISSING_BLOCK_LABEL_76;
        this;
        equals();
        JVM INSTR ifeq 77;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_76;
_L2:
        break MISSING_BLOCK_LABEL_77;
        return;
        throw new MatchError(this);
    }

    public String stringPrefix()
    {
        return "IntMap";
    }

    public boolean isEmpty()
    {
        this;
        Nil. 1 = Nil..MODULE.;
        if(this != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(1 == null) goto _L4; else goto _L3
_L2:
        1;
        equals();
        JVM INSTR ifeq 28;
           goto _L4 _L3
_L4:
        true;
          goto _L5
_L3:
        false;
_L5:
        return;
    }

    public IntMap filter(Function1 f)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            Tuple2 tuple2_1 = new Tuple2(bin.left().filter(f), bin.right().filter(f));
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                IntMap newleft = (IntMap)tuple2._1();
                IntMap newright = (IntMap)tuple2._2();
                obj = bin.left() != newleft || bin.right() != newright ? ((Object) (IntMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), newleft, newright))) : ((Object) (this));
            } else
            {
                throw new MatchError(tuple2_1);
            }
            break MISSING_BLOCK_LABEL_217;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = BoxesRunTime.unboxToBoolean(f.apply(new Tuple2(BoxesRunTime.boxToInteger(tip.key()), tip.value()))) ? ((Object) (this)) : ((Object) (Nil..MODULE.));
            break MISSING_BLOCK_LABEL_217;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_205;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_220;
        break MISSING_BLOCK_LABEL_212;
        this;
        equals();
        JVM INSTR ifeq 220;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_212;
_L2:
        break MISSING_BLOCK_LABEL_220;
        obj = Nil..MODULE.;
        return ((IntMap) (obj));
        throw new MatchError(this);
    }

    public IntMap transform(Function2 f)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            obj = bin.bin(bin.left().transform(f), bin.right().transform(f));
            break MISSING_BLOCK_LABEL_102;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = tip.withValue(f.apply(BoxesRunTime.boxToInteger(tip.key()), tip.value()));
            break MISSING_BLOCK_LABEL_102;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_90;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_105;
        break MISSING_BLOCK_LABEL_97;
        this;
        equals();
        JVM INSTR ifeq 105;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_97;
_L2:
        break MISSING_BLOCK_LABEL_105;
        obj = Nil..MODULE.;
        return ((IntMap) (obj));
        throw new MatchError(this);
    }

    public final int size()
    {
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_27;
        break MISSING_BLOCK_LABEL_22;
        this;
        equals();
        JVM INSTR ifeq 27;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_27;
        int i;
        i = 0;
        break MISSING_BLOCK_LABEL_67;
        if(this instanceof Tip)
        {
            i = 1;
        } else
        {
            if(!(this instanceof Bin))
                break MISSING_BLOCK_LABEL_69;
            Bin bin = (Bin)this;
            i = bin.left().size() + bin.right().size();
        }
        return i;
        throw new MatchError(this);
    }

    public final Option get(int key)
    {
        Object obj;
        while(this instanceof Bin) 
        {
            Bin bin = (Bin)this;
            if(IntMapUtils$.MODULE$.zero(key, bin.mask()))
                this = bin.left();
            else
                this = bin.right();
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (None$.MODULE$)) : ((Object) (new Some(tip.value())));
            break MISSING_BLOCK_LABEL_113;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_101;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_116;
        break MISSING_BLOCK_LABEL_108;
        this;
        equals();
        JVM INSTR ifeq 116;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_108;
_L2:
        break MISSING_BLOCK_LABEL_116;
        obj = None$.MODULE$;
        return ((Option) (obj));
        throw new MatchError(this);
    }

    public final Object getOrElse(int key, Function0 default)
    {
_L4:
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_33;
        break MISSING_BLOCK_LABEL_22;
        this;
        equals();
        JVM INSTR ifeq 33;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_33;
        Object obj;
        obj = default.apply();
        break MISSING_BLOCK_LABEL_68;
        if(!(this instanceof Tip))
            break MISSING_BLOCK_LABEL_71;
        Tip tip = (Tip)this;
        obj = key != tip.key() ? default.apply() : tip.value();
        return obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            if(IntMapUtils$.MODULE$.zero(key, bin.mask()))
                this = bin.left();
            else
                this = bin.right();
        } else
        {
            throw new MatchError(this);
        }
        if(true) goto _L4; else goto _L3
_L3:
    }

    public final Object apply(int key)
    {
        while(this instanceof Bin) 
        {
            Bin bin = (Bin)this;
            if(IntMapUtils$.MODULE$.zero(key, bin.mask()))
                this = bin.left();
            else
                this = bin.right();
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            if(key == tip.key())
            {
                Object obj = tip.value();
                return obj;
            } else
            {
                throw package$.MODULE$.error("Key not found");
            }
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_97;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_113;
        break MISSING_BLOCK_LABEL_104;
        this;
        equals();
        JVM INSTR ifeq 113;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_104;
_L2:
        break MISSING_BLOCK_LABEL_113;
        throw package$.MODULE$.error("key not found");
        throw new MatchError(this);
    }

    public IntMap $plus(Tuple2 kv)
    {
        return updated(kv._1$mcI$sp(), kv._2());
    }

    public IntMap updated(int key, Object value)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            obj = IntMapUtils$.MODULE$.hasMatch(key, bin.prefix(), bin.mask()) ? ((Object) (IntMapUtils$.MODULE$.zero(key, bin.mask()) ? ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().updated(key, value), bin.right()))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left(), bin.right().updated(key, value)))))) : ((Object) (IntMapUtils$.MODULE$.join(key, new Tip(key, value), bin.prefix(), this)));
            break MISSING_BLOCK_LABEL_230;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (IntMapUtils$.MODULE$.join(key, new Tip(key, value), tip.key(), this))) : ((Object) (new Tip(key, value)));
            break MISSING_BLOCK_LABEL_230;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_212;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_233;
        break MISSING_BLOCK_LABEL_219;
        this;
        equals();
        JVM INSTR ifeq 233;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_219;
_L2:
        break MISSING_BLOCK_LABEL_233;
        obj = new Tip(key, value);
        return ((IntMap) (obj));
        throw new MatchError(this);
    }

    public IntMap updateWith(int key, Object value, Function2 f)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            obj = IntMapUtils$.MODULE$.hasMatch(key, bin.prefix(), bin.mask()) ? ((Object) (IntMapUtils$.MODULE$.zero(key, bin.mask()) ? ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().updateWith(key, value, f), bin.right()))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left(), bin.right().updateWith(key, value, f)))))) : ((Object) (IntMapUtils$.MODULE$.join(key, new Tip(key, value), bin.prefix(), this)));
            break MISSING_BLOCK_LABEL_256;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (IntMapUtils$.MODULE$.join(key, new Tip(key, value), tip.key(), this))) : ((Object) (new Tip(key, f.apply(tip.value(), value))));
            break MISSING_BLOCK_LABEL_256;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_238;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_259;
        break MISSING_BLOCK_LABEL_245;
        this;
        equals();
        JVM INSTR ifeq 259;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_245;
_L2:
        break MISSING_BLOCK_LABEL_259;
        obj = new Tip(key, value);
        return ((IntMap) (obj));
        throw new MatchError(this);
    }

    public IntMap $minus(int key)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            obj = IntMapUtils$.MODULE$.hasMatch(key, bin.prefix(), bin.mask()) ? ((Object) (IntMapUtils$.MODULE$.zero(key, bin.mask()) ? ((Object) (IntMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), bin.left().$minus(key), bin.right()))) : ((Object) (IntMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), bin.left(), bin.right().$minus(key)))))) : ((Object) (this));
            break MISSING_BLOCK_LABEL_171;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (this)) : ((Object) (Nil..MODULE.));
            break MISSING_BLOCK_LABEL_171;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_159;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_174;
        break MISSING_BLOCK_LABEL_166;
        this;
        equals();
        JVM INSTR ifeq 174;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_166;
_L2:
        break MISSING_BLOCK_LABEL_174;
        obj = Nil..MODULE.;
        return ((IntMap) (obj));
        throw new MatchError(this);
    }

    public IntMap modifyOrRemove(Function2 f)
    {
        Tip tip;
        Option option;
        Object obj1;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            IntMap newleft = bin.left().modifyOrRemove(f);
            IntMap newright = bin.right().modifyOrRemove(f);
            obj1 = bin.left() != newleft || bin.right() != newright ? ((Object) (IntMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), newleft, newright))) : ((Object) (this));
            break MISSING_BLOCK_LABEL_238;
        }
        if(!(this instanceof Tip))
            break MISSING_BLOCK_LABEL_211;
        tip = (Tip)this;
        option = (Option)f.apply(BoxesRunTime.boxToInteger(tip.key()), tip.value());
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_127;
        JVM INSTR pop ;
        if(option != null)
            break MISSING_BLOCK_LABEL_143;
        break MISSING_BLOCK_LABEL_135;
        option;
        equals();
        JVM INSTR ifeq 143;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_135;
_L2:
        break MISSING_BLOCK_LABEL_143;
        Object obj;
        obj = Nil..MODULE.;
        break MISSING_BLOCK_LABEL_194;
        if(!(option instanceof Some))
            break MISSING_BLOCK_LABEL_201;
        Some some = (Some)option;
        obj = tip.value() != some.x() ? ((Object) (new Tip(tip.key(), some.x()))) : ((Object) (this));
        obj1 = obj;
        break MISSING_BLOCK_LABEL_238;
        throw new MatchError(option);
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_226;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_241;
        break MISSING_BLOCK_LABEL_233;
        this;
        equals();
        JVM INSTR ifeq 241;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_233;
_L4:
        break MISSING_BLOCK_LABEL_241;
        obj1 = Nil..MODULE.;
        return ((IntMap) (obj1));
        throw new MatchError(this);
    }

    public IntMap unionWith(IntMap that, Function3 f)
    {
        Tuple2 tuple2;
        Object obj;
        tuple2 = new Tuple2(this, that);
        if(tuple2 != null && (tuple2._1() instanceof Bin))
        {
            Bin bin = (Bin)tuple2._1();
            if(tuple2._2() instanceof Bin)
            {
                Bin bin1 = (Bin)tuple2._2();
                obj = IntMapUtils$.MODULE$.shorter(bin.mask(), bin1.mask()) ? IntMapUtils$.MODULE$.hasMatch(bin1.prefix(), bin.prefix(), bin.mask()) ? ((Object) (IntMapUtils$.MODULE$.zero(bin1.prefix(), bin.mask()) ? ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().unionWith(((IntMap) (bin1)), f), bin.right()))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left(), bin.right().unionWith(((IntMap) (bin1)), f)))))) : ((Object) (IntMapUtils$.MODULE$.join(bin.prefix(), this, bin1.prefix(), bin1))) : IntMapUtils$.MODULE$.shorter(bin1.mask(), bin.mask()) ? IntMapUtils$.MODULE$.hasMatch(bin.prefix(), bin1.prefix(), bin1.mask()) ? ((Object) (IntMapUtils$.MODULE$.zero(bin.prefix(), bin1.mask()) ? ((Object) (new Bin(bin1.prefix(), bin1.mask(), unionWith(bin1.left(), f), bin1.right()))) : ((Object) (new Bin(bin1.prefix(), bin1.mask(), bin1.left(), unionWith(bin1.right(), f)))))) : ((Object) (IntMapUtils$.MODULE$.join(bin.prefix(), this, bin1.prefix(), bin1))) : bin.prefix() != bin1.prefix() ? ((Object) (IntMapUtils$.MODULE$.join(bin.prefix(), this, bin1.prefix(), bin1))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().unionWith(bin1.left(), f), bin.right().unionWith(bin1.right(), f))));
                break MISSING_BLOCK_LABEL_666;
            }
        }
        if(tuple2 != null && (tuple2._1() instanceof Tip))
        {
            Tip tip = (Tip)tuple2._1();
            obj = ((IntMap)tuple2._2()).updateWith(tip.key(), tip.value(), new Serializable(f, tip) {

                public final Object apply(Object x, Object y)
                {
                    return f$1.apply(BoxesRunTime.boxToInteger(x6$1.key()), y, x);
                }

                public static final long serialVersionUID = 0L;
                private final Function3 f$1;
                private final Tip x6$1;

            public 
            {
                this.f$1 = f$1;
                this.x6$1 = x6$1;
                super();
            }
            }
);
            break MISSING_BLOCK_LABEL_666;
        }
        if(tuple2 != null && (tuple2._2() instanceof Tip))
        {
            Tip tip1 = (Tip)tuple2._2();
            obj = ((IntMap)tuple2._1()).updateWith(tip1.key(), tip1.value(), new Serializable(f, tip1) {

                public final Object apply(Object x, Object y)
                {
                    return f$1.apply(BoxesRunTime.boxToInteger(x8$1.key()), x, y);
                }

                public static final long serialVersionUID = 0L;
                private final Function3 f$1;
                private final Tip x8$1;

            public 
            {
                this.f$1 = f$1;
                this.x8$1 = x8$1;
                super();
            }
            }
);
            break MISSING_BLOCK_LABEL_666;
        }
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_623;
        Nil..MODULE.;
        Object obj1;
        obj1 = tuple2._1();
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_603;
        JVM INSTR pop ;
        if(obj1 != null)
            break MISSING_BLOCK_LABEL_623;
        break MISSING_BLOCK_LABEL_611;
        obj1;
        equals();
        JVM INSTR ifeq 623;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_611;
_L2:
        break MISSING_BLOCK_LABEL_623;
        obj = (IntMap)tuple2._2();
        break MISSING_BLOCK_LABEL_666;
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_669;
        Nil..MODULE.;
        Object obj2;
        obj2 = tuple2._2();
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_649;
        JVM INSTR pop ;
        if(obj2 != null)
            break MISSING_BLOCK_LABEL_669;
        break MISSING_BLOCK_LABEL_657;
        obj2;
        equals();
        JVM INSTR ifeq 669;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_657;
_L4:
        break MISSING_BLOCK_LABEL_669;
        obj = (IntMap)tuple2._1();
        return ((IntMap) (obj));
        throw new MatchError(tuple2);
    }

    public IntMap intersectionWith(IntMap that, Function3 f)
    {
        Tip tip;
        Option option;
        Object obj2;
        Tuple2 tuple2;
        tuple2 = new Tuple2(this, that);
        if(tuple2 != null && (tuple2._1() instanceof Bin))
        {
            Bin bin = (Bin)tuple2._1();
            if(tuple2._2() instanceof Bin)
            {
                Bin bin1 = (Bin)tuple2._2();
                obj2 = IntMapUtils$.MODULE$.shorter(bin.mask(), bin1.mask()) ? IntMapUtils$.MODULE$.hasMatch(bin1.prefix(), bin.prefix(), bin.mask()) ? ((Object) (IntMapUtils$.MODULE$.zero(bin1.prefix(), bin.mask()) ? ((Object) (bin.left().intersectionWith(((IntMap) (bin1)), f))) : ((Object) (bin.right().intersectionWith(((IntMap) (bin1)), f))))) : ((Object) (Nil..MODULE.)) : bin.mask() != bin1.mask() ? IntMapUtils$.MODULE$.hasMatch(bin.prefix(), bin1.prefix(), bin1.mask()) ? ((Object) (IntMapUtils$.MODULE$.zero(bin.prefix(), bin1.mask()) ? ((Object) (intersectionWith(bin1.left(), f))) : ((Object) (intersectionWith(bin1.right(), f))))) : ((Object) (Nil..MODULE.)) : ((Object) (IntMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), bin.left().intersectionWith(bin1.left(), f), bin.right().intersectionWith(bin1.right(), f))));
                break MISSING_BLOCK_LABEL_582;
            }
        }
        if(tuple2 == null || !(tuple2._1() instanceof Tip))
            break MISSING_BLOCK_LABEL_433;
        tip = (Tip)tuple2._1();
        option = ((IntMap)tuple2._2()).get(tip.key());
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_347;
        JVM INSTR pop ;
        if(option != null)
            break MISSING_BLOCK_LABEL_363;
        break MISSING_BLOCK_LABEL_355;
        option;
        equals();
        JVM INSTR ifeq 363;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_355;
_L2:
        break MISSING_BLOCK_LABEL_363;
        Object obj;
        obj = Nil..MODULE.;
        break MISSING_BLOCK_LABEL_416;
        if(!(option instanceof Some))
            break MISSING_BLOCK_LABEL_423;
        Some some = (Some)option;
        obj = new Tip(tip.key(), f.apply(BoxesRunTime.boxToInteger(tip.key()), tip.value(), some.x()));
        obj2 = obj;
        break MISSING_BLOCK_LABEL_582;
        throw new MatchError(option);
        Tip tip1;
        Option option1;
        if(tuple2 == null || !(tuple2._2() instanceof Tip))
            break MISSING_BLOCK_LABEL_572;
        tip1 = (Tip)tuple2._2();
        option1 = get(tip1.key());
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_486;
        JVM INSTR pop ;
        if(option1 != null)
            break MISSING_BLOCK_LABEL_502;
        break MISSING_BLOCK_LABEL_494;
        option1;
        equals();
        JVM INSTR ifeq 502;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_494;
_L4:
        break MISSING_BLOCK_LABEL_502;
        Object obj1;
        obj1 = Nil..MODULE.;
        break MISSING_BLOCK_LABEL_555;
        if(!(option1 instanceof Some))
            break MISSING_BLOCK_LABEL_562;
        Some some1 = (Some)option1;
        obj1 = new Tip(tip1.key(), f.apply(BoxesRunTime.boxToInteger(tip1.key()), some1.x(), tip1.value()));
        obj2 = obj1;
        break MISSING_BLOCK_LABEL_582;
        throw new MatchError(option1);
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_585;
        obj2 = Nil..MODULE.;
        return ((IntMap) (obj2));
        throw new MatchError(tuple2);
    }

    public IntMap intersection(IntMap that)
    {
        return intersectionWith(that, new Serializable() {

            public final Object apply(int key, Object value, Object value2)
            {
                return value;
            }

            public final volatile Object apply(Object v1, Object v2, Object v3)
            {
                return apply(BoxesRunTime.unboxToInt(v1), v2, v3);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public IntMap $plus$plus(IntMap that)
    {
        return unionWith(that, new Serializable() {

            public final Object apply(int key, Object x, Object y)
            {
                return y;
            }

            public final volatile Object apply(Object v1, Object v2, Object v3)
            {
                return apply(BoxesRunTime.unboxToInt(v1), v2, v3);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public final int firstKey()
    {
        Bin bin;
        for(; this instanceof Bin; this = bin.left())
            bin = (Bin)this;

        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            return tip.key();
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_52;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_69;
        break MISSING_BLOCK_LABEL_59;
        this;
        equals();
        JVM INSTR ifeq 69;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_59;
_L2:
        break MISSING_BLOCK_LABEL_69;
        throw package$.MODULE$.error("Empty set");
        throw new MatchError(this);
    }

    public final int lastKey()
    {
        Bin bin;
        for(; this instanceof Bin; this = bin.right())
            bin = (Bin)this;

        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            return tip.key();
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_52;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_69;
        break MISSING_BLOCK_LABEL_59;
        this;
        equals();
        JVM INSTR ifeq 69;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_59;
_L2:
        break MISSING_BLOCK_LABEL_69;
        throw package$.MODULE$.error("Empty set");
        throw new MatchError(this);
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Subtractable repr()
    {
        return (Subtractable)repr();
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Object filterNot(Function1 p)
    {
        return filterNot(p);
    }

    public volatile GenIterable values()
    {
        return values();
    }

    public volatile GenIterable keys()
    {
        return keys();
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile Map mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile Map seq()
    {
        return seq();
    }

    public volatile Object $minus(Object key)
    {
        return $minus(BoxesRunTime.unboxToInt(key));
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(BoxesRunTime.unboxToInt(elem));
    }

    public volatile Map $minus(Object key)
    {
        return $minus(BoxesRunTime.unboxToInt(key));
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(BoxesRunTime.unboxToInt(key), value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(BoxesRunTime.unboxToInt(key), value);
    }

    public volatile scala.collection.immutable.Map updated(Object key, Object value)
    {
        return updated(BoxesRunTime.unboxToInt(key), value);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile scala.collection.immutable.Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public final volatile Object apply(Object key)
    {
        return apply(BoxesRunTime.unboxToInt(key));
    }

    public final volatile Object getOrElse(Object key, Function0 default)
    {
        return getOrElse(BoxesRunTime.unboxToInt(key), default);
    }

    public final volatile Option get(Object key)
    {
        return get(BoxesRunTime.unboxToInt(key));
    }

    public volatile Object filter(Function1 p)
    {
        return filter(p);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.immutable.Map empty()
    {
        return empty();
    }

    public IntMap()
    {
    }

    // Unreferenced inner class scala/collection/immutable/IntMap$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements CanBuildFrom
    {

        public Builder apply(IntMap from)
        {
            return apply();
        }

        public Builder apply()
        {
            return new MapBuilder(IntMap$.MODULE$.empty());
        }

        public volatile Builder apply(Object from)
        {
            return apply((IntMap)from);
        }

    }


    // Unreferenced inner class scala/collection/immutable/IntMap$$anonfun$apply$1

/* anonymous class */
    public static class .anonfun.apply._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final IntMap apply(IntMap x, Tuple2 y)
        {
            return x.updated(y._1$mcI$sp(), y._2());
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((IntMap)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
