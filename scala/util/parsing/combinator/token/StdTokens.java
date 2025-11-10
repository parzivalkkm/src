// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StdTokens.scala

package scala.util.parsing.combinator.token;

import scala.*;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.util.parsing.combinator.token:
//            Tokens

public interface StdTokens
    extends Tokens
{
    public class Keyword. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "Keyword";
        }

        public Keyword apply(String chars)
        {
            return $outer. new Keyword(chars);
        }

        public Option unapply(Keyword x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.chars()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Keyword();
        }

        public volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        private final StdTokens $outer;

        public Keyword.()
        {
            if(StdTokens.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = StdTokens.this;
                super();
                return;
            }
        }
    }

    public class Keyword extends Tokens.Token
        implements Product, Serializable
    {

        public String chars()
        {
            return chars;
        }

        public String toString()
        {
            return (new StringBuilder()).append("`").append(chars()).append("'").toString();
        }

        public Keyword copy(String chars)
        {
            return scala$util$parsing$combinator$token$StdTokens$Keyword$$$outer(). new Keyword(chars);
        }

        public String copy$default$1()
        {
            return chars();
        }

        public String productPrefix()
        {
            return "Keyword";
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
                return chars();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Keyword;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof Keyword) && ((Keyword)x$1).scala$util$parsing$combinator$token$StdTokens$Keyword$$$outer() == scala$util$parsing$combinator$token$StdTokens$Keyword$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            Keyword keyword;
            String s1;
            keyword = (Keyword)x$1;
            s1 = chars();
            s1;
            s1;
            s = keyword.chars();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s == null) goto _L8; else goto _L7
_L6:
            s;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!keyword.canEqual(this)) goto _L7; else goto _L9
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

        public StdTokens scala$util$parsing$combinator$token$StdTokens$Keyword$$$outer()
        {
            return (StdTokens)$outer;
        }

        private final String chars;

        public Keyword(String chars)
        {
            this.chars = chars;
            super(StdTokens.this);
            scala.Product.class.$init$(this);
        }
    }

    public class StringLit. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "StringLit";
        }

        public StringLit apply(String chars)
        {
            return $outer. new StringLit(chars);
        }

        public Option unapply(StringLit x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.chars()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.StringLit();
        }

        public volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        private final StdTokens $outer;

        public StringLit.()
        {
            if(StdTokens.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = StdTokens.this;
                super();
                return;
            }
        }
    }

    public class StringLit extends Tokens.Token
        implements Product, Serializable
    {

        public String chars()
        {
            return chars;
        }

        public String toString()
        {
            return (new StringBuilder()).append("\"").append(chars()).append("\"").toString();
        }

        public StringLit copy(String chars)
        {
            return scala$util$parsing$combinator$token$StdTokens$StringLit$$$outer(). new StringLit(chars);
        }

        public String copy$default$1()
        {
            return chars();
        }

        public String productPrefix()
        {
            return "StringLit";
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
                return chars();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof StringLit;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof StringLit) && ((StringLit)x$1).scala$util$parsing$combinator$token$StdTokens$StringLit$$$outer() == scala$util$parsing$combinator$token$StdTokens$StringLit$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            StringLit stringlit;
            String s1;
            stringlit = (StringLit)x$1;
            s1 = chars();
            s1;
            s1;
            s = stringlit.chars();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s == null) goto _L8; else goto _L7
_L6:
            s;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!stringlit.canEqual(this)) goto _L7; else goto _L9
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

        public StdTokens scala$util$parsing$combinator$token$StdTokens$StringLit$$$outer()
        {
            return (StdTokens)$outer;
        }

        private final String chars;

        public StringLit(String chars)
        {
            this.chars = chars;
            super(StdTokens.this);
            scala.Product.class.$init$(this);
        }
    }

    public class NumericLit. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "NumericLit";
        }

        public NumericLit apply(String chars)
        {
            return $outer. new NumericLit(chars);
        }

        public Option unapply(NumericLit x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.chars()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.NumericLit();
        }

        public volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        private final StdTokens $outer;

        public NumericLit.()
        {
            if(StdTokens.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = StdTokens.this;
                super();
                return;
            }
        }
    }

    public class Identifier. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "Identifier";
        }

        public Identifier apply(String chars)
        {
            return $outer. new Identifier(chars);
        }

        public Option unapply(Identifier x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.chars()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Identifier();
        }

        public volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        private final StdTokens $outer;

        public Identifier.()
        {
            if(StdTokens.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = StdTokens.this;
                super();
                return;
            }
        }
    }

    public class NumericLit extends Tokens.Token
        implements Product, Serializable
    {

        public String chars()
        {
            return chars;
        }

        public String toString()
        {
            return chars();
        }

        public NumericLit copy(String chars)
        {
            return scala$util$parsing$combinator$token$StdTokens$NumericLit$$$outer(). new NumericLit(chars);
        }

        public String copy$default$1()
        {
            return chars();
        }

        public String productPrefix()
        {
            return "NumericLit";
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
                return chars();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof NumericLit;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof NumericLit) && ((NumericLit)x$1).scala$util$parsing$combinator$token$StdTokens$NumericLit$$$outer() == scala$util$parsing$combinator$token$StdTokens$NumericLit$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            NumericLit numericlit;
            String s1;
            numericlit = (NumericLit)x$1;
            s1 = chars();
            s1;
            s1;
            s = numericlit.chars();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s == null) goto _L8; else goto _L7
_L6:
            s;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!numericlit.canEqual(this)) goto _L7; else goto _L9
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

        public StdTokens scala$util$parsing$combinator$token$StdTokens$NumericLit$$$outer()
        {
            return (StdTokens)$outer;
        }

        private final String chars;

        public NumericLit(String chars)
        {
            this.chars = chars;
            super(StdTokens.this);
            scala.Product.class.$init$(this);
        }
    }

    public class Identifier extends Tokens.Token
        implements Product, Serializable
    {

        public String chars()
        {
            return chars;
        }

        public String toString()
        {
            return (new StringBuilder()).append("identifier ").append(chars()).toString();
        }

        public Identifier copy(String chars)
        {
            return scala$util$parsing$combinator$token$StdTokens$Identifier$$$outer(). new Identifier(chars);
        }

        public String copy$default$1()
        {
            return chars();
        }

        public String productPrefix()
        {
            return "Identifier";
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
                return chars();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Identifier;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof Identifier) && ((Identifier)x$1).scala$util$parsing$combinator$token$StdTokens$Identifier$$$outer() == scala$util$parsing$combinator$token$StdTokens$Identifier$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            Identifier identifier;
            String s1;
            identifier = (Identifier)x$1;
            s1 = chars();
            s1;
            s1;
            s = identifier.chars();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s == null) goto _L8; else goto _L7
_L6:
            s;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!identifier.canEqual(this)) goto _L7; else goto _L9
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

        public StdTokens scala$util$parsing$combinator$token$StdTokens$Identifier$$$outer()
        {
            return (StdTokens)$outer;
        }

        private final String chars;

        public Identifier(String chars)
        {
            this.chars = chars;
            super(StdTokens.this);
            scala.Product.class.$init$(this);
        }
    }


    public abstract Keyword. Keyword();

    public abstract NumericLit. NumericLit();

    public abstract StringLit. StringLit();

    public abstract Identifier. Identifier();
}
