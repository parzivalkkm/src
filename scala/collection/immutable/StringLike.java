// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringLike.scala

package scala.collection.immutable;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.regex.PatternSyntaxException;
import scala.Predef$;
import scala.Serializable;
import scala.collection.*;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.math.Ordered;
import scala.reflect.ClassTag;
import scala.runtime.*;
import scala.util.matching.Regex;

// Referenced classes of package scala.collection.immutable:
//            WrappedString

public interface StringLike
    extends IndexedSeqOptimized, Ordered
{

    public abstract Builder newBuilder();

    public abstract char apply(int i);

    public abstract int length();

    public abstract String mkString();

    public abstract Object slice(int i, int j);

    public abstract String $times(int i);

    public abstract int compare(String s);

    public abstract String stripLineEnd();

    public abstract Iterator linesWithSeparators();

    public abstract Iterator lines();

    public abstract Iterator linesIterator();

    public abstract String capitalize();

    public abstract String stripPrefix(String s);

    public abstract String stripSuffix(String s);

    public abstract String replaceAllLiterally(String s, String s1);

    public abstract String stripMargin(char c);

    public abstract String stripMargin();

    public abstract String[] split(char c)
        throws PatternSyntaxException;

    public abstract String[] split(char ac[])
        throws PatternSyntaxException;

    public abstract Regex r();

    public abstract Regex r(Seq seq);

    public abstract boolean toBoolean();

    public abstract byte toByte();

    public abstract short toShort();

    public abstract int toInt();

    public abstract long toLong();

    public abstract float toFloat();

    public abstract double toDouble();

    public abstract Object toArray(ClassTag classtag);

    public abstract String format(Seq seq);

    public abstract String formatLocal(Locale locale, Seq seq);

    // Unreferenced inner class scala/collection/immutable/StringLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private String str()
        {
            return str;
        }

        private int len()
        {
            return len;
        }

        private int index()
        {
            return index;
        }

        private void index_$eq(int x$1)
        {
            index = x$1;
        }

        public boolean hasNext()
        {
            return index() < len();
        }

        public String next()
        {
            if(index() >= len())
                throw new NoSuchElementException("next on empty iterator");
            int start = index();
            for(; index() < len() && !class.scala.collection.immutable.StringLike..isLineBreak($outer, $outer.apply(index())); index_$eq(index() + 1));
            index_$eq(index() + 1);
            int i = index();
            Predef$ predef$ = Predef$.MODULE$;
            return str().substring(start, RichInt$.MODULE$.min$extension(i, len()));
        }

        public volatile Object next()
        {
            return next();
        }

        private final String str;
        private final int len;
        private int index;
        private final StringLike $outer;

            public 
            {
                if(StringLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StringLike.this;
                    super();
                    str = toString();
                    len = str().length();
                    index = 0;
                    return;
                }
            }

        private class class
        {

            public static char apply(StringLike $this, int n)
            {
                return $this.toString().charAt(n);
            }

            public static int length(StringLike $this)
            {
                return $this.toString().length();
            }

            public static String mkString(StringLike $this)
            {
                return $this.toString();
            }

            public static Object slice(StringLike $this, int from, int until)
            {
                int start;
                int end;
                Predef$ predef$ = Predef$.MODULE$;
                start = RichInt$.MODULE$.max$extension(from, 0);
                Predef$ predef$1 = Predef$.MODULE$;
                end = RichInt$.MODULE$.min$extension(until, $this.length());
                if(start < end) goto _L2; else goto _L1
_L1:
                $this.newBuilder().result();
                  goto _L3
_L2:
                String s;
                s = $this.toString().substring(start, end);
                Predef$ predef$2 = Predef$.MODULE$;
                ((Builder)$this.newBuilder().$plus$plus$eq(new StringOps(s))).result();
_L3:
                return;
            }

            public static String $times(StringLike $this, int n)
            {
                StringBuilder buf = new StringBuilder();
                Predef$ predef$ = Predef$.MODULE$;
                Range$ range$ = Range$.MODULE$;
                Serializable serializable;
                Range range;
                Range range1 = new Range(0, n, 1);
                serializable = $this. new Serializable(buf) {

                    public final StringBuilder apply(int i)
                    {
                        return buf$1.append($outer.toString());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    public final StringLike $outer;
                    public final StringBuilder buf$1;

            public 
            {
                if(StringLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StringLike.this;
                    this.buf$1 = buf$1;
                    super();
                    return;
                }
            }
                }
;
                range = range1;
                if(range1.validateRangeBoundaries(serializable))
                {
                    int i1 = range.start();
                    int terminal1 = range.terminalElement();
                    int step1 = range.step();
                    for(; i1 != terminal1; i1 += step1)
                        buf.append($this.toString());

                }
                return buf.toString();
            }

            public static int compare(StringLike $this, String other)
            {
                return $this.toString().compareTo(other);
            }

            public static boolean scala$collection$immutable$StringLike$$isLineBreak(StringLike $this, char c)
            {
                return c == StringLike$.MODULE$.scala$collection$immutable$StringLike$$LF() || c == StringLike$.MODULE$.scala$collection$immutable$StringLike$$FF();
            }

            public static String stripLineEnd(StringLike $this)
            {
                int len = $this.toString().length();
                char last;
                return len != 0 ? scala$collection$immutable$StringLike$$isLineBreak($this, last = $this.apply(len - 1)) ? $this.toString().substring(0, last != StringLike$.MODULE$.scala$collection$immutable$StringLike$$LF() || len < 2 || $this.apply(len - 2) != StringLike$.MODULE$.scala$collection$immutable$StringLike$$CR() ? len - 1 : len - 2) : $this.toString() : $this.toString();
            }

            public static Iterator linesWithSeparators(StringLike $this)
            {
                return $this. new AbstractIterator()     public class .anon._cls1 extends AbstractIterator
    {

        private String str()
        {
            return str;
        }

        private int len()
        {
            return len;
        }

        private int index()
        {
            return index;
        }

        private void index_$eq(int x$1)
        {
            index = x$1;
        }

        public boolean hasNext()
        {
            return index() < len();
        }

        public String next()
        {
            if(index() >= len())
                throw new NoSuchElementException("next on empty iterator");
            int start = index();
            for(; index() < len() && !class.scala.collection.immutable.StringLike..isLineBreak($outer, $outer.apply(index())); index_$eq(index() + 1));
            index_$eq(index() + 1);
            int i = index();
            Predef$ predef$ = Predef$.MODULE$;
            return str().substring(start, RichInt$.MODULE$.min$extension(i, len()));
        }

        public volatile Object next()
        {
            return next();
        }

        private final String str;
        private final int len;
        private int index;
        private final StringLike $outer;

            public 
            {
                if(StringLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StringLike.this;
                    super();
                    str = toString();
                    len = str().length();
                    index = 0;
                    return;
                }
            }
;
            }

            public static Iterator lines(StringLike $this)
            {
                return $this.linesWithSeparators().map($this. new Serializable() {

                    public final String apply(String line)
                    {
                        return (new WrappedString(line)).stripLineEnd();
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((String)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public static Iterator linesIterator(StringLike $this)
            {
                return $this.linesWithSeparators().map($this. new Serializable() {

                    public final String apply(String line)
                    {
                        return (new WrappedString(line)).stripLineEnd();
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((String)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public static String capitalize(StringLike $this)
            {
                if($this.toString() != null) goto _L2; else goto _L1
_L1:
                null;
                  goto _L3
_L2:
                if($this.toString().length() != 0) goto _L5; else goto _L4
_L4:
                "";
                  goto _L3
_L5:
                char chars[];
                chars = $this.toString().toCharArray();
                char c = chars[0];
                Predef$ predef$ = Predef$.MODULE$;
                chars[0] = RichChar$.MODULE$.toUpper$extension(c);
                new String(chars);
_L3:
                return;
            }

            public static String stripPrefix(StringLike $this, String prefix)
            {
                return $this.toString().startsWith(prefix) ? $this.toString().substring(prefix.length()) : $this.toString();
            }

            public static String stripSuffix(StringLike $this, String suffix)
            {
                return $this.toString().endsWith(suffix) ? $this.toString().substring(0, $this.toString().length() - suffix.length()) : $this.toString();
            }

            public static String replaceAllLiterally(StringLike $this, String literal, String replacement)
            {
                String arg1 = Pattern.quote(literal);
                String arg2 = Matcher.quoteReplacement(replacement);
                return $this.toString().replaceAll(arg1, arg2);
            }

            public static String stripMargin(StringLike $this, char marginChar)
            {
                StringBuilder buf = new StringBuilder();
                $this.linesWithSeparators().foreach($this. new Serializable(buf, marginChar) {

                    public final StringBuilder apply(String line)
                    {
                        int len = line.length();
                        int index;
                        for(index = 0; index < len && line.charAt(index) <= ' '; index++);
                        return buf$2.append(index >= len || line.charAt(index) != marginChar$1 ? line : line.substring(index + 1));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((String)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final StringBuilder buf$2;
                    private final char marginChar$1;

            public 
            {
                this.buf$2 = buf$2;
                this.marginChar$1 = marginChar$1;
                super();
            }
                }
);
                return buf.toString();
            }

            public static String stripMargin(StringLike $this)
            {
                return $this.stripMargin('|');
            }

            public static String scala$collection$immutable$StringLike$$escape(StringLike $this, char ch)
            {
                return (new StringBuilder()).append("\\Q").append(BoxesRunTime.boxToCharacter(ch)).append("\\E").toString();
            }

            public static String[] split(StringLike $this, char separator)
                throws PatternSyntaxException
            {
                return $this.toString().split(scala$collection$immutable$StringLike$$escape($this, separator));
            }

            public static String[] split(StringLike $this, char separators[])
                throws PatternSyntaxException
            {
                String re = (new StringBuilder()).append((String)Predef$.MODULE$.charArrayOps(separators).foldLeft("[", $this. new Serializable() {

                    public final String apply(String x$1, char x$2)
                    {
                        return (new StringBuilder()).append(x$1).append(class.scala.collection.immutable.StringLike..escape($outer, x$2)).toString();
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply((String)v1, BoxesRunTime.unboxToChar(v2));
                    }

                    public static final long serialVersionUID = 0L;
                    private final StringLike $outer;

            public 
            {
                if(StringLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StringLike.this;
                    super();
                    return;
                }
            }
                }
)).append("]").toString();
                return $this.toString().split(re);
            }

            public static Regex r(StringLike $this)
            {
                return $this.r(Nil$.MODULE$);
            }

            public static Regex r(StringLike $this, Seq groupNames)
            {
                return new Regex($this.toString(), groupNames);
            }

            public static boolean toBoolean(StringLike $this)
            {
                return parseBoolean($this, $this.toString());
            }

            public static byte toByte(StringLike $this)
            {
                return Byte.parseByte($this.toString());
            }

            public static short toShort(StringLike $this)
            {
                return Short.parseShort($this.toString());
            }

            public static int toInt(StringLike $this)
            {
                return Integer.parseInt($this.toString());
            }

            public static long toLong(StringLike $this)
            {
                return Long.parseLong($this.toString());
            }

            public static float toFloat(StringLike $this)
            {
                return Float.parseFloat($this.toString());
            }

            public static double toDouble(StringLike $this)
            {
                return Double.parseDouble($this.toString());
            }

            private static boolean parseBoolean(StringLike $this, String s)
            {
                String s1;
                if(s == null)
                    throw new IllegalArgumentException("For input string: \"null\"");
                s1 = s.toLowerCase();
                "true";
                if("true" != null)
                    break MISSING_BLOCK_LABEL_35;
                JVM INSTR pop ;
                if(s1 != null)
                    break MISSING_BLOCK_LABEL_47;
                break MISSING_BLOCK_LABEL_42;
                s1;
                equals();
                JVM INSTR ifeq 47;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_42;
_L2:
                break MISSING_BLOCK_LABEL_47;
                boolean flag;
                flag = true;
                break MISSING_BLOCK_LABEL_71;
                "false";
                if("false" != null)
                    break MISSING_BLOCK_LABEL_62;
                JVM INSTR pop ;
                if(s1 != null)
                    break MISSING_BLOCK_LABEL_73;
                break MISSING_BLOCK_LABEL_69;
                s1;
                equals();
                JVM INSTR ifeq 73;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_69;
_L4:
                break MISSING_BLOCK_LABEL_73;
                flag = false;
                return flag;
                throw new IllegalArgumentException((new StringBuilder()).append("For input string: \"").append(s).append("\"").toString());
            }

            public static Object toArray(StringLike $this, ClassTag evidence$1)
            {
                return $this.toString().toCharArray();
            }

            public static Object scala$collection$immutable$StringLike$$unwrapArg(StringLike $this, Object arg)
            {
                Object obj;
                if(arg instanceof ScalaNumber)
                {
                    ScalaNumber scalanumber = (ScalaNumber)arg;
                    obj = scalanumber.underlying();
                } else
                {
                    obj = arg;
                }
                return obj;
            }

            public static String format(StringLike $this, Seq args)
            {
                return String.format($this.toString(), (Object[])((TraversableOnce)args.map($this. new Serializable() {

                    public final Object apply(Object arg)
                    {
                        return class.scala.collection.immutable.StringLike..unwrapArg($outer, arg);
                    }

                    public static final long serialVersionUID = 0L;
                    private final StringLike $outer;

            public 
            {
                if(StringLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StringLike.this;
                    super();
                    return;
                }
            }
                }
, Seq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.AnyRef()));
            }

            public static String formatLocal(StringLike $this, Locale l, Seq args)
            {
                return String.format(l, $this.toString(), (Object[])((TraversableOnce)args.map($this. new Serializable() {

                    public final Object apply(Object arg)
                    {
                        return class.scala.collection.immutable.StringLike..unwrapArg($outer, arg);
                    }

                    public static final long serialVersionUID = 0L;
                    private final StringLike $outer;

            public 
            {
                if(StringLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StringLike.this;
                    super();
                    return;
                }
            }
                }
, Seq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.AnyRef()));
            }

            public static void $init$(StringLike stringlike)
            {
            }
        }

    }

}
