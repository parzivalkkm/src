// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base.scala

package scala.util.regexp;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.runtime.*;

// Referenced classes of package scala.util.regexp:
//            SyntaxError

/**
 * @deprecated Class Base is deprecated
 */

public abstract class Base
{
    public class Alt.
    {

        public Alt apply(Seq rs)
        {
            if(rs.size() < 2)
                throw new SyntaxError("need at least 2 branches in Alt");
            else
                return $outer. new Alt(rs);
        }

        public Some unapplySeq(Alt x)
        {
            return new Some(x.rs());
        }

        private final Base $outer;

        public Alt.()
        {
            if(Base.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Base.this;
                super();
                return;
            }
        }
    }

    public class Eps. extends RegExp
        implements Product, Serializable
    {

        private boolean isNullable$lzycompute()
        {
            Eps. 1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                isNullable = true;
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return isNullable;
            1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public final boolean isNullable()
        {
            return bitmap$0 ? isNullable : isNullable$lzycompute();
        }

        public String toString()
        {
            return "Eps";
        }

        public String productPrefix()
        {
            return "Eps";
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

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Eps.;
        }

        public int hashCode()
        {
            return 0x11108;
        }

        private Object readResolve()
        {
            return scala$util$regexp$Base$Eps$$$outer().Eps();
        }

        public Base scala$util$regexp$Base$Eps$$$outer()
        {
            return $outer;
        }

        private boolean isNullable;
        private volatile boolean bitmap$0;

        public Eps.()
        {
            scala.Product.class.$init$(this);
        }
    }

    public class Alt extends RegExp
    {

        public Seq rs()
        {
            return rs;
        }

        public final boolean isNullable()
        {
            return isNullable;
        }

        public Base scala$util$regexp$Base$Alt$$$outer()
        {
            return $outer;
        }

        private final Seq rs;
        private final boolean isNullable;

        public Alt(Seq rs)
        {
            this.rs = rs;
            super();
            isNullable = rs.exists(new Serializable() {

                public final boolean apply(RegExp x$1)
                {
                    return x$1.isNullable();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((RegExp)v1));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public class Sequ.
    {

        public RegExp apply(Seq rs)
        {
            return ((RegExp) (rs.isEmpty() ? $outer.Eps() : $outer. new Sequ(rs)));
        }

        public Some unapplySeq(Sequ x)
        {
            return new Some(x.rs());
        }

        private final Base $outer;

        public Sequ.()
        {
            if(Base.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Base.this;
                super();
                return;
            }
        }
    }

    public class Star. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "Star";
        }

        public Star apply(RegExp r)
        {
            return $outer. new Star(r);
        }

        public Option unapply(Star x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.r()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Star();
        }

        public volatile Object apply(Object v1)
        {
            return apply((RegExp)v1);
        }

        private final Base $outer;

        public Star.()
        {
            if(Base.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Base.this;
                super();
                return;
            }
        }
    }

    public class Sequ extends RegExp
    {

        public Seq rs()
        {
            return rs;
        }

        public final boolean isNullable()
        {
            return isNullable;
        }

        public Base scala$util$regexp$Base$Sequ$$$outer()
        {
            return $outer;
        }

        private final Seq rs;
        private final boolean isNullable;

        public Sequ(Seq rs)
        {
            this.rs = rs;
            super();
            isNullable = rs.forall(new Serializable() {

                public final boolean apply(RegExp x$2)
                {
                    return x$2.isNullable();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((RegExp)v1));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }
    }

    public class Star extends RegExp
        implements Product, Serializable
    {

        private boolean isNullable$lzycompute()
        {
            Star star = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                isNullable = true;
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return isNullable;
            star;
            JVM INSTR monitorexit ;
            throw ;
        }

        public RegExp r()
        {
            return r;
        }

        public final boolean isNullable()
        {
            return bitmap$0 ? isNullable : isNullable$lzycompute();
        }

        public Star copy(RegExp r)
        {
            return scala$util$regexp$Base$Star$$$outer(). new Star(r);
        }

        public RegExp copy$default$1()
        {
            return r();
        }

        public String productPrefix()
        {
            return "Star";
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
            return x$1 instanceof Star;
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
            if((x$1 instanceof Star) && ((Star)x$1).scala$util$regexp$Base$Star$$$outer() == scala$util$regexp$Base$Star$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            RegExp regexp;
            Star star;
            RegExp regexp1;
            star = (Star)x$1;
            regexp1 = r();
            regexp1;
            regexp1;
            regexp = star.r();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(regexp == null) goto _L8; else goto _L7
_L6:
            regexp;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!star.canEqual(this)) goto _L7; else goto _L9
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

        public Base scala$util$regexp$Base$Star$$$outer()
        {
            return $outer;
        }

        private final RegExp r;
        private boolean isNullable;
        private volatile boolean bitmap$0;

        public Star(RegExp r)
        {
            this.r = r;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public class Meta extends RegExp
    {

        public final boolean isNullable()
        {
            return isNullable;
        }

        public RegExp r()
        {
            return r1;
        }

        public Base scala$util$regexp$Base$Meta$$$outer()
        {
            return $outer;
        }

        private final RegExp r1;
        private final boolean isNullable;

        public Meta(RegExp r1)
        {
            this.r1 = r1;
            super();
            isNullable = r1.isNullable();
        }
    }

    public abstract class RegExp
    {

        public abstract boolean isNullable();

        public Base scala$util$regexp$Base$RegExp$$$outer()
        {
            return $outer;
        }

        public final Base $outer;

        public RegExp()
        {
            if(Base.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Base.this;
                super();
                return;
            }
        }
    }


    private Alt. Alt$lzycompute()
    {
        Base base = this;
        JVM INSTR monitorenter ;
        if(Alt$module == null)
            Alt$module = new Alt.();
        this;
        JVM INSTR monitorexit ;
        return Alt$module;
        base;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Sequ. Sequ$lzycompute()
    {
        Base base = this;
        JVM INSTR monitorenter ;
        if(Sequ$module == null)
            Sequ$module = new Sequ.();
        this;
        JVM INSTR monitorexit ;
        return Sequ$module;
        base;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Star. Star$lzycompute()
    {
        Base base = this;
        JVM INSTR monitorenter ;
        if(Star$module == null)
            Star$module = new Star.();
        this;
        JVM INSTR monitorexit ;
        return Star$module;
        base;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Eps. Eps$lzycompute()
    {
        Base base = this;
        JVM INSTR monitorenter ;
        if(Eps$module == null)
            Eps$module = new Eps.();
        this;
        JVM INSTR monitorexit ;
        return Eps$module;
        base;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Alt. Alt()
    {
        return Alt$module != null ? Alt$module : Alt$lzycompute();
    }

    public Sequ. Sequ()
    {
        return Sequ$module != null ? Sequ$module : Sequ$lzycompute();
    }

    public Star. Star()
    {
        return Star$module != null ? Star$module : Star$lzycompute();
    }

    public Eps. Eps()
    {
        return Eps$module != null ? Eps$module : Eps$lzycompute();
    }

    public Base()
    {
    }

    private volatile Alt. Alt$module;
    private volatile Sequ. Sequ$module;
    private volatile Star. Star$module;
    private volatile Eps. Eps$module;
}
