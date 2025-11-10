// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Source.scala

package scala.io;

import java.io.*;
import java.net.URI;
import java.net.URL;
import scala.*;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.io:
//            Codec$, LowPriorityCodecImplicits, Source, BufferedSource, 
//            Codec

public final class Source$
{

    public int DefaultBufSize()
    {
        return DefaultBufSize;
    }

    public BufferedSource stdin()
    {
        return fromInputStream(System.in, Codec$.MODULE$.fallbackSystemCodec());
    }

    public Source fromIterable(final Iterable iterable)
    {
        return (new Source() {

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
).withReset(new Serializable(iterable) {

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
);
    }

    public Source fromChar(char c)
    {
        return fromIterable(Predef$.MODULE$.wrapCharArray(new char[] {
            c
        }));
    }

    public Source fromChars(char chars[])
    {
        return fromIterable(Predef$.MODULE$.wrapCharArray(chars));
    }

    public Source fromString(String s)
    {
        return fromIterable(Predef$.MODULE$.wrapString(s));
    }

    public BufferedSource fromFile(String name, Codec codec)
    {
        return fromFile(new File(name), codec);
    }

    public BufferedSource fromFile(String name, String enc)
    {
        return fromFile(name, Codec$.MODULE$.apply(enc));
    }

    public BufferedSource fromFile(URI uri, Codec codec)
    {
        return fromFile(new File(uri), codec);
    }

    public BufferedSource fromFile(URI uri, String enc)
    {
        return fromFile(uri, Codec$.MODULE$.apply(enc));
    }

    public BufferedSource fromFile(File file, Codec codec)
    {
        return fromFile(file, DefaultBufSize(), codec);
    }

    public BufferedSource fromFile(File file, String enc)
    {
        return fromFile(file, Codec$.MODULE$.apply(enc));
    }

    public BufferedSource fromFile(File file, String enc, int bufferSize)
    {
        return fromFile(file, bufferSize, Codec$.MODULE$.apply(enc));
    }

    public BufferedSource fromFile(File file, int bufferSize, Codec codec)
    {
        FileInputStream inputStream = new FileInputStream(file);
        return (BufferedSource)createBufferedSource(inputStream, bufferSize, new Serializable(file, bufferSize, codec) {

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
, new Serializable(inputStream) {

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
, codec).withDescription((new StringBuilder()).append("file:").append(file.getAbsolutePath()).toString());
    }

    public Source fromBytes(byte bytes[], Codec codec)
    {
        return fromString(new String(bytes, codec.name()));
    }

    public Source fromBytes(byte bytes[], String enc)
    {
        return fromBytes(bytes, Codec$.MODULE$.apply(enc));
    }

    public Source fromRawBytes(byte bytes[])
    {
        return fromString(new String(bytes, Codec$.MODULE$.ISO8859().name()));
    }

    public BufferedSource fromURI(URI uri, Codec codec)
    {
        return fromFile(new File(uri), codec);
    }

    public BufferedSource fromURL(String s, String enc)
    {
        return fromURL(s, Codec$.MODULE$.apply(enc));
    }

    public BufferedSource fromURL(String s, Codec codec)
    {
        return fromURL(new URL(s), codec);
    }

    public BufferedSource fromURL(URL url, String enc)
    {
        return fromURL(url, Codec$.MODULE$.apply(enc));
    }

    public BufferedSource fromURL(URL url, Codec codec)
    {
        return fromInputStream(url.openStream(), codec);
    }

    public BufferedSource createBufferedSource(InputStream inputStream, int bufferSize, Function0 reset, Function0 close, Codec codec)
    {
        Function0 resetFn = ((Function0) (reset != null ? reset : ((Function0) (new Serializable(inputStream, bufferSize, reset, close, codec) {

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
))));
        return (BufferedSource)(new BufferedSource(inputStream, bufferSize, codec)).withReset(resetFn).withClose(close);
    }

    public int createBufferedSource$default$2()
    {
        return DefaultBufSize();
    }

    public Function0 createBufferedSource$default$3()
    {
        return null;
    }

    public Function0 createBufferedSource$default$4()
    {
        return null;
    }

    public BufferedSource fromInputStream(InputStream is, String enc)
    {
        return fromInputStream(is, Codec$.MODULE$.apply(enc));
    }

    public BufferedSource fromInputStream(InputStream is, Codec codec)
    {
        Function0 x$2 = new Serializable(is, codec) {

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
;
        Function0 x$3 = new Serializable(is) {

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
;
        int x$4 = createBufferedSource$default$2();
        return createBufferedSource(is, x$4, x$2, x$3, codec);
    }

    private Source$()
    {
    }

    public static final Source$ MODULE$ = this;
    private final int DefaultBufSize = 2048;

    static 
    {
        new Source$();
    }

    // Unreferenced inner class scala/io/Source$$anonfun$spaces$1

/* anonymous class */
    public class anonfun.spaces._cls1 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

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

}
