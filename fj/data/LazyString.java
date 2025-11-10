// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyString.java

package fj.data;

import fj.*;
import fj.function.Booleans;
import fj.function.Characters;
import java.util.regex.Pattern;

// Referenced classes of package fj.data:
//            Stream, Option

public final class LazyString
    implements CharSequence
{

    private LazyString(Stream s)
    {
        this.s = s;
    }

    public static LazyString str(String s)
    {
        return new LazyString(Stream.unfold(new F() {

            public Option f(P2 o)
            {
                String s = (String)o._1();
                int n = ((Integer)o._2()).intValue();
                Option none = Option.none();
                return s.length() > n ? Option.some(P.p(Character.valueOf(s.charAt(n)), P.p(s, Integer.valueOf(n + 1)))) : none;
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

        }
, P.p(s, Integer.valueOf(0))));
    }

    public static LazyString fromStream(Stream s)
    {
        return new LazyString(s);
    }

    public Stream toStream()
    {
        return s;
    }

    public int length()
    {
        return s.length();
    }

    public char charAt(int index)
    {
        return ((Character)s.index(index)).charValue();
    }

    public CharSequence subSequence(int start, int end)
    {
        return fromStream(s.drop(start).take(end - start));
    }

    public String toString()
    {
        return (new StringBuilder(this)).toString();
    }

    public LazyString append(LazyString cs)
    {
        return fromStream(s.append(cs.s));
    }

    public LazyString append(String s)
    {
        return append(str(s));
    }

    public boolean contains(LazyString cs)
    {
        return Booleans.or(s.tails().map(Function.compose((F)startsWith().f(cs), fromStream)));
    }

    public boolean endsWith(LazyString cs)
    {
        return reverse().startsWith(cs.reverse());
    }

    public boolean startsWith(LazyString cs)
    {
        return cs.isEmpty() || !isEmpty() && Equal.charEqual.eq(Character.valueOf(head()), Character.valueOf(cs.head())) && tail().startsWith(cs.tail());
    }

    public static F startsWith()
    {
        return Function.curry(new F2() {

            public Boolean f(LazyString needle, LazyString haystack)
            {
                return Boolean.valueOf(haystack.startsWith(needle));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((LazyString)obj, (LazyString)obj1);
            }

        }
);
    }

    public char head()
    {
        return ((Character)s.head()).charValue();
    }

    public LazyString tail()
    {
        return fromStream((Stream)s.tail()._1());
    }

    public boolean isEmpty()
    {
        return s.isEmpty();
    }

    public LazyString reverse()
    {
        return fromStream(s.reverse());
    }

    public Option indexOf(char c)
    {
        return s.indexOf(Equal.charEqual.eq(Character.valueOf(c)));
    }

    public Option indexOf(LazyString cs)
    {
        return s.substreams().indexOf(eqS.eq(cs.s));
    }

    public boolean matches(String regex)
    {
        return Pattern.matches(regex, this);
    }

    public Stream split(final F p)
    {
        Stream findIt = s.dropWhile(p);
        final P2 ws = findIt.split(p);
        return findIt.isEmpty() ? Stream.nil() : Stream.cons(fromStream((Stream)ws._1()), new P1() {

            public Stream _1()
            {
                return LazyString.fromStream((Stream)ws._2()).split(p);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final P2 val$ws;
            final F val$p;
            final LazyString this$0;

            
            {
                this.this$0 = LazyString.this;
                ws = p2;
                p = f;
                super();
            }
        }
);
    }

    public Stream split(char c)
    {
        return split(Equal.charEqual.eq(Character.valueOf(c)));
    }

    public Stream words()
    {
        return split(Characters.isSpaceChar);
    }

    public Stream lines()
    {
        return split('\n');
    }

    public static LazyString unlines(Stream str)
    {
        return fromStream(Stream.join(str.intersperse(str("\n")).map(toStream)));
    }

    public static LazyString unwords(Stream str)
    {
        return fromStream(Stream.join(str.intersperse(str(" ")).map(toStream)));
    }

    private final Stream s;
    public static final LazyString empty = str("");
    public static final F toStream = new F() {

        public Stream f(LazyString string)
        {
            return string.toStream();
        }

        public volatile Object f(Object obj)
        {
            return f((LazyString)obj);
        }

    }
;
    public static final F toString = new F() {

        public String f(LazyString string)
        {
            return string.toString();
        }

        public volatile Object f(Object obj)
        {
            return f((LazyString)obj);
        }

    }
;
    public static final F fromStream = new F() {

        public LazyString f(Stream s)
        {
            return LazyString.fromStream(s);
        }

        public volatile Object f(Object obj)
        {
            return f((Stream)obj);
        }

    }
;
    private static final Equal eqS;

    static 
    {
        eqS = Equal.streamEqual(Equal.charEqual);
    }
}
