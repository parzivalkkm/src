// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StdTokenParsers.scala

package scala.util.parsing.combinator.syntactical;

import scala.Serializable;
import scala.collection.mutable.HashMap;
import scala.runtime.*;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.token.StdTokens;
import scala.util.parsing.combinator.token.Tokens;

// Referenced classes of package scala.util.parsing.combinator.syntactical:
//            TokenParsers

public interface StdTokenParsers
    extends TokenParsers
{

    public abstract void scala$util$parsing$combinator$syntactical$StdTokenParsers$_setter_$keywordCache_$eq(HashMap hashmap);

    public abstract HashMap keywordCache();

    public abstract scala.util.parsing.combinator.Parsers.Parser keyword(String s);

    public abstract scala.util.parsing.combinator.Parsers.Parser numericLit();

    public abstract scala.util.parsing.combinator.Parsers.Parser stringLit();

    public abstract scala.util.parsing.combinator.Parsers.Parser ident();

    // Unreferenced inner class scala/util/parsing/combinator/syntactical/StdTokenParsers$$anonfun$ident$1

/* anonymous class */
    public class .anonfun.ident._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(scala.util.parsing.combinator.token.Tokens.Token x$6)
        {
            return x$6 instanceof scala.util.parsing.combinator.token.StdTokens.Identifier;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((scala.util.parsing.combinator.token.Tokens.Token)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/syntactical/StdTokenParsers$$anonfun$ident$2

/* anonymous class */
    public class .anonfun.ident._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(scala.util.parsing.combinator.token.Tokens.Token x$7)
        {
            return x$7.chars();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((scala.util.parsing.combinator.token.Tokens.Token)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/syntactical/StdTokenParsers$$anonfun$keyword$1

/* anonymous class */
    public class .anonfun.keyword._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.util.parsing.combinator.Parsers.Parser apply()
        {
            return $outer.accept(new scala.util.parsing.combinator.token.StdTokens.Keyword((StdTokens)$outer.lexical(), chars$1)).$up$up(new Serializable() {

                public final String apply(scala.util.parsing.combinator.token.Tokens.Token x$1)
                {
                    return x$1.chars();
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((scala.util.parsing.combinator.token.Tokens.Token)v1);
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final StdTokenParsers $outer;
        private final String chars$1;

            public 
            {
                if(StdTokenParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StdTokenParsers.this;
                    this.chars$1 = chars$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/syntactical/StdTokenParsers$$anonfun$stringLit$1

/* anonymous class */
    public class .anonfun.stringLit._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(scala.util.parsing.combinator.token.Tokens.Token x$4)
        {
            return x$4 instanceof scala.util.parsing.combinator.token.StdTokens.StringLit;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((scala.util.parsing.combinator.token.Tokens.Token)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/syntactical/StdTokenParsers$$anonfun$stringLit$2

/* anonymous class */
    public class .anonfun.stringLit._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(scala.util.parsing.combinator.token.Tokens.Token x$5)
        {
            return x$5.chars();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((scala.util.parsing.combinator.token.Tokens.Token)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/syntactical/StdTokenParsers$$anonfun$numericLit$1

/* anonymous class */
    public class .anonfun.numericLit._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(scala.util.parsing.combinator.token.Tokens.Token x$2)
        {
            return x$2 instanceof scala.util.parsing.combinator.token.StdTokens.NumericLit;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((scala.util.parsing.combinator.token.Tokens.Token)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/combinator/syntactical/StdTokenParsers$$anonfun$numericLit$2

/* anonymous class */
    public class .anonfun.numericLit._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(scala.util.parsing.combinator.token.Tokens.Token x$3)
        {
            return x$3.chars();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((scala.util.parsing.combinator.token.Tokens.Token)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
