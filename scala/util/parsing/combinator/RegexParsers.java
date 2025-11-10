// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexParsers.scala

package scala.util.parsing.combinator;

import scala.Function0;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction0;
import scala.runtime.BoxesRunTime;
import scala.util.matching.Regex;
import scala.util.parsing.input.Reader;

// Referenced classes of package scala.util.parsing.combinator:
//            Parsers

public interface RegexParsers
    extends Parsers
{

    public abstract void scala$util$parsing$combinator$RegexParsers$_setter_$whiteSpace_$eq(Regex regex1);

    public abstract Parsers.Parser scala$util$parsing$combinator$RegexParsers$$super$positioned(Function0 function0);

    public abstract Parsers.Parser scala$util$parsing$combinator$RegexParsers$$super$phrase(Parsers.Parser parser);

    public abstract Regex whiteSpace();

    public abstract boolean skipWhitespace();

    public abstract int handleWhiteSpace(CharSequence charsequence, int i);

    public abstract Parsers.Parser literal(String s);

    public abstract Parsers.Parser regex(Regex regex1);

    public abstract Parsers.Parser positioned(Function0 function0);

    public abstract Parsers.Parser phrase(Parsers.Parser parser);

    public abstract Parsers.ParseResult parse(Parsers.Parser parser, Reader reader);

    public abstract Parsers.ParseResult parse(Parsers.Parser parser, CharSequence charsequence);

    public abstract Parsers.ParseResult parse(Parsers.Parser parser, java.io.Reader reader);

    public abstract Parsers.ParseResult parseAll(Parsers.Parser parser, Reader reader);

    public abstract Parsers.ParseResult parseAll(Parsers.Parser parser, java.io.Reader reader);

    public abstract Parsers.ParseResult parseAll(Parsers.Parser parser, CharSequence charsequence);

    // Unreferenced inner class scala/util/parsing/combinator/RegexParsers$$anon$1

/* anonymous class */
    public class .anon._cls1 extends Parsers.Parser
    {

        public Parsers.ParseResult apply(Reader in)
        {
            CharSequence source = in.source();
            int offset = in.offset();
            int start = $outer.handleWhiteSpace(source, offset);
            int i = 0;
            int j;
            for(j = start; i < s$1.length() && j < source.length() && s$1.charAt(i) == source.charAt(j); j++)
                i++;

            String found;
            return ((Parsers.ParseResult) (i != s$1.length() ? new Parsers.Failure($outer, (new StringBuilder()).append("`").append(s$1).append("' expected but ").append(found = start != source.length() ? (new StringBuilder()).append("`").append(BoxesRunTime.boxToCharacter(source.charAt(start))).append("'").toString() : "end of source").append(" found").toString(), in.drop(start - offset)) : new Parsers.Success($outer, source.subSequence(start, j).toString(), in.drop(j - offset))));
        }

        public volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final RegexParsers $outer;
        private final String s$1;

            public 
            {
                if(RegexParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = RegexParsers.this;
                    this.s$1 = s$1;
                    super(RegexParsers.this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/RegexParsers$$anon$2

/* anonymous class */
    public class .anon._cls2 extends Parsers.Parser
    {

        public Parsers.ParseResult apply(Reader in)
        {
            CharSequence source;
            int start;
            int offset;
            Object obj;
            Option option;
            source = in.source();
            offset = in.offset();
            start = $outer.handleWhiteSpace(source, offset);
            option = r$1.findPrefixMatchOf(source.subSequence(start, source.length()));
            if(option instanceof Some)
            {
                Some some = (Some)option;
                obj = new Parsers.Success($outer, source.subSequence(start, start + ((scala.util.matching.Regex.Match)some.x()).end()).toString(), in.drop((start + ((scala.util.matching.Regex.Match)some.x()).end()) - offset));
                break MISSING_BLOCK_LABEL_257;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_138;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_260;
            break MISSING_BLOCK_LABEL_146;
            option;
            equals();
            JVM INSTR ifeq 260;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_146;
_L2:
            break MISSING_BLOCK_LABEL_260;
            String found = start != source.length() ? (new StringBuilder()).append("`").append(BoxesRunTime.boxToCharacter(source.charAt(start))).append("'").toString() : "end of source";
            obj = new Parsers.Failure($outer, (new StringBuilder()).append("string matching regex `").append(r$1).append("' expected but ").append(found).append(" found").toString(), in.drop(start - offset));
            return ((Parsers.ParseResult) (obj));
            throw new MatchError(option);
        }

        public volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final RegexParsers $outer;
        private final Regex r$1;

            public 
            {
                if(RegexParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = RegexParsers.this;
                    this.r$1 = r$1;
                    super(RegexParsers.this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/RegexParsers$$anon$3

/* anonymous class */
    public class .anon._cls3 extends Parsers.Parser
    {

        public Parsers.ParseResult apply(Reader in)
        {
            int offset = in.offset();
            int start = $outer.handleWhiteSpace(in.source(), offset);
            return pp$1.apply(in.drop(start - offset));
        }

        public volatile Object apply(Object v1)
        {
            return apply((Reader)v1);
        }

        private final RegexParsers $outer;
        private final Parsers.Parser pp$1;

            public 
            {
                if(RegexParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = RegexParsers.this;
                    this.pp$1 = pp$1;
                    super(RegexParsers.this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/RegexParsers$$anonfun$phrase$1

/* anonymous class */
    public class .anonfun.phrase._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Parsers.Parser apply()
        {
            return $outer.opt(new Serializable() {

                public final Parsers.Parser apply()
                {
                    Predef$ predef$ = Predef$.MODULE$;
                    return $outer.outer.regex((new StringOps("\\z")).r());
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final .anonfun.phrase._cls1 $outer;

                    public 
                    {
                        if(.anonfun.phrase._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.phrase._cls1.this;
                            super();
                            return;
                        }
                    }
            }
);
        }

        public RegexParsers scala$util$parsing$combinator$RegexParsers$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        public final RegexParsers $outer;

            public 
            {
                if(RegexParsers.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = RegexParsers.this;
                    super();
                    return;
                }
            }
    }

}
