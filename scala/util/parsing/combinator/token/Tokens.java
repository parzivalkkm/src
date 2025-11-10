// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tokens.scala

package scala.util.parsing.combinator.token;

import scala.*;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

public interface Tokens
{
    public class EOF. extends Token
        implements Product, Serializable
    {

        public String chars()
        {
            return "<eof>";
        }

        public String productPrefix()
        {
            return "EOF";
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
            return x$1 instanceof EOF.;
        }

        public int hashCode()
        {
            return 0x10cdc;
        }

        public String toString()
        {
            return "EOF";
        }

        private Object readResolve()
        {
            return scala$util$parsing$combinator$token$Tokens$EOF$$$outer().EOF();
        }

        public Tokens scala$util$parsing$combinator$token$Tokens$EOF$$$outer()
        {
            return $outer;
        }

        public EOF.()
        {
            scala.Product.class.$init$(this);
        }
    }

    public abstract class Token
    {

        public abstract String chars();

        public Tokens scala$util$parsing$combinator$token$Tokens$Token$$$outer()
        {
            return $outer;
        }

        public final Tokens $outer;

        public Token()
        {
            if(Tokens.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Tokens.this;
                super();
                return;
            }
        }
    }

    public class ErrorToken. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "ErrorToken";
        }

        public ErrorToken apply(String msg)
        {
            return $outer. new ErrorToken(msg);
        }

        public Option unapply(ErrorToken x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.msg()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.ErrorToken();
        }

        public volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        private final Tokens $outer;

        public ErrorToken.()
        {
            if(Tokens.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Tokens.this;
                super();
                return;
            }
        }
    }

    public class ErrorToken extends Token
        implements Product, Serializable
    {

        public String msg()
        {
            return msg;
        }

        public String chars()
        {
            return (new StringBuilder()).append("*** error: ").append(msg()).toString();
        }

        public ErrorToken copy(String msg)
        {
            return scala$util$parsing$combinator$token$Tokens$ErrorToken$$$outer(). new ErrorToken(msg);
        }

        public String copy$default$1()
        {
            return msg();
        }

        public String productPrefix()
        {
            return "ErrorToken";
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
                return msg();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof ErrorToken;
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
            if((x$1 instanceof ErrorToken) && ((ErrorToken)x$1).scala$util$parsing$combinator$token$Tokens$ErrorToken$$$outer() == scala$util$parsing$combinator$token$Tokens$ErrorToken$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            ErrorToken errortoken;
            String s1;
            errortoken = (ErrorToken)x$1;
            s1 = msg();
            s1;
            s1;
            s = errortoken.msg();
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
            if(!errortoken.canEqual(this)) goto _L7; else goto _L9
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

        public Tokens scala$util$parsing$combinator$token$Tokens$ErrorToken$$$outer()
        {
            return $outer;
        }

        private final String msg;

        public ErrorToken(String msg)
        {
            this.msg = msg;
            super();
            scala.Product.class.$init$(this);
        }
    }


    public abstract ErrorToken. ErrorToken();

    public abstract EOF. EOF();

    public abstract Token errorToken(String s);
}
