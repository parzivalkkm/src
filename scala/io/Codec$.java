// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Codec.scala

package scala.io;

import java.nio.*;
import java.nio.charset.*;
import scala.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.util.Properties$;

// Referenced classes of package scala.io:
//            LowPriorityCodecImplicits, Codec

public final class Codec$
    implements LowPriorityCodecImplicits
{

    public Codec fallbackSystemCodec()
    {
        return LowPriorityCodecImplicits.class.fallbackSystemCodec(this);
    }

    public final Codec ISO8859()
    {
        return ISO8859;
    }

    public final Codec UTF8()
    {
        return UTF8;
    }

    public Codec defaultCharsetCodec()
    {
        return apply(Charset.defaultCharset());
    }

    public Codec fileEncodingCodec()
    {
        return apply(Properties$.MODULE$.encodingString());
    }

    public Codec _mthdefault()
    {
        return defaultCharsetCodec();
    }

    public Codec apply(String encoding)
    {
        return new Codec(Charset.forName(encoding));
    }

    public Codec apply(Charset charSet)
    {
        return new Codec(charSet);
    }

    public Codec apply(CharsetDecoder decoder)
    {
        return new Codec(decoder, decoder) {

            public CharsetDecoder decoder()
            {
                return _decoder$1;
            }

            private final CharsetDecoder _decoder$1;

            public 
            {
                this._decoder$1 = _decoder$1;
                super(decoder$1.charset());
            }
        }
;
    }

    public char[] fromUTF8(byte bytes[])
    {
        return fromUTF8(bytes, 0, bytes.length);
    }

    public char[] fromUTF8(byte bytes[], int offset, int len)
    {
        ByteBuffer bbuffer = ByteBuffer.wrap(bytes, offset, len);
        CharBuffer cbuffer = UTF8().charSet().decode(bbuffer);
        char chars[] = new char[cbuffer.remaining()];
        cbuffer.get(chars);
        return chars;
    }

    public byte[] toUTF8(CharSequence cs)
    {
        CharBuffer cbuffer = CharBuffer.wrap(cs, 0, cs.length());
        ByteBuffer bbuffer = UTF8().charSet().encode(cbuffer);
        byte bytes[] = new byte[bbuffer.remaining()];
        bbuffer.get(bytes);
        return bytes;
    }

    public byte[] toUTF8(char chars[], int offset, int len)
    {
        CharBuffer cbuffer = CharBuffer.wrap(chars, offset, len);
        ByteBuffer bbuffer = UTF8().charSet().encode(cbuffer);
        byte bytes[] = new byte[bbuffer.remaining()];
        bbuffer.get(bytes);
        return bytes;
    }

    public Codec string2codec(String s)
    {
        return apply(s);
    }

    public Codec charset2codec(Charset c)
    {
        return apply(c);
    }

    public Codec decoder2codec(CharsetDecoder cd)
    {
        return apply(cd);
    }

    private Codec$()
    {
        LowPriorityCodecImplicits.class.$init$(this);
    }

    public static final Codec$ MODULE$ = this;
    private final Codec ISO8859 = new Codec(Charset.forName("ISO-8859-1"));
    private final Codec UTF8 = new Codec(Charset.forName("UTF-8"));

    static 
    {
        new Codec$();
    }

    // Unreferenced inner class scala/io/Codec$$anonfun$encoder$1

/* anonymous class */
    public class anonfun.encoder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final CharsetEncoder apply(CharsetEncoder x$1)
        {
            return x$1.onMalformedInput($outer.scala$io$Codec$$_onMalformedInput);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((CharsetEncoder)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Codec $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/io/Codec$$anonfun$encoder$2

/* anonymous class */
    public class anonfun.encoder._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final CharsetEncoder apply(CharsetEncoder x$2)
        {
            return x$2.onUnmappableCharacter($outer.scala$io$Codec$$_onUnmappableCharacter);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((CharsetEncoder)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Codec $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/io/Codec$$anonfun$encoder$3

/* anonymous class */
    public class anonfun.encoder._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final CharsetEncoder apply(CharsetEncoder x$3)
        {
            return x$3.replaceWith($outer.scala$io$Codec$$_encodingReplacement);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((CharsetEncoder)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Codec $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/io/Codec$$anonfun$decoder$1

/* anonymous class */
    public class anonfun.decoder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final CharsetDecoder apply(CharsetDecoder x$4)
        {
            return x$4.onMalformedInput($outer.scala$io$Codec$$_onMalformedInput);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((CharsetDecoder)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Codec $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/io/Codec$$anonfun$decoder$2

/* anonymous class */
    public class anonfun.decoder._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final CharsetDecoder apply(CharsetDecoder x$5)
        {
            return x$5.onUnmappableCharacter($outer.scala$io$Codec$$_onUnmappableCharacter);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((CharsetDecoder)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Codec $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/io/Codec$$anonfun$decoder$3

/* anonymous class */
    public class anonfun.decoder._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final CharsetDecoder apply(CharsetDecoder x$6)
        {
            return x$6.replaceWith($outer.scala$io$Codec$$_decodingReplacement);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((CharsetDecoder)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Codec $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/io/Codec$$anonfun$applyFunctions$1

/* anonymous class */
    public class anonfun.applyFunctions._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Tuple2 pair)
        {
            if(pair != null)
                return pair._2$mcZ$sp() ? ((Function1)pair._1()).apply(x) : x;
            else
                throw new MatchError(pair);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply(v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
