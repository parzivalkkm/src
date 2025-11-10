// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WordExp.scala

package scala.util.regexp;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.*;

// Referenced classes of package scala.util.regexp:
//            Base

/**
 * @deprecated Class WordExp is deprecated
 */

public abstract class WordExp extends Base
{
    public abstract class Label
    {

        public WordExp scala$util$regexp$WordExp$Label$$$outer()
        {
            return $outer;
        }

        public final WordExp $outer;

        public Label()
        {
            if(WordExp.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = WordExp.this;
                super();
                return;
            }
        }
    }

    public class Letter. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "Letter";
        }

        public Letter apply(Label a)
        {
            return $outer. new Letter(a);
        }

        public Option unapply(Letter x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.a()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Letter();
        }

        public volatile Object apply(Object v1)
        {
            return apply((Label)v1);
        }

        private final WordExp $outer;

        public Letter.()
        {
            if(WordExp.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = WordExp.this;
                super();
                return;
            }
        }
    }

    public class Letter extends Base.RegExp
        implements Product, Serializable
    {

        private boolean isNullable$lzycompute()
        {
            Letter letter = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                isNullable = false;
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return isNullable;
            letter;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Label a()
        {
            return a;
        }

        public final boolean isNullable()
        {
            return bitmap$0 ? isNullable : isNullable$lzycompute();
        }

        public int pos()
        {
            return pos;
        }

        public void pos_$eq(int x$1)
        {
            pos = x$1;
        }

        public Letter copy(Label a)
        {
            return scala$util$regexp$WordExp$Letter$$$outer(). new Letter(a);
        }

        public Label copy$default$1()
        {
            return a();
        }

        public String productPrefix()
        {
            return "Letter";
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
                return a();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Letter;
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
            if((x$1 instanceof Letter) && ((Letter)x$1).scala$util$regexp$WordExp$Letter$$$outer() == scala$util$regexp$WordExp$Letter$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Label label;
            Letter letter;
            Label label1;
            letter = (Letter)x$1;
            label1 = a();
            label1;
            label1;
            label = letter.a();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(label == null) goto _L8; else goto _L7
_L6:
            label;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!letter.canEqual(this)) goto _L7; else goto _L9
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

        public WordExp scala$util$regexp$WordExp$Letter$$$outer()
        {
            return (WordExp)$outer;
        }

        private final Label a;
        private boolean isNullable;
        private int pos;
        private volatile boolean bitmap$0;

        public Letter(Label a)
        {
            this.a = a;
            super(WordExp.this);
            scala.Product.class.$init$(this);
            pos = -1;
        }
    }

    public class Wildcard. extends AbstractFunction0
        implements Serializable
    {

        public final String toString()
        {
            return "Wildcard";
        }

        public Wildcard apply()
        {
            return $outer. new Wildcard();
        }

        public boolean unapply(Wildcard x$0)
        {
            return x$0 != null;
        }

        private Object readResolve()
        {
            return $outer.Wildcard();
        }

        public volatile Object apply()
        {
            return apply();
        }

        private final WordExp $outer;

        public Wildcard.()
        {
            if(WordExp.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = WordExp.this;
                super();
                return;
            }
        }
    }

    public class Wildcard extends Base.RegExp
        implements Product, Serializable
    {

        private boolean isNullable$lzycompute()
        {
            Wildcard wildcard = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                isNullable = false;
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return isNullable;
            wildcard;
            JVM INSTR monitorexit ;
            throw ;
        }

        public final boolean isNullable()
        {
            return bitmap$0 ? isNullable : isNullable$lzycompute();
        }

        public int pos()
        {
            return pos;
        }

        public void pos_$eq(int x$1)
        {
            pos = x$1;
        }

        public Wildcard copy()
        {
            return scala$util$regexp$WordExp$Wildcard$$$outer(). new Wildcard();
        }

        public String productPrefix()
        {
            return "Wildcard";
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
            return x$1 instanceof Wildcard;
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
            boolean flag;
            if((x$1 instanceof Wildcard) && ((Wildcard)x$1).scala$util$regexp$WordExp$Wildcard$$$outer() == scala$util$regexp$WordExp$Wildcard$$$outer())
                flag = true;
            else
                flag = false;
            return flag && ((Wildcard)x$1).canEqual(this);
        }

        public WordExp scala$util$regexp$WordExp$Wildcard$$$outer()
        {
            return (WordExp)$outer;
        }

        private boolean isNullable;
        private int pos;
        private volatile boolean bitmap$0;

        public Wildcard()
        {
            scala.Product.class.$init$(this);
            pos = -1;
        }
    }


    private Letter. Letter$lzycompute()
    {
        WordExp wordexp = this;
        JVM INSTR monitorenter ;
        if(Letter$module == null)
            Letter$module = new Letter.();
        this;
        JVM INSTR monitorexit ;
        return Letter$module;
        wordexp;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Wildcard. Wildcard$lzycompute()
    {
        WordExp wordexp = this;
        JVM INSTR monitorenter ;
        if(Wildcard$module == null)
            Wildcard$module = new Wildcard.();
        this;
        JVM INSTR monitorexit ;
        return Wildcard$module;
        wordexp;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Letter. Letter()
    {
        return Letter$module != null ? Letter$module : Letter$lzycompute();
    }

    public Wildcard. Wildcard()
    {
        return Wildcard$module != null ? Wildcard$module : Wildcard$lzycompute();
    }

    public WordExp()
    {
    }

    private volatile Letter. Letter$module;
    private volatile Wildcard. Wildcard$module;
}
