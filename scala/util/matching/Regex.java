// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Regex.scala

package scala.util.matching;

import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.*;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.util.matching:
//            Regex$, UnanchoredRegex

public class Regex
    implements Serializable
{
    public static class Match
        implements MatchData
    {

        private int[] starts$lzycompute()
        {
            Match match = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 1) == 0)
            {
                Predef$ predef$ = Predef$.MODULE$;
                starts = (int[])((TraversableOnce)RichInt$.MODULE$.to$extension0(0, groupCount()).map(new Serializable() {

                    public final int apply(int x$1)
                    {
                        return $outer.matcher.start(x$1);
                    }

                    public int apply$mcII$sp(int x$1)
                    {
                        return $outer.matcher.start(x$1);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1)));
                    }

                    public static final long serialVersionUID = 0L;
                    public final Match $outer;

                public 
                {
                    if(Match.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Match.this;
                        super();
                        return;
                    }
                }
                }
, IndexedSeq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.Int());
                bitmap$0 = (byte)(bitmap$0 | 1);
            }
            this;
            JVM INSTR monitorexit ;
            return starts;
            match;
            JVM INSTR monitorexit ;
            throw ;
        }

        private int[] ends$lzycompute()
        {
            Match match = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 2) == 0)
            {
                Predef$ predef$ = Predef$.MODULE$;
                ends = (int[])((TraversableOnce)RichInt$.MODULE$.to$extension0(0, groupCount()).map(new Serializable() {

                    public final int apply(int x$1)
                    {
                        return $outer.matcher.end(x$1);
                    }

                    public int apply$mcII$sp(int x$1)
                    {
                        return $outer.matcher.end(x$1);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1)));
                    }

                    public static final long serialVersionUID = 0L;
                    public final Match $outer;

                public 
                {
                    if(Match.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Match.this;
                        super();
                        return;
                    }
                }
                }
