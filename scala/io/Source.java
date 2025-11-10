// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Source.scala

package scala.io;

import java.io.*;
import java.net.URI;
import java.net.URL;
import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.immutable.*;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.io:
//            Source$, Position$, Position, Codec, 
//            BufferedSource

public abstract class Source
    implements Iterator
{
    public class Positioner
    {

        public char ch()
        {
            return ch;
        }

        public void ch_$eq(char x$1)
        {
            ch = x$1;
        }

        public int pos()
        {
            return pos;
        }

        public void pos_$eq(int x$1)
        {
            pos = x$1;
        }

        public int cline()
        {
            return cline;
        }

        public void cline_$eq(int x$1)
        {
            cline = x$1;
        }

        public int ccol()
        {
            return ccol;
        }

        public void ccol_$eq(int x$1)
        {
            ccol = x$1;
        }

        public int tabinc()
        {
            return tabinc;
        }

        public void tabinc_$eq(int x$1)
        {
            tabinc = x$1;
        }

        public char next()
        {
            ch_$eq(BoxesRunTime.unboxToChar(scala$io$Source$Positioner$$$outer().iter().next()));
            pos_$eq(encoder.encode(cline(), ccol()));
            char c = ch();
            switch(c)
            {
            default:
                ccol_$eq(ccol() + 1);
                break;

            case 9: // '\t'
                ccol_$eq(ccol() + tabinc());
                break;

            case 10: // '\n'
                ccol_$eq(1);
                cline_$eq(cline() + 1);
                break;
            }
            return ch();
        }

        public Source scala$io$Source$Positioner$$$outer()
        {
            return $outer;
        }

        private final Position encoder;
        private char ch;
        private int pos;
        private int cline;
        private int ccol;
        private int tabinc;
        public final Source $outer;

        public Positioner(Position encoder)
        {
            this.encoder = encoder;
            if(Source.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Source.this;
                super();
                pos = 0;
                cline = 1;
                ccol = 1;
                tabinc = 4;
                return;
            }
        }

        public Positioner()
        {
            this(((Position) (RelaxedPosition())));
        }
    }

    public class NoPositioner. extends Positioner
    {

        public char next()
        {
            return BoxesRunTime.unboxToChar(scala$io$Source$NoPositioner$$$outer().iter().next());
        }

        public Source scala$io$Source$NoPositioner$$$outer()
        {
            return $outer;
        }

        public NoPositioner.()
        {
            super(Position$.MODULE$);
        }
    }

    public class LineIterator extends AbstractIterator
    {

        private BufferedIterator iter$lzycompute()
        {
            LineIterator lineiterator = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                iter = scala$io$Source$LineIterator$$$outer().iter().buffered();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return iter;
            lineiterator;
            JVM INSTR monitorexit ;
            throw ;
        }

        public BufferedIterator iter()
        {
            return bitmap$0 ? iter : iter$lzycompute();
        }

        public boolean isNewline(char ch)
        {
            return ch == '\r' || ch == '\n';
        }

        public boolean getc()
        {
            if(!iter().hasNext()) goto _L2; else goto _L1
_L1:
            char ch = BoxesRunTime.unboxToChar(iter().next());
            if(ch != '\n') goto _L4; else goto _L3
_L3:
            if(false) goto _L5; else goto _L2
_L4:
            if(ch != '\r') goto _L7; else goto _L6
_L6:
            !iter().hasNext() || BoxesRunTime.unboxToChar(iter().head()) != '\n' ? BoxedUnit.UNIT : iter().next();
            if(false) goto _L5; else goto _L2
_L7:
            sb.append(ch);
            if(false) goto _L2; else goto _L5
_L5:
            true;
              goto _L8
_L2:
            false;
_L8:
            return;
        }

        public boolean hasNext()
        {
            return iter().hasNext();
        }

        public String next()
        {
            sb.clear();
            while(getc()) ;
            return sb.toString();
        }

        public Source scala$io$Source$LineIterator$$$outer()
        {
            return $outer;
        }

        public volatile Object next()
        {
            return next();
        }

        private final StringBuilder sb;
        private BufferedIterator iter;
        public final Source $outer;
        private volatile boolean bitmap$0;

        public LineIterator()
        {
            if(Source.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Source.this;
                super();
                sb = new StringBuilder();
                return;
            }
        }
    }

    public class RelaxedPosition. extends Position
    {

        public void checkInput(int i, int j)
        {
        }

        public RelaxedPosition.()
        {
        }
    }

    public class RelaxedPositioner. extends Positioner
    {

        public RelaxedPositioner.()
        {
            super(RelaxedPosition());
        }
    }


    public static Function0 createBufferedSource$default$4()
    {
        return Source$.MODULE$.createBufferedSource$default$4();
    }

    public static Function0 createBufferedSource$default$3()
    {
        return Source$.MODULE$.createBufferedSource$default$3();
    }

    public static int createBufferedSource$default$2()
    {
        return Source$.MODULE$.createBufferedSource$default$2();
    }

    public static BufferedSource fromInputStream(InputStream inputstream, Codec codec)
    {
        return Source$.MODULE$.fromInputStream(inputstream, codec);
    }

    public static BufferedSource fromInputStream(InputStream inputstream, String s)
    {
        return Source$.MODULE$.fromInputStream(inputstream, s);
    }

    public static BufferedSource createBufferedSource(InputStream inputstream, int i, Function0 function0, Function0 function0_1, Codec codec)
    {
        return Source$.MODULE$.createBufferedSource(inputstream, i, function0, function0_1, codec);
    }

    public static BufferedSource fromURL(URL url, Codec codec)
    {
        return Source$.MODULE$.fromURL(url, codec);
    }

    public static BufferedSource fromURL(URL url, String s)
    {
        return Source$.MODULE$.fromURL(url, s);
    }

    public static BufferedSource fromURL(String s, Codec codec)
    {
        return Source$.MODULE$.fromURL(s, codec);
    }

    public static BufferedSource fromURL(String s, String s1)
    {
        return Source$.MODULE$.fromURL(s, s1);
    }

    public static BufferedSource fromURI(URI uri, Codec codec)
    {
        return Source$.MODULE$.fromURI(uri, codec);
    }

    public static Source fromRawBytes(byte abyte0[])
    {
        return Source$.MODULE$.fromRawBytes(abyte0);
    }

    public static Source fromBytes(byte abyte0[], String s)
    {
        return Source$.MODULE$.fromBytes(abyte0, s);
    }

    public static Source fromBytes(byte abyte0[], Codec codec)
    {
        return Source$.MODULE$.fromBytes(abyte0, codec);
    }

    public static BufferedSource fromFile(File file, int i, Codec codec)
    {
        return Source$.MODULE$.fromFile(file, i, codec);
    }

    public static BufferedSource fromFile(File file, String s, int i)
    {
        return Source$.MODULE$.fromFile(file, s, i);
    }

    public static BufferedSource fromFile(File file, String s)
    {
        return Source$.MODULE$.fromFile(file, s);
    }

    public static BufferedSource fromFile(File file, Codec codec)
    {
        return Source$.MODULE$.fromFile(file, codec);
    }

    public static BufferedSource fromFile(URI uri, String s)
    {
        return Source$.MODULE$.fromFile(uri, s);
    }

    public static BufferedSource fromFile(URI uri, Codec codec)
    {
        return Source$.MODULE$.fromFile(uri, codec);
    }

    public static BufferedSource fromFile(String s, String s1)
    {
        return Source$.MODULE$.fromFile(s, s1);
    }

    public static BufferedSource fromFile(String s, Codec codec)
    {
        return Source$.MODULE$.fromFile(s, codec);
    }

    public static Source fromString(String s)
    {
        return Source$.MODULE$.fromString(s);
    }

    public static Source fromChars(char ac[])
    {
        return Source$.MODULE$.fromChars(ac);
    }

    public static Source fromChar(char c)
    {
        return Source$.MODULE$.fromChar(c);
    }

    public static Source fromIterable(Iterable iterable)
    {
        return Source$.MODULE$.fromIterable(iterable);
    }

    public static BufferedSource stdin()
    {
        return Source$.MODULE$.stdin();
    }

    public static int DefaultBufSize()
    {
        return Source$.MODULE$.DefaultBufSize();
    }

    private RelaxedPosition. RelaxedPosition$lzycompute()
    {
        Source source = this;
        JVM INSTR monitorenter ;
        if(RelaxedPosition$module == null)
            RelaxedPosition$module = new RelaxedPosition.();
        this;
        JVM INSTR monitorexit ;
        return RelaxedPosition$module;
        source;
        JVM INSTR monitorexit ;
        throw ;
    }

    private RelaxedPositioner. RelaxedPositioner$lzycompute()
    {
        Source source = this;
        JVM INSTR monitorenter ;
        if(RelaxedPositioner$module == null)
            RelaxedPositioner$module = new RelaxedPositioner.();
        this;
        JVM INSTR monitorexit ;
        return RelaxedPositioner$module;
        source;
        JVM INSTR monitorexit ;
        throw ;
    }

    private NoPositioner. NoPositioner$lzycompute()
    {
        Source source = this;
        JVM INSTR monitorenter ;
        if(NoPositioner$module == null)
            NoPositioner$module = new NoPositioner.();
        this;
        JVM INSTR monitorexit ;
        return NoPositioner$module;
        source;
        JVM INSTR monitorexit ;
        throw ;
    }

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

    public abstract Iterator iter();

    public String descr()
    {
        return descr;
    }

    public void descr_$eq(String x$1)
    {
        descr = x$1;
    }

    public int nerrors()
    {
        return nerrors;
    }

    public void nerrors_$eq(int x$1)
    {
        nerrors = x$1;
    }

    public int nwarnings()
    {
        return nwarnings;
    }

    public void nwarnings_$eq(int x$1)
    {
        nwarnings = x$1;
    }

    private String lineNum(int line)
    {
        return getLines().drop(line - 1).take(1).mkString();
    }

    public Iterator getLines()
    {
        return new LineIterator();
    }

    public boolean hasNext()
    {
        return iter().hasNext();
    }

    public char next()
    {
        return positioner.next();
    }

    public RelaxedPosition. RelaxedPosition()
    {
        return RelaxedPosition$module != null ? RelaxedPosition$module : RelaxedPosition$lzycompute();
    }

    public RelaxedPositioner. RelaxedPositioner()
    {
        return RelaxedPositioner$module != null ? RelaxedPositioner$module : RelaxedPositioner$lzycompute();
    }

    public NoPositioner. NoPositioner()
    {
        return NoPositioner$module != null ? NoPositioner$module : NoPositioner$lzycompute();
    }

    public char ch()
    {
        return positioner.ch();
    }

    public int pos()
    {
        return positioner.pos();
    }

    public void reportError(int pos, String msg, PrintStream out)
    {
        nerrors_$eq(nerrors() + 1);
        report(pos, msg, out);
    }

    private String spaces(int n)
    {
        return ((TraversableOnce)List$.MODULE$.fill(n, new Serializable() {

            public final char apply()
            {
                return ' ';
            }

            public char apply$mcC$sp()
            {
                return ' ';
            }

            public final volatile Object apply()
            {
                return BoxesRunTime.boxToCharacter(apply());
            }

            public static final long serialVersionUID = 0L;

        }
)).mkString();
    }

    public void report(int pos, String msg, PrintStream out)
    {
        int line = Position$.MODULE$.line(pos);
        int col = Position$.MODULE$.column(pos);
        Predef$ predef$ = Predef$.MODULE$;
        out.println((new StringOps("%s:%d:%d: %s%s%s^")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            descr(), BoxesRunTime.boxToInteger(line), BoxesRunTime.boxToInteger(col), msg, lineNum(line), spaces(col - 1)
        })))));
    }

    public PrintStream reportError$default$3()
    {
        return Console$.MODULE$.err();
    }

    public void reportWarning(int pos, String msg, PrintStream out)
    {
        nwarnings_$eq(nwarnings() + 1);
        report(pos, (new StringBuilder()).append("warning! ").append(msg).toString(), out);
    }

    public PrintStream reportWarning$default$3()
    {
        return Console$.MODULE$.out();
    }

    public Source withReset(Function0 f)
    {
        resetFunction = f;
        return this;
    }

    public Source withClose(Function0 f)
    {
        closeFunction = f;
        return this;
    }

    public Source withDescription(String text)
    {
        descr_$eq(text);
        return this;
    }

    public Source withPositioning(boolean on)
    {
        positioner = ((Positioner) (on ? ((Positioner) (RelaxedPositioner())) : ((Positioner) (NoPositioner()))));
        return this;
    }

    public Source withPositioning(Positioner pos)
    {
        positioner = pos;
        return this;
    }

    public void close()
    {
        if(closeFunction != null)
            closeFunction.apply$mcV$sp();
    }

    public Source reset()
    {
        if(resetFunction == null)
            throw new UnsupportedOperationException("Source's reset() method was not set.");
        else
            return (Source)resetFunction.apply();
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
        return BoxesRunTime.boxToCharacter(next());
    }

    public Source()
    {
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.TraversableOnce.class.$init$(this);
        scala.collection.Iterator.class.$init$(this);
        descr = "";
        nerrors = 0;
        nwarnings = 0;
        resetFunction = null;
        closeFunction = null;
        positioner = RelaxedPositioner();
    }

    private String descr;
    private int nerrors;
    private int nwarnings;
    private Function0 resetFunction;
    private Function0 closeFunction;
    private Positioner positioner;
    private volatile RelaxedPosition. RelaxedPosition$module;
    private volatile RelaxedPositioner. RelaxedPositioner$module;
    private volatile NoPositioner. NoPositioner$module;

    // Unreferenced inner class scala/io/Source$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends Source
    {

        public Iterator iter()
        {
            return iter;
        }

        private final Iterator iter;

            public 
            {
                iter = iterable$1.iterator();
            }
    }


    // Unreferenced inner class scala/io/Source$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final BufferedSource apply()
        {
            return Source$.MODULE$.createBufferedSource(inputStream$2, bufferSize$2, reset$1, close$1, codec$3);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final InputStream inputStream$2;
        private final int bufferSize$2;
        private final Function0 reset$1;
        private final Function0 close$1;
        private final Codec codec$3;

            public 
            {
                this.inputStream$2 = inputStream$2;
                this.bufferSize$2 = bufferSize$2;
                this.reset$1 = reset$1;
                this.close$1 = close$1;
                this.codec$3 = codec$3;
                super();
            }
    }


    // Unreferenced inner class scala/io/Source$$anonfun$3

