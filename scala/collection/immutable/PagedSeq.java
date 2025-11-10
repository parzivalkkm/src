// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PagedSeq.scala

package scala.collection.immutable;

import java.io.File;
import java.io.Reader;
import scala.*;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.io.Source;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            PagedSeq$, Page, Iterable

public class PagedSeq extends AbstractSeq
    implements IndexedSeq
{

    public static PagedSeq fromSource(Source source)
    {
        return PagedSeq$.MODULE$.fromSource(source);
    }

    public static PagedSeq fromFile(String s)
    {
        return PagedSeq$.MODULE$.fromFile(s);
    }

    public static PagedSeq fromFile(File file)
    {
        return PagedSeq$.MODULE$.fromFile(file);
    }

    public static PagedSeq fromReader(Reader reader)
    {
        return PagedSeq$.MODULE$.fromReader(reader);
    }

    public static PagedSeq fromLines(scala.collection.immutable.Iterable iterable)
    {
        return PagedSeq$.MODULE$.fromLines(iterable);
    }

    public static PagedSeq fromLines(Iterator iterator1)
    {
        return PagedSeq$.MODULE$.fromLines(iterator1);
    }

    public static PagedSeq fromStrings(scala.collection.immutable.Iterable iterable)
    {
        return PagedSeq$.MODULE$.fromStrings(iterable);
    }

    public static PagedSeq fromStrings(Iterator iterator1)
    {
        return PagedSeq$.MODULE$.fromStrings(iterator1);
    }

    public static PagedSeq fromIterable(scala.collection.immutable.Iterable iterable, ClassTag classtag)
    {
        return PagedSeq$.MODULE$.fromIterable(iterable, classtag);
    }

    public static PagedSeq fromIterator(Iterator iterator1, ClassTag classtag)
    {
        return PagedSeq$.MODULE$.fromIterator(iterator1, classtag);
    }

    public static int UndeterminedEnd()
    {
        return PagedSeq$.MODULE$.UndeterminedEnd();
    }

    public GenericCompanion companion()
    {
        return scala.collection.IndexedSeq.class.companion(this);
    }

    public IndexedSeq seq()
    {
        return scala.collection.IndexedSeq.class.seq(this);
    }

    public int hashCode()
    {
        return scala.collection.IndexedSeqLike.class.hashCode(this);
    }

    public IndexedSeq thisCollection()
    {
        return scala.collection.IndexedSeqLike.class.thisCollection(this);
    }

    public IndexedSeq toCollection(Object repr)
    {
        return scala.collection.IndexedSeqLike.class.toCollection(this, repr);
    }

    public Iterator iterator()
    {
        return scala.collection.IndexedSeqLike.class.iterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.IndexedSeqLike.class.toBuffer(this);
    }

    private Page current()
    {
        return current;
    }

    private void current_$eq(Page x$1)
    {
        current = x$1;
    }

    private Page latest()
    {
        return first1.latest();
    }

    private Page addMore()
    {
        return latest().addMore(more);
    }

    private Page page(int absindex)
    {
        if(absindex < current().start())
            current_$eq(first1);
        for(; absindex >= current().end() && current().next() != null; current_$eq(current().next()));
        for(; absindex >= current().end() && !current().isLast(); current_$eq(addMore()));
        return current();
    }

    public int length()
    {
        do
        {
            if(latest().isLast())
            {
                int i = latest().end();
                Predef$ predef$ = Predef$.MODULE$;
                return RichInt$.MODULE$.min$extension(i, end) - start;
            }
            addMore();
        } while(true);
    }

    public Object apply(int index)
    {
        if(isDefinedAt(index))
            return page(index + start).apply(index + start);
        else
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(index).toString());
    }

    public boolean isDefinedAt(int index)
    {
        if(index < 0 || index >= end - start) goto _L2; else goto _L1
_L1:
        Page p = page(index + start);
        if(index + start >= p.end()) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    public PagedSeq slice(int _start, int _end)
    {
        page(start);
        int s = start + _start;
        int e = _end != 0x7fffffff ? start + _end : _end;
        Page f;
        for(f = first1; f.end() <= s && !f.isLast(); f = f.next());
        return new PagedSeq(more, f, s, e, evidence$3);
    }

    public PagedSeq slice(int start)
    {
        return slice(start, 0x7fffffff);
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        iterator().foreach(new Serializable(buf) {

            public final StringBuilder apply(Object ch)
            {
                return buf$1.append(ch);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final StringBuilder buf$1;

            public 
            {
                this.buf$1 = buf$1;
                super();
            }
        }
);
        return buf.toString();
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile IterableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile IterableView view()
    {
        return view();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile Seq thisCollection()
    {
        return thisCollection();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public PagedSeq(Function3 more, Page first1, int start, int end, ClassTag evidence$3)
    {
        this.more = more;
        this.first1 = first1;
        this.start = start;
        this.end = end;
        this.evidence$3 = evidence$3;
        super();
        scala.collection.IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        current = first1;
    }

    public PagedSeq(Function3 more, ClassTag evidence$4)
    {
        this(more, new Page(0, evidence$4), 0, 0x7fffffff, evidence$4);
    }

    private final Function3 more;
    private final Page first1;
    private final int start;
    private final int end;
    private final ClassTag evidence$3;
    private Page current;

    // Unreferenced inner class scala/collection/immutable/PagedSeq$$anonfun$fromLines$1

/* anonymous class */
    public static class .anonfun.fromLines._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(String line)
        {
            if(!isFirst$1.elem) goto _L2; else goto _L1
_L1:
            isFirst$1.elem = false;
            line;
              goto _L3
_L2:
            (new StringBuilder()).append("\n").append(line).toString();
_L3:
            return;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;
        private final BooleanRef isFirst$1;

            public 
            {
                this.isFirst$1 = isFirst$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/PagedSeq$$anonfun$fromReader$1

/* anonymous class */
    public static class .anonfun.fromReader._cls1 extends AbstractFunction3
        implements Serializable
    {

        public final int apply(char x$4[], int x$5, int x$6)
        {
            return source$3.read(x$4, x$5, x$6);
        }

        public final volatile Object apply(Object v1, Object v2, Object v3)
        {
            return BoxesRunTime.boxToInteger(apply((char[])v1, BoxesRunTime.unboxToInt(v2), BoxesRunTime.unboxToInt(v3)));
        }

        public static final long serialVersionUID = 0L;
        private final Reader source$3;

            public 
            {
                this.source$3 = source$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/PagedSeq$$anonfun$fromStrings$1

/* anonymous class */
    public static class .anonfun.fromStrings._cls1 extends AbstractFunction3
        implements Serializable
    {

        public final int apply(char x$1[], int x$2, int x$3)
        {
            return PagedSeq$.MODULE$.scala$collection$immutable$PagedSeq$$more$1(x$1, x$2, x$3, source$2, current$1);
        }

        public final volatile Object apply(Object v1, Object v2, Object v3)
        {
            return BoxesRunTime.boxToInteger(apply((char[])v1, BoxesRunTime.unboxToInt(v2), BoxesRunTime.unboxToInt(v3)));
        }

        public static final long serialVersionUID = 0L;
        private final Iterator source$2;
        private final ObjectRef current$1;

            public 
            {
                this.source$2 = source$2;
                this.current$1 = current$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/PagedSeq$$anonfun$fromIterator$1

/* anonymous class */
    public static class .anonfun.fromIterator._cls1 extends AbstractFunction3
        implements Serializable
    {

        public final int apply(Object data, int start, int len)
        {
            int i;
            for(i = 0; i < len && source$1.hasNext(); i++)
                ScalaRunTime$.MODULE$.array_update(data, start + i, source$1.next());

            return i != 0 ? i : -1;
        }

        public final volatile Object apply(Object v1, Object v2, Object v3)
        {
            return BoxesRunTime.boxToInteger(apply(v1, BoxesRunTime.unboxToInt(v2), BoxesRunTime.unboxToInt(v3)));
        }

        public static final long serialVersionUID = 0L;
        private final Iterator source$1;

            public 
            {
                this.source$1 = source$1;
                super();
            }
    }

}