, IndexedSeq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.Int());
                bitmap$0 = (byte)(bitmap$0 | 2);
            }
            this;
            JVM INSTR monitorexit ;
            return ends;
            match;
            JVM INSTR monitorexit ;
            throw ;
        }

        private Map scala$util$matching$Regex$MatchData$$nameToIndex$lzycompute()
        {
            Match match = this;
            JVM INSTR monitorenter ;
            if((byte)(bitmap$0 & 4) == 0)
            {
                scala$util$matching$Regex$MatchData$$nameToIndex = MatchData.class.scala.util.matching.Regex.MatchData..nameToIndex(this);
                bitmap$0 = (byte)(bitmap$0 | 4);
            }
            this;
            JVM INSTR monitorexit ;
            return scala$util$matching$Regex$MatchData$$nameToIndex;
            match;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Map scala$util$matching$Regex$MatchData$$nameToIndex()
        {
            return (byte)(bitmap$0 & 4) != 0 ? scala$util$matching$Regex$MatchData$$nameToIndex : scala$util$matching$Regex$MatchData$$nameToIndex$lzycompute();
        }

        public String matched()
        {
            return MatchData.class.matched(this);
        }

        public String group(int i)
        {
            return MatchData.class.group(this, i);
        }

        public List subgroups()
        {
            return MatchData.class.subgroups(this);
        }

        public CharSequence before()
        {
            return MatchData.class.before(this);
        }

        public CharSequence before(int i)
        {
            return MatchData.class.before(this, i);
        }

        public CharSequence after()
        {
            return MatchData.class.after(this);
        }

        public CharSequence after(int i)
        {
            return MatchData.class.after(this, i);
        }

        public String group(String id)
        {
            return MatchData.class.group(this, id);
        }

        public String toString()
        {
            return MatchData.class.toString(this);
        }

        public CharSequence source()
        {
            return source;
        }

        public Seq groupNames()
        {
            return groupNames;
        }

        public int start()
        {
            return start;
        }

        public int end()
        {
            return end;
        }

        public int groupCount()
        {
            return scala$util$matching$Regex$Match$$matcher.groupCount();
        }

        private int[] starts()
        {
            return (byte)(bitmap$0 & 1) != 0 ? starts : starts$lzycompute();
        }

        private int[] ends()
        {
            return (byte)(bitmap$0 & 2) != 0 ? ends : ends$lzycompute();
        }

        public int start(int i)
        {
            return starts()[i];
        }

        public int end(int i)
        {
            return ends()[i];
        }

        public Match force()
        {
            starts();
            ends();
            return this;
        }

        private final CharSequence source;
        public final Matcher scala$util$matching$Regex$Match$$matcher;
        private final Seq groupNames;
        private final int start;
        private final int end;
        private int starts[];
        private int ends[];
        private final Map scala$util$matching$Regex$MatchData$$nameToIndex;
        private volatile byte bitmap$0;

        public Match(CharSequence source, Matcher matcher, Seq groupNames)
        {
            this.source = source;
            scala$util$matching$Regex$Match$$matcher = matcher;
            this.groupNames = groupNames;
            super();
            MatchData.class..init.(this);
            start = matcher.start();
            end = matcher.end();
        }
    }

    public static class Match.
    {

        public Some unapply(Match m)
        {
            return new Some(m.matched());
        }

        public static final Match. MODULE$ = this;

        static 
        {
            new Match.();
        }

        public Match.()
        {
        }
    }

    public static class Groups.
    {

        public Option unapplySeq(Match m)
        {
            if(m.groupCount() <= 0) goto _L2; else goto _L1
_L1:
            Predef$ predef$ = Predef$.MODULE$;
            new Some(RichInt$.MODULE$.to$extension0(1, m.groupCount()).map(new Serializable(m) {

                public final String apply(int i)
                {
                    return m$2.group(i);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                private final Match m$2;

                public 
                {
                    this.m$2 = m$2;
                    super();
                }
            }
, IndexedSeq$.MODULE$.canBuildFrom()));
              goto _L3
_L2:
            None$.MODULE$;
_L3:
            return;
        }

        public static final Groups. MODULE$ = this;

        static 
        {
            new Groups.();
        }

        public Groups.()
        {
        }
    }

    public static interface MatchData
    {

        public abstract CharSequence source();

        public abstract Seq groupNames();

        public abstract int groupCount();

        public abstract int start();

        public abstract int start(int i);

        public abstract int end();

        public abstract int end(int i);

        public abstract String matched();

        public abstract String group(int i);

        public abstract List subgroups();

        public abstract CharSequence before();

        public abstract CharSequence before(int i);

        public abstract CharSequence after();

        public abstract CharSequence after(int i);

        public abstract Map scala$util$matching$Regex$MatchData$$nameToIndex();

        public abstract String group(String s);

        public abstract String toString();

        // Unreferenced inner class scala/util/matching/Regex$MatchData$$anonfun$subgroups$1

/* anonymous class */
        public class .anonfun.subgroups._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final String apply(int i)
            {
                return $outer.group(i);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final MatchData $outer;

                public 
                {
                    if(MatchData.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = MatchData.this;
                        super();
                        return;
                    }
                }
        }

    }

    public static interface Replacement
    {

        public abstract Matcher matcher();

        public abstract StringBuffer scala$util$matching$Regex$Replacement$$sb();

        public abstract void scala$util$matching$Regex$Replacement$$sb_$eq(StringBuffer stringbuffer);

        public abstract String replaced();

        public abstract Matcher replace(String s);
    }

    public static class MatchIterator extends AbstractIterator
        implements MatchData
    {

        private Map scala$util$matching$Regex$MatchData$$nameToIndex$lzycompute()
        {
            MatchIterator matchiterator = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                scala$util$matching$Regex$MatchData$$nameToIndex = MatchData.class.scala.util.matching.Regex.MatchData..nameToIndex(this);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return scala$util$matching$Regex$MatchData$$nameToIndex;
            matchiterator;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Map scala$util$matching$Regex$MatchData$$nameToIndex()
        {
            return bitmap$0 ? scala$util$matching$Regex$MatchData$$nameToIndex : scala$util$matching$Regex$MatchData$$nameToIndex$lzycompute();
        }

        public String matched()
        {
            return MatchData.class.matched(this);
        }

        public String group(int i)
        {
            return MatchData.class.group(this, i);
        }

        public List subgroups()
        {
            return MatchData.class.subgroups(this);
        }

        public CharSequence before()
        {
            return MatchData.class.before(this);
        }

        public CharSequence before(int i)
        {
            return MatchData.class.before(this, i);
        }

        public CharSequence after()
        {
            return MatchData.class.after(this);
        }

        public CharSequence after(int i)
        {
            return MatchData.class.after(this, i);
        }

        public String group(String id)
        {
            return MatchData.class.group(this, id);
        }

        public CharSequence source()
        {
            return source;
        }

        public Regex regex()
        {
            return regex;
        }

        public Seq groupNames()
        {
            return groupNames;
        }

        public Matcher matcher()
        {
            return matcher;
        }

        private boolean nextSeen()
        {
            return nextSeen;
        }

        private void nextSeen_$eq(boolean x$1)
        {
            nextSeen = x$1;
        }

        public boolean hasNext()
        {
            if(!nextSeen())
                nextSeen_$eq(matcher().find());
            return nextSeen();
        }

        public String next()
        {
            if(hasNext())
            {
                nextSeen_$eq(false);
                return matcher().group();
            } else
            {
                throw new NoSuchElementException();
            }
        }

        public String toString()
        {
            return scala.collection.Iterator.class.toString(this);
        }

        public int start()
        {
            return matcher().start();
        }

        public int start(int i)
        {
            return matcher().start(i);
        }

        public int end()
        {
            return matcher().end();
        }

        public int end(int i)
        {
            return matcher().end(i);
        }

        public int groupCount()
        {
            return matcher().groupCount();
        }

        public Iterator matchData()
        {
            return new AbstractIterator() {

                public boolean hasNext()
                {
                    return $outer.hasNext();
                }

                public Match next()
                {
                    $outer.next();
                    return (new Match($outer.source(), $outer.matcher(), $outer.groupNames())).force();
                }

                public volatile Object next()
                {
                    return next();
                }

                private final MatchIterator $outer;

                public 
                {
                    if(MatchIterator.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = MatchIterator.this;
                        super();
                        return;
                    }
                }
            }
;
        }

        public AbstractIterator replacementData()
        {
            return new Replacement() {

                public StringBuffer scala$util$matching$Regex$Replacement$$sb()
                {
                    return scala$util$matching$Regex$Replacement$$sb;
                }

                public void scala$util$matching$Regex$Replacement$$sb_$eq(StringBuffer x$1)
                {
                    scala$util$matching$Regex$Replacement$$sb = x$1;
                }

                public String replaced()
                {
                    return Replacement.class.replaced(this);
                }

                public Matcher replace(String rs)
                {
                    return Replacement.class.replace(this, rs);
                }

                public Matcher matcher()
                {
                    return $outer.matcher();
                }

                public boolean hasNext()
                {
                    return $outer.hasNext();
                }

                public Match next()
                {
                    $outer.next();
                    return (new Match($outer.source(), matcher(), $outer.groupNames())).force();
                }

                public volatile Object next()
                {
                    return next();
                }

                private final MatchIterator $outer;
                private StringBuffer scala$util$matching$Regex$Replacement$$sb;

                public 
                {
                    if(MatchIterator.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = MatchIterator.this;
                        super();
                        Replacement.class..init.(this);
                        return;
                    }
                }
            }
;
        }

        public volatile Object next()
        {
            return next();
        }

        private final CharSequence source;
        private final Regex regex;
        private final Seq groupNames;
        private final Matcher matcher;
        private boolean nextSeen;
        private final Map scala$util$matching$Regex$MatchData$$nameToIndex;
        private volatile boolean bitmap$0;

        public MatchIterator(CharSequence source, Regex regex, Seq groupNames)
        {
            this.source = source;
            this.regex = regex;
            this.groupNames = groupNames;
            super();
            MatchData.class..init.(this);
            matcher = regex.pattern().matcher(source);
            nextSeen = false;
        }
    }

    public static abstract class MatchData.class
    {

        public static String matched(MatchData $this)
        {
            return $this.start() < 0 ? null : $this.source().subSequence($this.start(), $this.end()).toString();
        }

        public static String group(MatchData $this, int i)
        {
            return $this.start(i) < 0 ? null : $this.source().subSequence($this.start(i), $this.end(i)).toString();
        }

        public static List subgroups(MatchData $this)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (List)RichInt$.MODULE$.to$extension0(1, $this.groupCount()).toList().map($this. new Serializable()         public class .anonfun.subgroups._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final String apply(int i)
            {
                return $outer.group(i);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final MatchData $outer;

                public 
                {
                    if(MatchData.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = MatchData.this;
                        super();
                        return;
                    }
                }
        }
, List$.MODULE$.canBuildFrom());
        }

        public static CharSequence before(MatchData $this)
        {
            return $this.start() < 0 ? null : $this.source().subSequence(0, $this.start());
        }

        public static CharSequence before(MatchData $this, int i)
        {
            return $this.start(i) < 0 ? null : $this.source().subSequence(0, $this.start(i));
        }

        public static CharSequence after(MatchData $this)
        {
            return $this.end() < 0 ? null : $this.source().subSequence($this.end(), $this.source().length());
        }

        public static CharSequence after(MatchData $this, int i)
        {
            return $this.end(i) < 0 ? null : $this.source().subSequence($this.end(i), $this.source().length());
        }

        public static Map scala$util$matching$Regex$MatchData$$nameToIndex(MatchData $this)
        {
            return ((MapLike)Predef$.MODULE$.Map().apply(Nil$.MODULE$)).$plus$plus((GenTraversableOnce)$this.groupNames().toList().$colon$colon("").zipWithIndex(List$.MODULE$.canBuildFrom()));
        }

        public static String group(MatchData $this, String id)
        {
            Option option = $this.nameToIndex().get(id);
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_28;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_67;
            break MISSING_BLOCK_LABEL_35;
            option;
            equals();
            JVM INSTR ifeq 67;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_35;
_L2:
            break MISSING_BLOCK_LABEL_67;
            throw new NoSuchElementException((new StringBuilder()).append("group name ").append(id).append(" not defined").toString());
            if(option instanceof Some)
            {
                Some some = (Some)option;
                return $this.group(BoxesRunTime.unboxToInt(some.x()));
            } else
            {
                throw new MatchError(option);
            }
        }

        public static String toString(MatchData $this)
        {
            return $this.matched();
        }

        public static void $init$(MatchData matchdata)
        {
        }
    }

    public static abstract class Replacement.class
    {

        public static String replaced(Replacement $this)
        {
            StringBuffer newsb = new StringBuffer($this.sb());
            $this.matcher().appendTail(newsb);
            return newsb.toString();
        }

        public static Matcher replace(Replacement $this, String rs)
        {
            return $this.matcher().appendReplacement($this.sb(), rs);
        }

        public static void $init$(Replacement $this)
        {
            $this.eq(new StringBuffer());
        }
    }


    public static String quoteReplacement(String s)
    {
        return Regex$.MODULE$.quoteReplacement(s);
    }

    public Pattern pattern()
    {
        return pattern;
    }

    public Option unapplySeq(Object target)
    {
        Object obj;
        if(target instanceof CharSequence)
        {
            CharSequence charsequence = (CharSequence)target;
            Matcher m = pattern().matcher(charsequence);
            if(runMatcher(m))
            {
                Predef$ predef$ = Predef$.MODULE$;
                obj = new Some(RichInt$.MODULE$.to$extension0(1, m.groupCount()).toList().map(new Serializable(m) {

                    public final String apply(int x$1)
                    {
                        return m$1.group(x$1);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(BoxesRunTime.unboxToInt(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final Matcher m$1;

            public 
            {
                this.m$1 = m$1;
                super();
            }
                }
, List$.MODULE$.canBuildFrom()));
            } else
            {
                obj = None$.MODULE$;
            }
        } else
        if(target instanceof Match)
        {
            Match match = (Match)target;
            obj = unapplySeq(match.matched());
        } else
        {
            obj = None$.MODULE$;
        }
        return ((Option) (obj));
    }

    public boolean runMatcher(Matcher m)
    {
        return m.matches();
    }

    public MatchIterator findAllIn(CharSequence source)
    {
        return new MatchIterator(source, this, scala$util$matching$Regex$$groupNames);
    }

    public Iterator findAllMatchIn(CharSequence source)
    {
        MatchIterator matchIterator = findAllIn(source);
        return new Iterator(matchIterator) {

            public Iterator seq()
            {
                return scala.collection.Iterator.class.seq(this);
            }

            public boolean isEmpty()
            {
                return scala.collection.Iterator.class.isEmpty(this);
            }

            public boolean isTraversableAgain()
            {
                return scala.collection.Iterator.class.isTraversableAgain(this);
            }

            public boolean hasDefiniteSize()
            {
                return scala.collection.Iterator.class.hasDefiniteSize(this);
            }

            public Iterator take(int n)
            {
                return scala.collection.Iterator.class.take(this, n);
            }

            public Iterator drop(int n)
            {
                return scala.collection.Iterator.class.drop(this, n);
            }

            public Iterator slice(int from, int until)
            {
                return scala.collection.Iterator.class.slice(this, from, until);
            }

            public Iterator map(Function1 f)
            {
                return scala.collection.Iterator.class.map(this, f);
            }

            public Iterator $plus$plus(Function0 that)
            {
                return scala.collection.Iterator.class.$plus$plus(this, that);
            }

            public Iterator flatMap(Function1 f)
            {
                return scala.collection.Iterator.class.flatMap(this, f);
            }

            public Iterator filter(Function1 p)
            {
                return scala.collection.Iterator.class.filter(this, p);
            }

            public boolean corresponds(GenTraversableOnce that, Function2 p)
            {
                return scala.collection.Iterator.class.corresponds(this, that, p);
            }

            public Iterator withFilter(Function1 p)
            {
                return scala.collection.Iterator.class.withFilter(this, p);
            }

            public Iterator filterNot(Function1 p)
            {
                return scala.collection.Iterator.class.filterNot(this, p);
            }

            public Iterator collect(PartialFunction pf)
            {
                return scala.collection.Iterator.class.collect(this, pf);
            }

            public Iterator scanLeft(Object z, Function2 op)
            {
                return scala.collection.Iterator.class.scanLeft(this, z, op);
            }

            public Iterator scanRight(Object z, Function2 op)
            {
                return scala.collection.Iterator.class.scanRight(this, z, op);
            }

            public Iterator takeWhile(Function1 p)
            {
                return scala.collection.Iterator.class.takeWhile(this, p);
            }

            public Tuple2 partition(Function1 p)
            {
                return scala.collection.Iterator.class.partition(this, p);
            }

            public Tuple2 span(Function1 p)
            {
                return scala.collection.Iterator.class.span(this, p);
            }

            public Iterator dropWhile(Function1 p)
            {
                return scala.collection.Iterator.class.dropWhile(this, p);
            }

            public Iterator zip(Iterator that)
            {
                return scala.collection.Iterator.class.zip(this, that);
            }

            public Iterator padTo(int len, Object elem)
            {
                return scala.collection.Iterator.class.padTo(this, len, elem);
            }

            public Iterator zipWithIndex()
            {
                return scala.collection.Iterator.class.zipWithIndex(this);
            }

            public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
            {
                return scala.collection.Iterator.class.zipAll(this, that, thisElem, thatElem);
            }

            public void foreach(Function1 f)
            {
                scala.collection.Iterator.class.foreach(this, f);
            }

            public boolean forall(Function1 p)
            {
                return scala.collection.Iterator.class.forall(this, p);
            }

            public boolean exists(Function1 p)
            {
                return scala.collection.Iterator.class.exists(this, p);
            }

            public boolean contains(Object elem)
            {
                return scala.collection.Iterator.class.contains(this, elem);
            }

            public Option find(Function1 p)
            {
                return scala.collection.Iterator.class.find(this, p);
            }

            public int indexWhere(Function1 p)
            {
                return scala.collection.Iterator.class.indexWhere(this, p);
            }

            public int indexOf(Object elem)
            {
                return scala.collection.Iterator.class.indexOf(this, elem);
            }

            public BufferedIterator buffered()
            {
                return scala.collection.Iterator.class.buffered(this);
            }

            public scala.collection.Iterator.GroupedIterator grouped(int size)
            {
                return scala.collection.Iterator.class.grouped(this, size);
            }

            public scala.collection.Iterator.GroupedIterator sliding(int size, int step)
            {
                return scala.collection.Iterator.class.sliding(this, size, step);
            }

            public int length()
            {
                return scala.collection.Iterator.class.length(this);
            }

            public Tuple2 duplicate()
            {
                return scala.collection.Iterator.class.duplicate(this);
            }

            public Iterator patch(int from, Iterator patchElems, int replaced)
            {
                return scala.collection.Iterator.class.patch(this, from, patchElems, replaced);
            }

            public void copyToArray(Object xs, int start, int len)
            {
                scala.collection.Iterator.class.copyToArray(this, xs, start, len);
            }

            public boolean sameElements(Iterator that)
            {
                return scala.collection.Iterator.class.sameElements(this, that);
            }

            public Traversable toTraversable()
            {
                return scala.collection.Iterator.class.toTraversable(this);
            }

            public Iterator toIterator()
            {
                return scala.collection.Iterator.class.toIterator(this);
            }

            public Stream toStream()
            {
                return scala.collection.Iterator.class.toStream(this);
            }

            public String toString()
            {
                return scala.collection.Iterator.class.toString(this);
            }

            public int sliding$default$2()
            {
                return scala.collection.Iterator.class.sliding$default$2(this);
            }

            public List reversed()
            {
                return scala.collection.TraversableOnce.class.reversed(this);
            }

            public int size()
            {
                return scala.collection.TraversableOnce.class.size(this);
            }

            public boolean nonEmpty()
            {
                return scala.collection.TraversableOnce.class.nonEmpty(this);
            }

            public int count(Function1 p)
            {
                return scala.collection.TraversableOnce.class.count(this, p);
            }

            public Option collectFirst(PartialFunction pf)
            {
                return scala.collection.TraversableOnce.class.collectFirst(this, pf);
            }

            public Object $div$colon(Object z, Function2 op)
            {
                return scala.collection.TraversableOnce.class.$div$colon(this, z, op);
            }

            public Object $colon$bslash(Object z, Function2 op)
            {
                return scala.collection.TraversableOnce.class.$colon$bslash(this, z, op);
            }

            public Object foldLeft(Object z, Function2 op)
            {
                return scala.collection.TraversableOnce.class.foldLeft(this, z, op);
            }

            public Object foldRight(Object z, Function2 op)
            {
                return scala.collection.TraversableOnce.class.foldRight(this, z, op);
            }

            public Object reduceLeft(Function2 op)
            {
                return scala.collection.TraversableOnce.class.reduceLeft(this, op);
            }

            public Object reduceRight(Function2 op)
            {
                return scala.collection.TraversableOnce.class.reduceRight(this, op);
            }

            public Option reduceLeftOption(Function2 op)
            {
                return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
            }

            public Option reduceRightOption(Function2 op)
            {
                return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
            }

            public Object reduce(Function2 op)
            {
                return scala.collection.TraversableOnce.class.reduce(this, op);
            }

            public Option reduceOption(Function2 op)
            {
                return scala.collection.TraversableOnce.class.reduceOption(this, op);
            }

            public Object fold(Object z, Function2 op)
            {
                return scala.collection.TraversableOnce.class.fold(this, z, op);
            }

            public Object aggregate(Object z, Function2 seqop, Function2 combop)
            {
                return scala.collection.TraversableOnce.class.aggregate(this, z, seqop, combop);
            }

            public Object sum(Numeric num)
            {
                return scala.collection.TraversableOnce.class.sum(this, num);
            }

            public Object product(Numeric num)
            {
                return scala.collection.TraversableOnce.class.product(this, num);
            }

            public Object min(Ordering cmp)
            {
                return scala.collection.TraversableOnce.class.min(this, cmp);
            }

            public Object max(Ordering cmp)
            {
                return scala.collection.TraversableOnce.class.max(this, cmp);
            }

            public Object maxBy(Function1 f, Ordering cmp)
            {
                return scala.collection.TraversableOnce.class.maxBy(this, f, cmp);
            }

            public Object minBy(Function1 f, Ordering cmp)
            {
                return scala.collection.TraversableOnce.class.minBy(this, f, cmp);
            }

            public void copyToBuffer(Buffer dest)
            {
                scala.collection.TraversableOnce.class.copyToBuffer(this, dest);
            }

            public void copyToArray(Object xs, int start)
            {
                scala.collection.TraversableOnce.class.copyToArray(this, xs, start);
            }

            public void copyToArray(Object xs)
            {
                scala.collection.TraversableOnce.class.copyToArray(this, xs);
            }

            public Object toArray(ClassTag evidence$1)
            {
                return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
            }

            public List toList()
            {
                return scala.collection.TraversableOnce.class.toList(this);
            }

            public Iterable toIterable()
            {
                return scala.collection.TraversableOnce.class.toIterable(this);
            }

            public Seq toSeq()
            {
                return scala.collection.TraversableOnce.class.toSeq(this);
            }

            public IndexedSeq toIndexedSeq()
            {
                return scala.collection.TraversableOnce.class.toIndexedSeq(this);
            }

            public Buffer toBuffer()
            {
                return scala.collection.TraversableOnce.class.toBuffer(this);
            }

            public Set toSet()
            {
                return scala.collection.TraversableOnce.class.toSet(this);
            }

            public Vector toVector()
            {
                return scala.collection.TraversableOnce.class.toVector(this);
            }

            public Object to(CanBuildFrom cbf)
            {
                return scala.collection.TraversableOnce.class.to(this, cbf);
            }

            public Map toMap(scala.Predef..less.colon.less ev)
            {
                return scala.collection.TraversableOnce.class.toMap(this, ev);
            }

            public String mkString(String start, String sep, String end)
            {
                return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
            }

            public String mkString(String sep)
            {
                return scala.collection.TraversableOnce.class.mkString(this, sep);
            }

            public String mkString()
            {
                return scala.collection.TraversableOnce.class.mkString(this);
            }

            public StringBuilder addString(StringBuilder b, String start, String sep, String end)
            {
                return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
            }

            public StringBuilder addString(StringBuilder b, String sep)
            {
                return scala.collection.TraversableOnce.class.addString(this, b, sep);
            }

            public StringBuilder addString(StringBuilder b)
            {
                return scala.collection.TraversableOnce.class.addString(this, b);
            }

            /**
             * @deprecated Method $div$colon$bslash is deprecated
             */

            public Object $div$colon$bslash(Object z, Function2 op)
            {
                return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
            }

            public boolean hasNext()
            {
                return matchIterator$1.hasNext();
            }

            public Match next()
            {
                matchIterator$1.next();
                return (new Match(matchIterator$1.source(), matchIterator$1.matcher(), matchIterator$1.groupNames())).force();
            }

            public volatile GenMap toMap(scala.Predef..less.colon.less ev)
            {
                return toMap(ev);
            }

            public volatile GenSet toSet()
            {
                return toSet();
            }

            public volatile GenSeq toSeq()
            {
                return toSeq();
            }

            public volatile GenIterable toIterable()
            {
                return toIterable();
            }

            public volatile GenTraversable toTraversable()
            {
                return toTraversable();
            }

            public volatile TraversableOnce seq()
            {
                return seq();
            }

            public volatile Object next()
            {
                return next();
            }

            private final MatchIterator matchIterator$1;

            public 
            {
                this.matchIterator$1 = matchIterator$1;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
            }
        }
;
    }

    public Option findFirstIn(CharSequence source)
    {
        Matcher m = pattern().matcher(source);
        return ((Option) (m.find() ? new Some(m.group()) : None$.MODULE$));
    }

    public Option findFirstMatchIn(CharSequence source)
    {
        Matcher m = pattern().matcher(source);
        return ((Option) (m.find() ? new Some(new Match(source, m, scala$util$matching$Regex$$groupNames)) : None$.MODULE$));
    }

    public Option findPrefixOf(CharSequence source)
    {
        Matcher m = pattern().matcher(source);
        return ((Option) (m.lookingAt() ? new Some(m.group()) : None$.MODULE$));
    }

    public Option findPrefixMatchOf(CharSequence source)
    {
        Matcher m = pattern().matcher(source);
        return ((Option) (m.lookingAt() ? new Some(new Match(source, m, scala$util$matching$Regex$$groupNames)) : None$.MODULE$));
    }

    public String replaceAllIn(CharSequence target, String replacement)
    {
        Matcher m = pattern().matcher(target);
        return m.replaceAll(replacement);
    }

    public String replaceAllIn(CharSequence target, Function1 replacer)
    {
        AbstractIterator it = (new MatchIterator(target, this, scala$util$matching$Regex$$groupNames)).replacementData();
        it.foreach(new Serializable(replacer, it) {

            public final Matcher apply(Match md)
            {
                return ((Replacement)it$1).replace((String)replacer$1.apply(md));
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Match)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 replacer$1;
            private final AbstractIterator it$1;

            public 
            {
                this.replacer$1 = replacer$1;
                this.it$1 = it$1;
                super();
            }
        }
);
        return ((Replacement)it).replaced();
    }

    public String replaceSomeIn(CharSequence target, Function1 replacer)
    {
        AbstractIterator it = (new MatchIterator(target, this, scala$util$matching$Regex$$groupNames)).replacementData();
        it.foreach(new Serializable(replacer, it) {

            public final void apply(Match matchdata)
            {
                Option option;
                if(!(option = (Option)replacer$2.apply(matchdata)).isEmpty())
                {
                    String s = (String)option.get();
                    ((Replacement)it$2).replace(s);
                }
            }

            public final volatile Object apply(Object v1)
            {
                apply((Match)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Function1 replacer$2;
            public final AbstractIterator it$2;

            public 
            {
                this.replacer$2 = replacer$2;
                this.it$2 = it$2;
                super();
            }
        }
);
        return ((Replacement)it).replaced();
    }

    public String replaceFirstIn(CharSequence target, String replacement)
    {
        Matcher m = pattern().matcher(target);
        return m.replaceFirst(replacement);
    }

    public String[] split(CharSequence toSplit)
    {
        return pattern().split(toSplit);
    }

    public UnanchoredRegex unanchored()
    {
        return new UnanchoredRegex() {

            public boolean runMatcher(Matcher m)
            {
                return UnanchoredRegex.class.runMatcher(this, m);
            }

            public UnanchoredRegex unanchored()
            {
                return UnanchoredRegex.class.unanchored(this);
            }

            public Regex anchored()
            {
                return $outer;
            }

            private final Regex $outer;

            public 
            {
                if(Regex.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Regex.this;
                    super(scala$util$matching$Regex$$regex, scala$util$matching$Regex$$groupNames);
                    UnanchoredRegex.class.$init$(this);
                    return;
                }
            }
        }
;
    }

    public Regex anchored()
    {
        return this;
    }

    public String toString()
    {
        return scala$util$matching$Regex$$regex;
    }

    public Regex(String regex, Seq groupNames)
    {
        scala$util$matching$Regex$$regex = regex;
        scala$util$matching$Regex$$groupNames = groupNames;
        super();
        pattern = Pattern.compile(regex);
    }

    public static final long serialVersionUID = 0xe2edd56a9ef021bfL;
    public final String scala$util$matching$Regex$$regex;
    public final Seq scala$util$matching$Regex$$groupNames;
    private final Pattern pattern;
}
