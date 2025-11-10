// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Regex.scala

package scala.util.matching;

import java.util.regex.Matcher;
import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.*;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.util.matching:
//            Regex, UnanchoredRegex

public final class Regex$
    implements Serializable
{

    public String quoteReplacement(String text)
    {
        return Matcher.quoteReplacement(text);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Regex$()
    {
    }

    public static final Regex$ MODULE$ = this;

    static 
    {
        new Regex$();
    }

    // Unreferenced inner class scala/util/matching/Regex$$anon$4

/* anonymous class */
    public class anon._cls4
        implements Iterator
    {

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

        public Regex.Match next()
        {
            matchIterator$1.next();
            return (new Regex.Match(matchIterator$1.source(), matchIterator$1.matcher(), matchIterator$1.groupNames())).force();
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

        private final Regex.MatchIterator matchIterator$1;

            public 
            {
                this.matchIterator$1 = matchIterator$1;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/util/matching/Regex$$anon$2

/* anonymous class */
    public class anon._cls2 extends Regex
        implements UnanchoredRegex
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super($outer.scala$util$matching$Regex$$regex, $outer.scala$util$matching$Regex$$groupNames);
                    UnanchoredRegex.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/matching/Regex$$anonfun$unapplySeq$1

/* anonymous class */
    public class anonfun.unapplySeq._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/util/matching/Regex$$anonfun$replaceAllIn$1

/* anonymous class */
    public class anonfun.replaceAllIn._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Matcher apply(Regex.Match md)
        {
            return ((Regex.Replacement)it$1).replace((String)replacer$1.apply(md));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Regex.Match)v1);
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


    // Unreferenced inner class scala/util/matching/Regex$$anonfun$replaceSomeIn$1

/* anonymous class */
    public class anonfun.replaceSomeIn._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Regex.Match matchdata)
        {
            Option option;
            if(!(option = (Option)replacer$2.apply(matchdata)).isEmpty())
            {
                String s = (String)option.get();
                ((Regex.Replacement)it$2).replace(s);
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply((Regex.Match)v1);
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

}
