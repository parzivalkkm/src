// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            AbstractMap, LongMap$, LongMapEntryIterator, LongMapKeyIterator, 
//            LongMapValueIterator, LongMapUtils$, MapLike, Map, 
//            List

public abstract class LongMap extends AbstractMap
{
    public static class Nil. extends LongMap
        implements Product, Serializable
    {

        public boolean equals(Object that)
        {
            boolean flag;
            if((that instanceof Object) && this == that)
                flag = true;
            else
            if(that instanceof LongMap)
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

    public static class Bin extends LongMap
        implements Product, Serializable
    {

        public long prefix()
        {
            return prefix;
        }

        public long mask()
        {
            return mask;
        }

        public LongMap left()
        {
            return left;
        }

        public LongMap right()
        {
            return right;
        }

        public LongMap bin(LongMap left, LongMap right)
        {
            return left() != left || right() != right ? new Bin(prefix(), mask(), left, right) : this;
        }

        public Bin copy(long prefix, long mask, LongMap left, LongMap right)
        {
            return new Bin(prefix, mask, left, right);
        }

        public long copy$default$1()
        {
            return prefix();
        }

        public long copy$default$2()
        {
            return mask();
        }

        public LongMap copy$default$3()
        {
            return left();
        }

        public LongMap copy$default$4()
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
            BoxesRunTime.boxToLong(mask());
              goto _L6
_L2:
            BoxesRunTime.boxToLong(prefix());
_L6:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        private final long prefix;
        private final long mask;
        private final LongMap left;
        private final LongMap right;

        public Bin(long prefix, long mask, LongMap left, LongMap right)
        {
            this.prefix = prefix;
            this.mask = mask;
            this.left = left;
            this.right = right;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public static class Tip extends LongMap
        implements Product, Serializable
    {

        public long key()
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

        public Tip copy(long key, Object value)
        {
            return new Tip(key, value);
        }

        public long copy$default$1()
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
            BoxesRunTime.boxToLong(key());
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        private final long key;
        private final Object value;

        public Tip(long key, Object value)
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

        public Tip apply(long key, Object value)
        {
            return new Tip(key, value);
        }

        public Option unapply(Tip x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(BoxesRunTime.boxToLong(x$0.key()), x$0.value())) : None$.MODULE$));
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

        public Bin apply(long prefix, long mask, LongMap left, LongMap right)
        {
            return new Bin(prefix, mask, left, right);
        }

        public Option unapply(Bin x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple4(BoxesRunTime.boxToLong(x$0.prefix()), BoxesRunTime.boxToLong(x$0.mask()), x$0.left(), x$0.right())) : None$.MODULE$));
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


    public static LongMap singleton(long l, Object obj)
    {
        return LongMap$.MODULE$.singleton(l, obj);
    }

    public static CanBuildFrom canBuildFrom()
    {
        return LongMap$.MODULE$.canBuildFrom();
    }

    public LongMap empty()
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
        obj = new LongMapEntryIterator(this);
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
            f.apply(new Tuple2(BoxesRunTime.boxToLong(tip.key()), tip.value()));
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
        obj = new LongMapKeyIterator(this);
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
            f.apply$mcVJ$sp(tip.key());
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
        obj = new LongMapValueIterator(this);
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
        return "LongMap";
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

    public LongMap filter(Function1 f)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            Tuple2 tuple2_1 = new Tuple2(bin.left().filter(f), bin.right().filter(f));
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                LongMap newleft = (LongMap)tuple2._1();
                LongMap newright = (LongMap)tuple2._2();
                obj = bin.left() != newleft || bin.right() != newright ? ((Object) (LongMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), newleft, newright))) : ((Object) (this));
            } else
            {
                throw new MatchError(tuple2_1);
            }
            break MISSING_BLOCK_LABEL_217;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = BoxesRunTime.unboxToBoolean(f.apply(new Tuple2(BoxesRunTime.boxToLong(tip.key()), tip.value()))) ? ((Object) (this)) : ((Object) (Nil..MODULE.));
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
        return ((LongMap) (obj));
        throw new MatchError(this);
    }

    public LongMap transform(Function2 f)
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
            obj = tip.withValue(f.apply(BoxesRunTime.boxToLong(tip.key()), tip.value()));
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
        return ((LongMap) (obj));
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

    public final Option get(long key)
    {
        Object obj;
        while(this instanceof Bin) 
        {
            Bin bin = (Bin)this;
            if(LongMapUtils$.MODULE$.zero(key, bin.mask()))
                this = bin.left();
            else
                this = bin.right();
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (None$.MODULE$)) : ((Object) (new Some(tip.value())));
            break MISSING_BLOCK_LABEL_117;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_105;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_120;
        break MISSING_BLOCK_LABEL_112;
        this;
        equals();
        JVM INSTR ifeq 120;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_112;
_L2:
        break MISSING_BLOCK_LABEL_120;
        obj = None$.MODULE$;
        return ((Option) (obj));
        throw new MatchError(this);
    }

    public final Object getOrElse(long key, Function0 default)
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
        break MISSING_BLOCK_LABEL_72;
        if(!(this instanceof Tip))
            break MISSING_BLOCK_LABEL_75;
        Tip tip = (Tip)this;
        obj = key != tip.key() ? default.apply() : tip.value();
        return obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            if(LongMapUtils$.MODULE$.zero(key, bin.mask()))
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

    public final Object apply(long key)
    {
        while(this instanceof Bin) 
        {
            Bin bin = (Bin)this;
            if(LongMapUtils$.MODULE$.zero(key, bin.mask()))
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
            break MISSING_BLOCK_LABEL_101;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_117;
        break MISSING_BLOCK_LABEL_108;
        this;
        equals();
        JVM INSTR ifeq 117;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_108;
_L2:
        break MISSING_BLOCK_LABEL_117;
        throw package$.MODULE$.error("key not found");
        throw new MatchError(this);
    }

    public LongMap $plus(Tuple2 kv)
    {
        return updated(kv._1$mcJ$sp(), kv._2());
    }

    public LongMap updated(long key, Object value)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            obj = LongMapUtils$.MODULE$.hasMatch(key, bin.prefix(), bin.mask()) ? ((Object) (LongMapUtils$.MODULE$.zero(key, bin.mask()) ? ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().updated(key, value), bin.right()))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left(), bin.right().updated(key, value)))))) : ((Object) (LongMapUtils$.MODULE$.join(key, new Tip(key, value), bin.prefix(), this)));
            break MISSING_BLOCK_LABEL_244;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (LongMapUtils$.MODULE$.join(key, new Tip(key, value), tip.key(), this))) : ((Object) (new Tip(key, value)));
            break MISSING_BLOCK_LABEL_244;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_226;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_247;
        break MISSING_BLOCK_LABEL_233;
        this;
        equals();
        JVM INSTR ifeq 247;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_233;
