// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PagedSeq.scala

package scala.collection.immutable;

import java.io.*;
import scala.Predef$;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.io.Source;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            PagedSeq, Iterable

public final class PagedSeq$
{

    public final int UndeterminedEnd()
    {
        return 0x7fffffff;
    }

    public PagedSeq fromIterator(Iterator source, ClassTag evidence$1)
    {
        return new PagedSeq(new Serializable(source) {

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
, evidence$1);
    }

    public PagedSeq fromIterable(Iterable source, ClassTag evidence$2)
    {
        return fromIterator(source.iterator(), evidence$2);
    }

    public PagedSeq fromStrings(Iterator source)
    {
        ObjectRef current = new ObjectRef("");
        return new PagedSeq(new Serializable(source, current) {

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
, ClassTag$.MODULE$.Char());
    }

    public PagedSeq fromStrings(Iterable source)
    {
        return fromStrings(source.iterator());
    }

    public PagedSeq fromLines(Iterator source)
    {
        BooleanRef isFirst = new BooleanRef(true);
        return fromStrings(source.map(new Serializable(isFirst) {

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
));
    }

    public PagedSeq fromLines(Iterable source)
    {
        return fromLines(source.iterator());
    }

    public PagedSeq fromReader(Reader source)
    {
        return new PagedSeq(new Serializable(source) {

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
, ClassTag$.MODULE$.Char());
    }

    public PagedSeq fromFile(File source)
    {
        return fromReader(new FileReader(source));
    }

    public PagedSeq fromFile(String source)
    {
        return fromFile(new File(source));
    }

    public PagedSeq fromSource(Source source)
    {
        return fromLines(source.getLines());
    }

    public final int scala$collection$immutable$PagedSeq$$more$1(char data[], int start, int len, Iterator source$2, ObjectRef current$1)
    {
_L7:
        if(((String)current$1.elem).length() == 0) goto _L2; else goto _L1
_L1:
        int cnt;
        int i = ((String)current$1.elem).length();
        Predef$ predef$ = Predef$.MODULE$;
        cnt = RichInt$.MODULE$.min$extension(i, len);
        ((String)current$1.elem).getChars(0, cnt, data, start);
        current$1.elem = ((String)current$1.elem).substring(cnt);
        if(cnt != len) goto _L4; else goto _L3
_L3:
        cnt;
          goto _L5
_L4:
        int j;
        j = scala$collection$immutable$PagedSeq$$more$1(data, start + cnt, len - cnt, source$2, current$1);
        Predef$ predef$1 = Predef$.MODULE$;
        RichInt$.MODULE$.max$extension(j, 0) + cnt;
          goto _L5
_L2:
        if(!source$2.hasNext())
            break; /* Loop/switch isn't completed */
        current$1.elem = (String)source$2.next();
        if(true) goto _L7; else goto _L6
_L6:
        -1;
_L5:
        return;
    }

    private PagedSeq$()
    {
    }

    public static final PagedSeq$ MODULE$ = this;
    private final int UndeterminedEnd;

    static 
    {
        new PagedSeq$();
    }

    // Unreferenced inner class scala/collection/immutable/PagedSeq$$anonfun$toString$1

/* anonymous class */
    public class anonfun.toString._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}