/* anonymous class */
    public static class .anonfun._cls3 extends AbstractFunction0
        implements Serializable
    {

        public final BufferedSource apply()
        {
            return Source$.MODULE$.fromInputStream(is$1, codec$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final InputStream is$1;
        private final Codec codec$1;

            public 
            {
                this.is$1 = is$1;
                this.codec$1 = codec$1;
                super();
            }
    }


    // Unreferenced inner class scala/io/Source$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            is$1.close();
        }

        public void apply$mcV$sp()
        {
            is$1.close();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final InputStream is$1;

            public 
            {
                this.is$1 = is$1;
                super();
            }
    }


    // Unreferenced inner class scala/io/Source$$anonfun$fromFile$2

/* anonymous class */
    public static class .anonfun.fromFile._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final BufferedSource apply()
        {
            return Source$.MODULE$.fromFile(file$1, bufferSize$1, codec$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final File file$1;
        private final int bufferSize$1;
        private final Codec codec$2;

            public 
            {
                this.file$1 = file$1;
                this.bufferSize$1 = bufferSize$1;
                this.codec$2 = codec$2;
                super();
            }
    }


    // Unreferenced inner class scala/io/Source$$anonfun$fromFile$1

/* anonymous class */
    public static class .anonfun.fromFile._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            inputStream$1.close();
        }

        public void apply$mcV$sp()
        {
            inputStream$1.close();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final FileInputStream inputStream$1;

            public 
            {
                this.inputStream$1 = inputStream$1;
                super();
            }
    }


    // Unreferenced inner class scala/io/Source$$anonfun$fromIterable$1

/* anonymous class */
    public static class .anonfun.fromIterable._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Source apply()
        {
            return Source$.MODULE$.fromIterable(iterable$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Iterable iterable$1;

            public 
            {
                this.iterable$1 = iterable$1;
                super();
            }
    }

}