_L2:
        break MISSING_BLOCK_LABEL_247;
        obj = new Tip(key, value);
        return ((LongMap) (obj));
        throw new MatchError(this);
    }

    public LongMap updateWith(long key, Object value, Function2 f)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            obj = LongMapUtils$.MODULE$.hasMatch(key, bin.prefix(), bin.mask()) ? ((Object) (LongMapUtils$.MODULE$.zero(key, bin.mask()) ? ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().updateWith(key, value, f), bin.right()))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left(), bin.right().updateWith(key, value, f)))))) : ((Object) (LongMapUtils$.MODULE$.join(key, new Tip(key, value), bin.prefix(), this)));
            break MISSING_BLOCK_LABEL_260;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (LongMapUtils$.MODULE$.join(key, new Tip(key, value), tip.key(), this))) : ((Object) (new Tip(key, f.apply(tip.value(), value))));
            break MISSING_BLOCK_LABEL_260;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_242;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_263;
        break MISSING_BLOCK_LABEL_249;
        this;
        equals();
        JVM INSTR ifeq 263;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_249;
_L2:
        break MISSING_BLOCK_LABEL_263;
        obj = new Tip(key, value);
        return ((LongMap) (obj));
        throw new MatchError(this);
    }

    public LongMap $minus(long key)
    {
        Object obj;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            obj = LongMapUtils$.MODULE$.hasMatch(key, bin.prefix(), bin.mask()) ? ((Object) (LongMapUtils$.MODULE$.zero(key, bin.mask()) ? ((Object) (LongMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), bin.left().$minus(key), bin.right()))) : ((Object) (LongMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), bin.left(), bin.right().$minus(key)))))) : ((Object) (this));
            break MISSING_BLOCK_LABEL_174;
        }
        if(this instanceof Tip)
        {
            Tip tip = (Tip)this;
            obj = key != tip.key() ? ((Object) (this)) : ((Object) (Nil..MODULE.));
            break MISSING_BLOCK_LABEL_174;
        }
        Nil..MODULE.;
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_162;
        JVM INSTR pop ;
        if(this != null)
            break MISSING_BLOCK_LABEL_177;
        break MISSING_BLOCK_LABEL_169;
        this;
        equals();
        JVM INSTR ifeq 177;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_169;
