// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Codec.scala

package scala.io;

import java.nio.charset.*;
import scala.*;
import scala.collection.Seq;
import scala.runtime.*;

// Referenced classes of package scala.io:
//            Codec$

public class Codec
{

    public static Codec fallbackSystemCodec()
    {
        return Codec$.MODULE$.fallbackSystemCodec();
    }

    public static Codec decoder2codec(CharsetDecoder charsetdecoder)
    {
        return Codec$.MODULE$.decoder2codec(charsetdecoder);
    }

    public static Codec charset2codec(Charset charset)
    {
        return Codec$.MODULE$.charset2codec(charset);
    }

    public static Codec string2codec(String s)
    {
        return Codec$.MODULE$.string2codec(s);
    }

    public static byte[] toUTF8(char ac[], int i, int j)
    {
        return Codec$.MODULE$.toUTF8(ac, i, j);
    }

    public static byte[] toUTF8(CharSequence charsequence)
    {
        return Codec$.MODULE$.toUTF8(charsequence);
    }

    public static char[] fromUTF8(byte abyte0[], int i, int j)
    {
        return Codec$.MODULE$.fromUTF8(abyte0, i, j);
    }

    public static char[] fromUTF8(byte abyte0[])
    {
        return Codec$.MODULE$.fromUTF8(abyte0);
    }

    public static Codec apply(CharsetDecoder charsetdecoder)
    {
        return Codec$.MODULE$.apply(charsetdecoder);
    }

    public static Codec apply(Charset charset)
    {
        return Codec$.MODULE$.apply(charset);
    }

    public static Codec apply(String s)
    {
        return Codec$.MODULE$.apply(s);
    }

    public static Codec _mthdefault()
    {
        return Codec$.MODULE$._mthdefault();
    }

    public static Codec fileEncodingCodec()
    {
        return Codec$.MODULE$.fileEncodingCodec();
    }

    public static Codec defaultCharsetCodec()
    {
        return Codec$.MODULE$.defaultCharsetCodec();
    }

    public static Codec UTF8()
    {
        return Codec$.MODULE$.UTF8();
    }

    public static Codec ISO8859()
    {
        return Codec$.MODULE$.ISO8859();
    }

    public Charset charSet()
    {
        return charSet;
    }

    public String toString()
    {
        return name();
    }

    public Codec onMalformedInput(CodingErrorAction newAction)
    {
        scala$io$Codec$$_onMalformedInput = newAction;
        return this;
    }

    public Codec onUnmappableCharacter(CodingErrorAction newAction)
    {
        scala$io$Codec$$_onUnmappableCharacter = newAction;
        return this;
    }

    public Codec decodingReplaceWith(String newReplacement)
    {
        scala$io$Codec$$_decodingReplacement = newReplacement;
        return this;
    }

    public Codec encodingReplaceWith(byte newReplacement[])
    {
        scala$io$Codec$$_encodingReplacement = newReplacement;
        return this;
    }

    public Codec onCodingException(Function1 handler)
    {
        _onCodingException = handler;
        return this;
    }

    public String name()
    {
        return charSet().name();
    }

    public CharsetEncoder encoder()
    {
        return (CharsetEncoder)applyFunctions(charSet().newEncoder(), Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
            new Tuple2(new Serializable() {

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
                if(Codec.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Codec.this;
                    super();
                    return;
                }
            }
            }
, BoxesRunTime.boxToBoolean(scala$io$Codec$$_onMalformedInput != null)), new Tuple2(new Serializable() {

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
                if(Codec.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Codec.this;
                    super();
                    return;
                }
            }
            }
, BoxesRunTime.boxToBoolean(scala$io$Codec$$_onUnmappableCharacter != null)), new Tuple2(new Serializable() {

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
                if(Codec.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Codec.this;
                    super();
                    return;
                }
            }
            }
, BoxesRunTime.boxToBoolean(scala$io$Codec$$_encodingReplacement != null))
        })));
    }

    public CharsetDecoder decoder()
    {
        return (CharsetDecoder)applyFunctions(charSet().newDecoder(), Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
            new Tuple2(new Serializable() {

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
                if(Codec.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Codec.this;
                    super();
                    return;
                }
            }
            }
, BoxesRunTime.boxToBoolean(scala$io$Codec$$_onMalformedInput != null)), new Tuple2(new Serializable() {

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
                if(Codec.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Codec.this;
                    super();
                    return;
                }
            }
            }
, BoxesRunTime.boxToBoolean(scala$io$Codec$$_onUnmappableCharacter != null)), new Tuple2(new Serializable() {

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
                if(Codec.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Codec.this;
                    super();
                    return;
                }
            }
            }
, BoxesRunTime.boxToBoolean(scala$io$Codec$$_decodingReplacement != null))
        })));
    }

    public int wrap(Function0 body)
    {
        body.apply$mcI$sp();
          goto _L1
        CharacterCodingException charactercodingexception;
        charactercodingexception;
        BoxesRunTime.unboxToInt(_onCodingException.apply(charactercodingexception));
_L1:
        return;
    }

    private Object applyFunctions(Object x, Seq fs)
    {
        return fs.foldLeft(x, new Serializable() {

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
);
    }

    public Codec(Charset charSet)
    {
        this.charSet = charSet;
        super();
        scala$io$Codec$$_onMalformedInput = null;
        scala$io$Codec$$_onUnmappableCharacter = null;
        scala$io$Codec$$_encodingReplacement = null;
        scala$io$Codec$$_decodingReplacement = null;
        _onCodingException = new Serializable() {

            public final Nothing$ apply(CharacterCodingException e)
            {
                throw e;
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((CharacterCodingException)v1);
            }

            public static final long serialVersionUID = 0L;

        }
;
    }

    private final Charset charSet;
    public CodingErrorAction scala$io$Codec$$_onMalformedInput;
    public CodingErrorAction scala$io$Codec$$_onUnmappableCharacter;
    public byte scala$io$Codec$$_encodingReplacement[];
    public String scala$io$Codec$$_decodingReplacement;
    private Function1 _onCodingException;

    // Unreferenced inner class scala/io/Codec$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends Codec
    {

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

}
