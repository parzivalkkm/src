// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharMatcher.java

package com.google.common.base;

import java.util.Arrays;
import java.util.BitSet;

// Referenced classes of package com.google.common.base:
//            SmallCharMatcher, Predicate, Platform, Preconditions

public abstract class CharMatcher
    implements Predicate
{
    private static final class ForPredicate extends CharMatcher
    {

        public boolean matches(char c)
        {
            return predicate.apply(Character.valueOf(c));
        }

        public boolean apply(Character character)
        {
            return predicate.apply(Preconditions.checkNotNull(character));
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharMatcher.forPredicate(").append(predicate).append(")").toString();
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        private final Predicate predicate;

        ForPredicate(Predicate predicate)
        {
            this.predicate = (Predicate)Preconditions.checkNotNull(predicate);
        }
    }

    private static final class InRange extends FastMatcher
    {

        public boolean matches(char c)
        {
            return startInclusive <= c && c <= endInclusive;
        }

        void setBits(BitSet table)
        {
            table.set(startInclusive, endInclusive + 1);
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharMatcher.inRange('").append(CharMatcher.showCharacter(startInclusive)).append("', '").append(CharMatcher.showCharacter(endInclusive)).append("')").toString();
        }

        private final char startInclusive;
        private final char endInclusive;

        InRange(char startInclusive, char endInclusive)
        {
            Preconditions.checkArgument(endInclusive >= startInclusive);
            this.startInclusive = startInclusive;
            this.endInclusive = endInclusive;
        }
    }

    private static final class AnyOf extends CharMatcher
    {

        public boolean matches(char c)
        {
            return Arrays.binarySearch(chars, c) >= 0;
        }

        void setBits(BitSet table)
        {
            char ac[] = chars;
            int i = ac.length;
            for(int j = 0; j < i; j++)
            {
                char c = ac[j];
                table.set(c);
            }

        }

        public String toString()
        {
            StringBuilder description = new StringBuilder("CharMatcher.anyOf(\"");
            char ac[] = chars;
            int i = ac.length;
            for(int j = 0; j < i; j++)
            {
                char c = ac[j];
                description.append(CharMatcher.showCharacter(c));
            }

            description.append("\")");
            return description.toString();
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        private final char chars[];

        public AnyOf(CharSequence chars)
        {
            this.chars = chars.toString().toCharArray();
            Arrays.sort(this.chars);
        }
    }

    private static final class IsEither extends FastMatcher
    {

        public boolean matches(char c)
        {
            return c == match1 || c == match2;
        }

        void setBits(BitSet table)
        {
            table.set(match1);
            table.set(match2);
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharMatcher.anyOf(\"").append(CharMatcher.showCharacter(match1)).append(CharMatcher.showCharacter(match2)).append("\")").toString();
        }

        private final char match1;
        private final char match2;

        IsEither(char match1, char match2)
        {
            this.match1 = match1;
            this.match2 = match2;
        }
    }

    private static final class IsNot extends FastMatcher
    {

        public boolean matches(char c)
        {
            return c != match;
        }

        public CharMatcher and(CharMatcher other)
        {
            return other.matches(match) ? super.and(other) : other;
        }

        public CharMatcher or(CharMatcher other)
        {
            return ((CharMatcher) (other.matches(match) ? any() : this));
        }

        void setBits(BitSet table)
        {
            table.set(0, match);
            table.set(match + 1, 0x10000);
        }

        public CharMatcher negate()
        {
            return is(match);
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharMatcher.isNot('").append(CharMatcher.showCharacter(match)).append("')").toString();
        }

        private final char match;

        IsNot(char match)
        {
            this.match = match;
        }
    }

    private static final class Is extends FastMatcher
    {

        public boolean matches(char c)
        {
            return c == match;
        }

        public String replaceFrom(CharSequence sequence, char replacement)
        {
            return sequence.toString().replace(match, replacement);
        }

        public CharMatcher and(CharMatcher other)
        {
            return ((CharMatcher) (other.matches(match) ? this : none()));
        }

        public CharMatcher or(CharMatcher other)
        {
            return other.matches(match) ? other : super.or(other);
        }

        public CharMatcher negate()
        {
            return isNot(match);
        }

        void setBits(BitSet table)
        {
            table.set(match);
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharMatcher.is('").append(CharMatcher.showCharacter(match)).append("')").toString();
        }

        private final char match;

        Is(char match)
        {
            this.match = match;
        }
    }

    private static final class Or extends CharMatcher
    {

        void setBits(BitSet table)
        {
            first.setBits(table);
            second.setBits(table);
        }

        public boolean matches(char c)
        {
            return first.matches(c) || second.matches(c);
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharMatcher.or(").append(first).append(", ").append(second).append(")").toString();
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        final CharMatcher first;
        final CharMatcher second;

        Or(CharMatcher a, CharMatcher b)
        {
            first = (CharMatcher)Preconditions.checkNotNull(a);
            second = (CharMatcher)Preconditions.checkNotNull(b);
        }
    }

    private static final class And extends CharMatcher
    {

        public boolean matches(char c)
        {
            return first.matches(c) && second.matches(c);
        }

        void setBits(BitSet table)
        {
            BitSet tmp1 = new BitSet();
            first.setBits(tmp1);
            BitSet tmp2 = new BitSet();
            second.setBits(tmp2);
            tmp1.and(tmp2);
            table.or(tmp1);
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharMatcher.and(").append(first).append(", ").append(second).append(")").toString();
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        final CharMatcher first;
        final CharMatcher second;

        And(CharMatcher a, CharMatcher b)
        {
            first = (CharMatcher)Preconditions.checkNotNull(a);
            second = (CharMatcher)Preconditions.checkNotNull(b);
        }
    }

    private static class Negated extends CharMatcher
    {

        public boolean matches(char c)
        {
            return !original.matches(c);
        }

        public boolean matchesAllOf(CharSequence sequence)
        {
            return original.matchesNoneOf(sequence);
        }

        public boolean matchesNoneOf(CharSequence sequence)
        {
            return original.matchesAllOf(sequence);
        }

        public int countIn(CharSequence sequence)
        {
            return sequence.length() - original.countIn(sequence);
        }

        void setBits(BitSet table)
        {
            BitSet tmp = new BitSet();
            original.setBits(tmp);
            tmp.flip(0, 0x10000);
            table.or(tmp);
        }

        public CharMatcher negate()
        {
            return original;
        }

        public String toString()
        {
            return (new StringBuilder()).append(original).append(".negate()").toString();
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        final CharMatcher original;

        Negated(CharMatcher original)
        {
            this.original = (CharMatcher)Preconditions.checkNotNull(original);
        }
    }

    private static final class SingleWidth extends RangesMatcher
    {

        static final SingleWidth INSTANCE = new SingleWidth();


        private SingleWidth()
        {
            super("CharMatcher.singleWidth()", "\000\u05BE\u05D0\u05F3\u0600\u0750\u0E00\u1E00\u2100\uFB50\uFE70\uFF61".toCharArray(), "\u04F9\u05BE\u05EA\u05F4\u06FF\u077F\u0E7F\u20AF\u213A\uFDFF\uFEFF\uFFDC".toCharArray());
        }
    }

    private static final class Invisible extends RangesMatcher
    {

        private static final String RANGE_STARTS = "\000\177\255\u0600\u061C\u06DD\u070F\u08E2\u1680\u180E\u2000\u2028\u205F\u2066\u3000\uD800\uFEFF\uFFF9";
        private static final String RANGE_ENDS = " \240\255\u0605\u061C\u06DD\u070F\u08E2\u1680\u180E\u200F\u202F\u2064\u206F\u3000\uF8FF\uFEFF\uFFFB";
        static final Invisible INSTANCE = new Invisible();


        private Invisible()
        {
            super("CharMatcher.invisible()", "\000\177\255\u0600\u061C\u06DD\u070F\u08E2\u1680\u180E\u2000\u2028\u205F\u2066\u3000\uD800\uFEFF\uFFF9".toCharArray(), " \240\255\u0605\u061C\u06DD\u070F\u08E2\u1680\u180E\u200F\u202F\u2064\u206F\u3000\uF8FF\uFEFF\uFFFB".toCharArray());
        }
    }

    private static final class JavaIsoControl extends NamedFastMatcher
    {

        public boolean matches(char c)
        {
            return c <= '\037' || c >= '\177' && c <= '\237';
        }

        static final JavaIsoControl INSTANCE = new JavaIsoControl();


        private JavaIsoControl()
        {
            super("CharMatcher.javaIsoControl()");
        }
    }

    private static final class JavaLowerCase extends CharMatcher
    {

        public boolean matches(char c)
        {
            return Character.isLowerCase(c);
        }

        public String toString()
        {
            return "CharMatcher.javaLowerCase()";
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        static final JavaLowerCase INSTANCE = new JavaLowerCase();


        private JavaLowerCase()
        {
        }
    }

    private static final class JavaUpperCase extends CharMatcher
    {

        public boolean matches(char c)
        {
            return Character.isUpperCase(c);
        }

        public String toString()
        {
            return "CharMatcher.javaUpperCase()";
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        static final JavaUpperCase INSTANCE = new JavaUpperCase();


        private JavaUpperCase()
        {
        }
    }

    private static final class JavaLetterOrDigit extends CharMatcher
    {

        public boolean matches(char c)
        {
            return Character.isLetterOrDigit(c);
        }

        public String toString()
        {
            return "CharMatcher.javaLetterOrDigit()";
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        static final JavaLetterOrDigit INSTANCE = new JavaLetterOrDigit();


        private JavaLetterOrDigit()
        {
        }
    }

    private static final class JavaLetter extends CharMatcher
    {

        public boolean matches(char c)
        {
            return Character.isLetter(c);
        }

        public String toString()
        {
            return "CharMatcher.javaLetter()";
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        static final JavaLetter INSTANCE = new JavaLetter();


        private JavaLetter()
        {
        }
    }

    private static final class JavaDigit extends CharMatcher
    {

        public boolean matches(char c)
        {
            return Character.isDigit(c);
        }

        public String toString()
        {
            return "CharMatcher.javaDigit()";
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        static final JavaDigit INSTANCE = new JavaDigit();


        private JavaDigit()
        {
        }
    }

    private static final class Digit extends RangesMatcher
    {

        private static char[] zeroes()
        {
            return "0\u0660\u06F0\u07C0\u0966\u09E6\u0A66\u0AE6\u0B66\u0BE6\u0C66\u0CE6\u0D66\u0DE6\u0E50\u0ED0\u0F20\u1040\u1090\u17E0\u1810\u1946\u19D0\u1A80\u1A90\u1B50\u1BB0\u1C40\u1C50\uA620\uA8D0\uA900\uA9D0\uA9F0\uAA50\uABF0\uFF10".toCharArray();
        }

        private static char[] nines()
        {
            char nines[] = new char["0\u0660\u06F0\u07C0\u0966\u09E6\u0A66\u0AE6\u0B66\u0BE6\u0C66\u0CE6\u0D66\u0DE6\u0E50\u0ED0\u0F20\u1040\u1090\u17E0\u1810\u1946\u19D0\u1A80\u1A90\u1B50\u1BB0\u1C40\u1C50\uA620\uA8D0\uA900\uA9D0\uA9F0\uAA50\uABF0\uFF10".length()];
            for(int i = 0; i < "0\u0660\u06F0\u07C0\u0966\u09E6\u0A66\u0AE6\u0B66\u0BE6\u0C66\u0CE6\u0D66\u0DE6\u0E50\u0ED0\u0F20\u1040\u1090\u17E0\u1810\u1946\u19D0\u1A80\u1A90\u1B50\u1BB0\u1C40\u1C50\uA620\uA8D0\uA900\uA9D0\uA9F0\uAA50\uABF0\uFF10".length(); i++)
                nines[i] = (char)("0\u0660\u06F0\u07C0\u0966\u09E6\u0A66\u0AE6\u0B66\u0BE6\u0C66\u0CE6\u0D66\u0DE6\u0E50\u0ED0\u0F20\u1040\u1090\u17E0\u1810\u1946\u19D0\u1A80\u1A90\u1B50\u1BB0\u1C40\u1C50\uA620\uA8D0\uA900\uA9D0\uA9F0\uAA50\uABF0\uFF10".charAt(i) + 9);

            return nines;
        }

        private static final String ZEROES = "0\u0660\u06F0\u07C0\u0966\u09E6\u0A66\u0AE6\u0B66\u0BE6\u0C66\u0CE6\u0D66\u0DE6\u0E50\u0ED0\u0F20\u1040\u1090\u17E0\u1810\u1946\u19D0\u1A80\u1A90\u1B50\u1BB0\u1C40\u1C50\uA620\uA8D0\uA900\uA9D0\uA9F0\uAA50\uABF0\uFF10";
        static final Digit INSTANCE = new Digit();


        private Digit()
        {
            super("CharMatcher.digit()", zeroes(), nines());
        }
    }

    private static class RangesMatcher extends CharMatcher
    {

        public boolean matches(char c)
        {
            int index = Arrays.binarySearch(rangeStarts, c);
            if(index >= 0)
            {
                return true;
            } else
            {
                index = ~index - 1;
                return index >= 0 && c <= rangeEnds[index];
            }
        }

        public String toString()
        {
            return description;
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        private final String description;
        private final char rangeStarts[];
        private final char rangeEnds[];

        RangesMatcher(String description, char rangeStarts[], char rangeEnds[])
        {
            this.description = description;
            this.rangeStarts = rangeStarts;
            this.rangeEnds = rangeEnds;
            Preconditions.checkArgument(rangeStarts.length == rangeEnds.length);
            for(int i = 0; i < rangeStarts.length; i++)
            {
                Preconditions.checkArgument(rangeStarts[i] <= rangeEnds[i]);
                if(i + 1 < rangeStarts.length)
                    Preconditions.checkArgument(rangeEnds[i] < rangeStarts[i + 1]);
            }

        }
    }

    private static final class Ascii extends NamedFastMatcher
    {

        public boolean matches(char c)
        {
            return c <= '\177';
        }

        static final Ascii INSTANCE = new Ascii();


        Ascii()
        {
            super("CharMatcher.ascii()");
        }
    }

    private static final class BreakingWhitespace extends CharMatcher
    {

        public boolean matches(char c)
        {
            switch(c)
            {
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 32: // ' '
            case 133: 
            case 5760: 
            case 8232: 
            case 8233: 
            case 8287: 
            case 12288: 
                return true;

            case 8199: 
                return false;
            }
            return c >= '\u2000' && c <= '\u200A';
        }

        public String toString()
        {
            return "CharMatcher.breakingWhitespace()";
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        static final CharMatcher INSTANCE = new BreakingWhitespace();


        private BreakingWhitespace()
        {
        }
    }

    static final class Whitespace extends NamedFastMatcher
    {

        public boolean matches(char c)
        {
            return "\u2002\u3000\r\205\u200A\u2005\u2000\u3000\u2029\013\u3000\u2008\u2003\u205F\u3000\u1680\t \u2006\u2001\u202F\240\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000".charAt(0x6449bf0a * c >>> SHIFT) == c;
        }

        void setBits(BitSet table)
        {
            for(int i = 0; i < "\u2002\u3000\r\205\u200A\u2005\u2000\u3000\u2029\013\u3000\u2008\u2003\u205F\u3000\u1680\t \u2006\u2001\u202F\240\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000".length(); i++)
                table.set("\u2002\u3000\r\205\u200A\u2005\u2000\u3000\u2029\013\u3000\u2008\u2003\u205F\u3000\u1680\t \u2006\u2001\u202F\240\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000".charAt(i));

        }

        static final String TABLE = "\u2002\u3000\r\205\u200A\u2005\u2000\u3000\u2029\013\u3000\u2008\u2003\u205F\u3000\u1680\t \u2006\u2001\u202F\240\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000";
        static final int MULTIPLIER = 0x6449bf0a;
        static final int SHIFT = Integer.numberOfLeadingZeros("\u2002\u3000\r\205\u200A\u2005\u2000\u3000\u2029\013\u3000\u2008\u2003\u205F\u3000\u1680\t \u2006\u2001\u202F\240\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000".length() - 1);
        static final Whitespace INSTANCE = new Whitespace();


        Whitespace()
        {
            super("CharMatcher.whitespace()");
        }
    }

    private static final class None extends NamedFastMatcher
    {

        public boolean matches(char c)
        {
            return false;
        }

        public int indexIn(CharSequence sequence)
        {
            Preconditions.checkNotNull(sequence);
            return -1;
        }

        public int indexIn(CharSequence sequence, int start)
        {
            int length = sequence.length();
            Preconditions.checkPositionIndex(start, length);
            return -1;
        }

        public int lastIndexIn(CharSequence sequence)
        {
            Preconditions.checkNotNull(sequence);
            return -1;
        }

        public boolean matchesAllOf(CharSequence sequence)
        {
            return sequence.length() == 0;
        }

        public boolean matchesNoneOf(CharSequence sequence)
        {
            Preconditions.checkNotNull(sequence);
            return true;
        }

        public String removeFrom(CharSequence sequence)
        {
            return sequence.toString();
        }

        public String replaceFrom(CharSequence sequence, char replacement)
        {
            return sequence.toString();
        }

        public String replaceFrom(CharSequence sequence, CharSequence replacement)
        {
            Preconditions.checkNotNull(replacement);
            return sequence.toString();
        }

        public String collapseFrom(CharSequence sequence, char replacement)
        {
            return sequence.toString();
        }

        public String trimFrom(CharSequence sequence)
        {
            return sequence.toString();
        }

        public String trimLeadingFrom(CharSequence sequence)
        {
            return sequence.toString();
        }

        public String trimTrailingFrom(CharSequence sequence)
        {
            return sequence.toString();
        }

        public int countIn(CharSequence sequence)
        {
            Preconditions.checkNotNull(sequence);
            return 0;
        }

        public CharMatcher and(CharMatcher other)
        {
            Preconditions.checkNotNull(other);
            return this;
        }

        public CharMatcher or(CharMatcher other)
        {
            return (CharMatcher)Preconditions.checkNotNull(other);
        }

        public CharMatcher negate()
        {
            return any();
        }

        static final None INSTANCE = new None();


        private None()
        {
            super("CharMatcher.none()");
        }
    }

    private static final class Any extends NamedFastMatcher
    {

        public boolean matches(char c)
        {
            return true;
        }

        public int indexIn(CharSequence sequence)
        {
            return sequence.length() != 0 ? 0 : -1;
        }

        public int indexIn(CharSequence sequence, int start)
        {
            int length = sequence.length();
            Preconditions.checkPositionIndex(start, length);
            return start != length ? start : -1;
        }

        public int lastIndexIn(CharSequence sequence)
        {
            return sequence.length() - 1;
        }

        public boolean matchesAllOf(CharSequence sequence)
        {
            Preconditions.checkNotNull(sequence);
            return true;
        }

        public boolean matchesNoneOf(CharSequence sequence)
        {
            return sequence.length() == 0;
        }

        public String removeFrom(CharSequence sequence)
        {
            Preconditions.checkNotNull(sequence);
            return "";
        }

        public String replaceFrom(CharSequence sequence, char replacement)
        {
            char array[] = new char[sequence.length()];
            Arrays.fill(array, replacement);
            return new String(array);
        }

        public String replaceFrom(CharSequence sequence, CharSequence replacement)
        {
            StringBuilder result = new StringBuilder(sequence.length() * replacement.length());
            for(int i = 0; i < sequence.length(); i++)
                result.append(replacement);

            return result.toString();
        }

        public String collapseFrom(CharSequence sequence, char replacement)
        {
            return sequence.length() != 0 ? String.valueOf(replacement) : "";
        }

        public String trimFrom(CharSequence sequence)
        {
            Preconditions.checkNotNull(sequence);
            return "";
        }

        public int countIn(CharSequence sequence)
        {
            return sequence.length();
        }

        public CharMatcher and(CharMatcher other)
        {
            return (CharMatcher)Preconditions.checkNotNull(other);
        }

        public CharMatcher or(CharMatcher other)
        {
            Preconditions.checkNotNull(other);
            return this;
        }

        public CharMatcher negate()
        {
            return none();
        }

        static final Any INSTANCE = new Any();


        private Any()
        {
            super("CharMatcher.any()");
        }
    }

    private static final class BitSetMatcher extends NamedFastMatcher
    {

        public boolean matches(char c)
        {
            return table.get(c);
        }

        void setBits(BitSet bitSet)
        {
            bitSet.or(table);
        }

        private final BitSet table;

        private BitSetMatcher(BitSet table, String description)
        {
            super(description);
            if(table.length() + 64 < table.size())
                table = (BitSet)table.clone();
            this.table = table;
        }

    }

    static class NegatedFastMatcher extends Negated
    {

        public final CharMatcher precomputed()
        {
            return this;
        }

        NegatedFastMatcher(CharMatcher original)
        {
            super(original);
        }
    }

    static abstract class NamedFastMatcher extends FastMatcher
    {

        public final String toString()
        {
            return description;
        }

        private final String description;

        NamedFastMatcher(String description)
        {
            this.description = (String)Preconditions.checkNotNull(description);
        }
    }

    static abstract class FastMatcher extends CharMatcher
    {

        public final CharMatcher precomputed()
        {
            return this;
        }

        public CharMatcher negate()
        {
            return new NegatedFastMatcher(this);
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Character)obj);
        }

        FastMatcher()
        {
        }
    }


    public static CharMatcher any()
    {
        return Any.INSTANCE;
    }

    public static CharMatcher none()
    {
        return None.INSTANCE;
    }

    public static CharMatcher whitespace()
    {
        return Whitespace.INSTANCE;
    }

    public static CharMatcher breakingWhitespace()
    {
        return BreakingWhitespace.INSTANCE;
    }

    public static CharMatcher ascii()
    {
        return Ascii.INSTANCE;
    }

    /**
     * @deprecated Method digit is deprecated
     */

    public static CharMatcher digit()
    {
        return Digit.INSTANCE;
    }

    /**
     * @deprecated Method javaDigit is deprecated
     */

    public static CharMatcher javaDigit()
    {
        return JavaDigit.INSTANCE;
    }

    /**
     * @deprecated Method javaLetter is deprecated
     */

    public static CharMatcher javaLetter()
    {
        return JavaLetter.INSTANCE;
    }

    /**
     * @deprecated Method javaLetterOrDigit is deprecated
     */

    public static CharMatcher javaLetterOrDigit()
    {
        return JavaLetterOrDigit.INSTANCE;
    }

    /**
     * @deprecated Method javaUpperCase is deprecated
     */

    public static CharMatcher javaUpperCase()
    {
        return JavaUpperCase.INSTANCE;
    }

    /**
     * @deprecated Method javaLowerCase is deprecated
     */

    public static CharMatcher javaLowerCase()
    {
        return JavaLowerCase.INSTANCE;
    }

    public static CharMatcher javaIsoControl()
    {
        return JavaIsoControl.INSTANCE;
    }

    /**
     * @deprecated Method invisible is deprecated
     */

    public static CharMatcher invisible()
    {
        return Invisible.INSTANCE;
    }

    /**
     * @deprecated Method singleWidth is deprecated
     */

    public static CharMatcher singleWidth()
    {
        return SingleWidth.INSTANCE;
    }

    public static CharMatcher is(char match)
    {
        return new Is(match);
    }

    public static CharMatcher isNot(char match)
    {
        return new IsNot(match);
    }

    public static CharMatcher anyOf(CharSequence sequence)
    {
        switch(sequence.length())
        {
        case 0: // '\0'
            return none();

        case 1: // '\001'
            return is(sequence.charAt(0));

        case 2: // '\002'
            return isEither(sequence.charAt(0), sequence.charAt(1));
        }
        return new AnyOf(sequence);
    }

    public static CharMatcher noneOf(CharSequence sequence)
    {
        return anyOf(sequence).negate();
    }

    public static CharMatcher inRange(char startInclusive, char endInclusive)
    {
        return new InRange(startInclusive, endInclusive);
    }

    public static CharMatcher forPredicate(Predicate predicate)
    {
        return ((CharMatcher) ((predicate instanceof CharMatcher) ? (CharMatcher)predicate : new ForPredicate(predicate)));
    }

    protected CharMatcher()
    {
    }

    public abstract boolean matches(char c);

    public CharMatcher negate()
    {
        return new Negated(this);
    }

    public CharMatcher and(CharMatcher other)
    {
        return new And(this, other);
    }

    public CharMatcher or(CharMatcher other)
    {
        return new Or(this, other);
    }

    public CharMatcher precomputed()
    {
        return Platform.precomputeCharMatcher(this);
    }

    CharMatcher precomputedInternal()
    {
        BitSet table = new BitSet();
        setBits(table);
        int totalCharacters = table.cardinality();
        if(totalCharacters * 2 <= 0x10000)
        {
            return precomputedPositive(totalCharacters, table, toString());
        } else
        {
            table.flip(0, 0x10000);
            int negatedCharacters = 0x10000 - totalCharacters;
            String suffix = ".negate()";
            String description = toString();
            String negatedDescription = description.endsWith(suffix) ? description.substring(0, description.length() - suffix.length()) : (new StringBuilder()).append(description).append(suffix).toString();
            return new NegatedFastMatcher(description) {

                public String toString()
                {
                    return description;
                }

                final String val$description;
                final CharMatcher this$0;

            
            {
                this.this$0 = CharMatcher.this;
                description = s;
                super(original);
            }
            }
;
        }
    }

    private static CharMatcher precomputedPositive(int totalCharacters, BitSet table, String description)
    {
        switch(totalCharacters)
        {
        case 0: // '\0'
            return none();

        case 1: // '\001'
            return is((char)table.nextSetBit(0));

        case 2: // '\002'
            char c1 = (char)table.nextSetBit(0);
            char c2 = (char)table.nextSetBit(c1 + 1);
            return isEither(c1, c2);
        }
        return ((CharMatcher) (isSmall(totalCharacters, table.length()) ? SmallCharMatcher.from(table, description) : new BitSetMatcher(table, description)));
    }

    private static boolean isSmall(int totalCharacters, int tableLength)
    {
        return totalCharacters <= 1023 && tableLength > totalCharacters * 4 * 16;
    }

    void setBits(BitSet table)
    {
        for(int c = 65535; c >= 0; c--)
            if(matches((char)c))
                table.set(c);

    }

    public boolean matchesAnyOf(CharSequence sequence)
    {
        return !matchesNoneOf(sequence);
    }

    public boolean matchesAllOf(CharSequence sequence)
    {
        for(int i = sequence.length() - 1; i >= 0; i--)
            if(!matches(sequence.charAt(i)))
                return false;

        return true;
    }

    public boolean matchesNoneOf(CharSequence sequence)
    {
        return indexIn(sequence) == -1;
    }

    public int indexIn(CharSequence sequence)
    {
        return indexIn(sequence, 0);
    }

    public int indexIn(CharSequence sequence, int start)
    {
        int length = sequence.length();
        Preconditions.checkPositionIndex(start, length);
        for(int i = start; i < length; i++)
            if(matches(sequence.charAt(i)))
                return i;

        return -1;
    }

    public int lastIndexIn(CharSequence sequence)
    {
        for(int i = sequence.length() - 1; i >= 0; i--)
            if(matches(sequence.charAt(i)))
                return i;

        return -1;
    }

    public int countIn(CharSequence sequence)
    {
        int count = 0;
        for(int i = 0; i < sequence.length(); i++)
            if(matches(sequence.charAt(i)))
                count++;

        return count;
    }

    public String removeFrom(CharSequence sequence)
    {
        String string = sequence.toString();
        int pos = indexIn(string);
        if(pos == -1)
            return string;
        char chars[] = string.toCharArray();
        int spread = 1;
label0:
        do
        {
            pos++;
            do
            {
                if(pos == chars.length)
                    break label0;
                if(matches(chars[pos]))
                    break;
                chars[pos - spread] = chars[pos];
                pos++;
            } while(true);
            spread++;
        } while(true);
        return new String(chars, 0, pos - spread);
    }

    public String retainFrom(CharSequence sequence)
    {
        return negate().removeFrom(sequence);
    }

    public String replaceFrom(CharSequence sequence, char replacement)
    {
        String string = sequence.toString();
        int pos = indexIn(string);
        if(pos == -1)
            return string;
        char chars[] = string.toCharArray();
        chars[pos] = replacement;
        for(int i = pos + 1; i < chars.length; i++)
            if(matches(chars[i]))
                chars[i] = replacement;

        return new String(chars);
    }

    public String replaceFrom(CharSequence sequence, CharSequence replacement)
    {
        int replacementLen = replacement.length();
        if(replacementLen == 0)
            return removeFrom(sequence);
        if(replacementLen == 1)
            return replaceFrom(sequence, replacement.charAt(0));
        String string = sequence.toString();
        int pos = indexIn(string);
        if(pos == -1)
            return string;
        int len = string.length();
        StringBuilder buf = new StringBuilder((len * 3) / 2 + 16);
        int oldpos = 0;
        do
        {
            buf.append(string, oldpos, pos);
            buf.append(replacement);
            oldpos = pos + 1;
            pos = indexIn(string, oldpos);
        } while(pos != -1);
        buf.append(string, oldpos, len);
        return buf.toString();
    }

    public String trimFrom(CharSequence sequence)
    {
        int len = sequence.length();
        int first;
        for(first = 0; first < len && matches(sequence.charAt(first)); first++);
        int last;
        for(last = len - 1; last > first && matches(sequence.charAt(last)); last--);
        return sequence.subSequence(first, last + 1).toString();
    }

    public String trimLeadingFrom(CharSequence sequence)
    {
        int len = sequence.length();
        for(int first = 0; first < len; first++)
            if(!matches(sequence.charAt(first)))
                return sequence.subSequence(first, len).toString();

        return "";
    }

    public String trimTrailingFrom(CharSequence sequence)
    {
        int len = sequence.length();
        for(int last = len - 1; last >= 0; last--)
            if(!matches(sequence.charAt(last)))
                return sequence.subSequence(0, last + 1).toString();

        return "";
    }

    public String collapseFrom(CharSequence sequence, char replacement)
    {
        int len = sequence.length();
        for(int i = 0; i < len; i++)
        {
            char c = sequence.charAt(i);
            if(!matches(c))
                continue;
            if(c == replacement && (i == len - 1 || !matches(sequence.charAt(i + 1))))
            {
                i++;
            } else
            {
                StringBuilder builder = (new StringBuilder(len)).append(sequence, 0, i).append(replacement);
                return finishCollapseFrom(sequence, i + 1, len, replacement, builder, true);
            }
        }

        return sequence.toString();
    }

    public String trimAndCollapseFrom(CharSequence sequence, char replacement)
    {
        int len = sequence.length();
        int first = 0;
        int last = len - 1;
        for(; first < len && matches(sequence.charAt(first)); first++);
        for(; last > first && matches(sequence.charAt(last)); last--);
        return first != 0 || last != len - 1 ? finishCollapseFrom(sequence, first, last + 1, replacement, new StringBuilder((last + 1) - first), false) : collapseFrom(sequence, replacement);
    }

    private String finishCollapseFrom(CharSequence sequence, int start, int end, char replacement, StringBuilder builder, boolean inMatchingGroup)
    {
        for(int i = start; i < end; i++)
        {
            char c = sequence.charAt(i);
            if(matches(c))
            {
                if(!inMatchingGroup)
                {
                    builder.append(replacement);
                    inMatchingGroup = true;
                }
            } else
            {
                builder.append(c);
                inMatchingGroup = false;
            }
        }

        return builder.toString();
    }

    /**
     * @deprecated Method apply is deprecated
     */

    public boolean apply(Character character)
    {
        return matches(character.charValue());
    }

    public String toString()
    {
        return super.toString();
    }

    private static String showCharacter(char c)
    {
        String hex = "0123456789ABCDEF";
        char tmp[] = {
            '\\', 'u', '\0', '\0', '\0', '\0'
        };
        for(int i = 0; i < 4; i++)
        {
            tmp[5 - i] = hex.charAt(c & 0xf);
            c >>= '\004';
        }

        return String.copyValueOf(tmp);
    }

    private static IsEither isEither(char c1, char c2)
    {
        return new IsEither(c1, c2);
    }

    public volatile boolean apply(Object obj)
    {
        return apply((Character)obj);
    }

    private static final int DISTINCT_CHARS = 0x10000;

}