_L2:
        break MISSING_BLOCK_LABEL_177;
        obj = Nil..MODULE.;
        return ((LongMap) (obj));
        throw new MatchError(this);
    }

    public LongMap modifyOrRemove(Function2 f)
    {
        Tip tip;
        Option option;
        Object obj1;
        if(this instanceof Bin)
        {
            Bin bin = (Bin)this;
            LongMap newleft = bin.left().modifyOrRemove(f);
            LongMap newright = bin.right().modifyOrRemove(f);
            obj1 = bin.left() != newleft || bin.right() != newright ? ((Object) (LongMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), newleft, newright))) : ((Object) (this));
            break MISSING_BLOCK_LABEL_238;
        }
        if(!(this instanceof Tip))
            break MISSING_BLOCK_LABEL_211;
        tip = (Tip)this;
        option = (Option)f.apply(BoxesRunTime.boxToLong(tip.key()), tip.value());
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
        return ((LongMap) (obj1));
        throw new MatchError(this);
    }

    public LongMap unionWith(LongMap that, Function3 f)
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
                obj = LongMapUtils$.MODULE$.shorter(bin.mask(), bin1.mask()) ? LongMapUtils$.MODULE$.hasMatch(bin1.prefix(), bin.prefix(), bin.mask()) ? ((Object) (LongMapUtils$.MODULE$.zero(bin1.prefix(), bin.mask()) ? ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().unionWith(((LongMap) (bin1)), f), bin.right()))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left(), bin.right().unionWith(((LongMap) (bin1)), f)))))) : ((Object) (LongMapUtils$.MODULE$.join(bin.prefix(), this, bin1.prefix(), bin1))) : LongMapUtils$.MODULE$.shorter(bin1.mask(), bin.mask()) ? LongMapUtils$.MODULE$.hasMatch(bin.prefix(), bin1.prefix(), bin1.mask()) ? ((Object) (LongMapUtils$.MODULE$.zero(bin.prefix(), bin1.mask()) ? ((Object) (new Bin(bin1.prefix(), bin1.mask(), unionWith(bin1.left(), f), bin1.right()))) : ((Object) (new Bin(bin1.prefix(), bin1.mask(), bin1.left(), unionWith(bin1.right(), f)))))) : ((Object) (LongMapUtils$.MODULE$.join(bin.prefix(), this, bin1.prefix(), bin1))) : bin.prefix() != bin1.prefix() ? ((Object) (LongMapUtils$.MODULE$.join(bin.prefix(), this, bin1.prefix(), bin1))) : ((Object) (new Bin(bin.prefix(), bin.mask(), bin.left().unionWith(bin1.left(), f), bin.right().unionWith(bin1.right(), f))));
                break MISSING_BLOCK_LABEL_667;
            }
        }
        if(tuple2 != null && (tuple2._1() instanceof Tip))
        {
            Tip tip = (Tip)tuple2._1();
            obj = ((LongMap)tuple2._2()).updateWith(tip.key(), tip.value(), new Serializable(f, tip) {

                public final Object apply(Object x, Object y)
                {
                    return f$1.apply(BoxesRunTime.boxToLong(x6$1.key()), y, x);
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
            break MISSING_BLOCK_LABEL_667;
        }
        if(tuple2 != null && (tuple2._2() instanceof Tip))
        {
            Tip tip1 = (Tip)tuple2._2();
            obj = ((LongMap)tuple2._1()).updateWith(tip1.key(), tip1.value(), new Serializable(f, tip1) {

                public final Object apply(Object x, Object y)
                {
                    return f$1.apply(BoxesRunTime.boxToLong(x8$1.key()), x, y);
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
            break MISSING_BLOCK_LABEL_667;
        }
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_624;
        Nil..MODULE.;
        Object obj1;
        obj1 = tuple2._1();
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_604;
        JVM INSTR pop ;
        if(obj1 != null)
            break MISSING_BLOCK_LABEL_624;
        break MISSING_BLOCK_LABEL_612;
        obj1;
        equals();
        JVM INSTR ifeq 624;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_612;
_L2:
        break MISSING_BLOCK_LABEL_624;
        obj = (LongMap)tuple2._2();
        break MISSING_BLOCK_LABEL_667;
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_670;
        Nil..MODULE.;
        Object obj2;
        obj2 = tuple2._2();
        if(Nil..MODULE. != null)
            break MISSING_BLOCK_LABEL_650;
        JVM INSTR pop ;
        if(obj2 != null)
            break MISSING_BLOCK_LABEL_670;
        break MISSING_BLOCK_LABEL_658;
        obj2;
        equals();
        JVM INSTR ifeq 670;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_658;
_L4:
        break MISSING_BLOCK_LABEL_670;
        obj = (LongMap)tuple2._1();
        return ((LongMap) (obj));
        throw new MatchError(tuple2);
    }

    public LongMap intersectionWith(LongMap that, Function3 f)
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
                obj2 = LongMapUtils$.MODULE$.shorter(bin.mask(), bin1.mask()) ? LongMapUtils$.MODULE$.hasMatch(bin1.prefix(), bin.prefix(), bin.mask()) ? ((Object) (LongMapUtils$.MODULE$.zero(bin1.prefix(), bin.mask()) ? ((Object) (bin.left().intersectionWith(((LongMap) (bin1)), f))) : ((Object) (bin.right().intersectionWith(((LongMap) (bin1)), f))))) : ((Object) (Nil..MODULE.)) : bin.mask() != bin1.mask() ? LongMapUtils$.MODULE$.hasMatch(bin.prefix(), bin1.prefix(), bin1.mask()) ? ((Object) (LongMapUtils$.MODULE$.zero(bin.prefix(), bin1.mask()) ? ((Object) (intersectionWith(bin1.left(), f))) : ((Object) (intersectionWith(bin1.right(), f))))) : ((Object) (Nil..MODULE.)) : ((Object) (LongMapUtils$.MODULE$.bin(bin.prefix(), bin.mask(), bin.left().intersectionWith(bin1.left(), f), bin.right().intersectionWith(bin1.right(), f))));
                break MISSING_BLOCK_LABEL_583;
            }
        }
        if(tuple2 == null || !(tuple2._1() instanceof Tip))
            break MISSING_BLOCK_LABEL_434;
        tip = (Tip)tuple2._1();
        option = ((LongMap)tuple2._2()).get(tip.key());
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_348;
        JVM INSTR pop ;
        if(option != null)
            break MISSING_BLOCK_LABEL_364;
        break MISSING_BLOCK_LABEL_356;
        option;
        equals();
        JVM INSTR ifeq 364;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_356;
_L2:
        break MISSING_BLOCK_LABEL_364;
        Object obj;
        obj = Nil..MODULE.;
        break MISSING_BLOCK_LABEL_417;
        if(!(option instanceof Some))
            break MISSING_BLOCK_LABEL_424;
        Some some = (Some)option;
        obj = new Tip(tip.key(), f.apply(BoxesRunTime.boxToLong(tip.key()), tip.value(), some.x()));
        obj2 = obj;
        break MISSING_BLOCK_LABEL_583;
        throw new MatchError(option);
        Tip tip1;
        Option option1;
        if(tuple2 == null || !(tuple2._2() instanceof Tip))
            break MISSING_BLOCK_LABEL_573;
        tip1 = (Tip)tuple2._2();
        option1 = get(tip1.key());
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_487;
        JVM INSTR pop ;
        if(option1 != null)
            break MISSING_BLOCK_LABEL_503;
        break MISSING_BLOCK_LABEL_495;
        option1;
        equals();
        JVM INSTR ifeq 503;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_495;
_L4:
        break MISSING_BLOCK_LABEL_503;
        Object obj1;
        obj1 = Nil..MODULE.;
        break MISSING_BLOCK_LABEL_556;
        if(!(option1 instanceof Some))
            break MISSING_BLOCK_LABEL_563;
        Some some1 = (Some)option1;
        obj1 = new Tip(tip1.key(), f.apply(BoxesRunTime.boxToLong(tip1.key()), some1.x(), tip1.value()));
        obj2 = obj1;
        break MISSING_BLOCK_LABEL_583;
        throw new MatchError(option1);
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_586;
        obj2 = Nil..MODULE.;
        return ((LongMap) (obj2));
        throw new MatchError(tuple2);
    }

    public LongMap intersection(LongMap that)
    {
        return intersectionWith(that, new Serializable() {

            public final Object apply(long key, Object value, Object obj)
            {
                return value;
            }

            public final volatile Object apply(Object v1, Object v2, Object v3)
            {
                return apply(BoxesRunTime.unboxToLong(v1), v2, v3);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public LongMap $plus$plus(LongMap that)
    {
        return unionWith(that, new Serializable() {

            public final Object apply(long key, Object x, Object y)
            {
                return y;
            }

            public final volatile Object apply(Object v1, Object v2, Object v3)
            {
                return apply(BoxesRunTime.unboxToLong(v1), v2, v3);
            }

            public static final long serialVersionUID = 0L;

        }
);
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
        return $minus(BoxesRunTime.unboxToLong(key));
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(BoxesRunTime.unboxToLong(elem));
    }

    public volatile Map $minus(Object key)
    {
        return $minus(BoxesRunTime.unboxToLong(key));
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(BoxesRunTime.unboxToLong(key), value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(BoxesRunTime.unboxToLong(key), value);
    }

    public volatile scala.collection.immutable.Map updated(Object key, Object value)
    {
        return updated(BoxesRunTime.unboxToLong(key), value);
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
        return apply(BoxesRunTime.unboxToLong(key));
    }

    public final volatile Object getOrElse(Object key, Function0 default)
    {
        return getOrElse(BoxesRunTime.unboxToLong(key), default);
    }

    public final volatile Option get(Object key)
    {
        return get(BoxesRunTime.unboxToLong(key));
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

    public LongMap()
    {
    }

    // Unreferenced inner class scala/collection/immutable/LongMap$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements CanBuildFrom
    {

        public Builder apply(LongMap from)
        {
            return apply();
        }

        public Builder apply()
        {
            return new MapBuilder(LongMap$.MODULE$.empty());
        }

        public volatile Builder apply(Object from)
        {
            return apply((LongMap)from);
        }

    }


    // Unreferenced inner class scala/collection/immutable/LongMap$$anonfun$apply$1

/* anonymous class */
    public static class .anonfun.apply._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final LongMap apply(LongMap x, Tuple2 y)
        {
            return x.updated(y._1$mcJ$sp(), y._2());
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((LongMap)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
