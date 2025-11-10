// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseEncoding.java

package com.google.common.io;

import com.google.common.base.*;
import com.google.common.math.IntMath;
import java.io.*;
import java.math.RoundingMode;
import java.util.Arrays;

// Referenced classes of package com.google.common.io:
//            CharSink, ByteSink, CharSource, ByteSource

public abstract class BaseEncoding
{
    static final class SeparatedBaseEncoding extends BaseEncoding
    {

        CharSequence trimTrailingPadding(CharSequence chars)
        {
            return _flddelegate.trimTrailingPadding(chars);
        }

        int maxEncodedSize(int bytes)
        {
            int unseparatedSize = _flddelegate.maxEncodedSize(bytes);
            return unseparatedSize + separator.length() * IntMath.divide(Math.max(0, unseparatedSize - 1), afterEveryChars, RoundingMode.FLOOR);
        }

        public OutputStream encodingStream(Writer output)
        {
            return _flddelegate.encodingStream(separatingWriter(output, separator, afterEveryChars));
        }

        void encodeTo(Appendable target, byte bytes[], int off, int len)
            throws IOException
        {
            _flddelegate.encodeTo(separatingAppendable(target, separator, afterEveryChars), bytes, off, len);
        }

        int maxDecodedSize(int chars)
        {
            return _flddelegate.maxDecodedSize(chars);
        }

        public boolean canDecode(CharSequence chars)
        {
            StringBuilder builder = new StringBuilder();
            for(int i = 0; i < chars.length(); i++)
            {
                char c = chars.charAt(i);
                if(separator.indexOf(c) < 0)
                    builder.append(c);
            }

            return _flddelegate.canDecode(builder);
        }

        int decodeTo(byte target[], CharSequence chars)
            throws DecodingException
        {
            StringBuilder stripped = new StringBuilder(chars.length());
            for(int i = 0; i < chars.length(); i++)
            {
                char c = chars.charAt(i);
                if(separator.indexOf(c) < 0)
                    stripped.append(c);
            }

            return _flddelegate.decodeTo(target, stripped);
        }

        public InputStream decodingStream(Reader reader)
        {
            return _flddelegate.decodingStream(ignoringReader(reader, separator));
        }

        public BaseEncoding omitPadding()
        {
            return _flddelegate.omitPadding().withSeparator(separator, afterEveryChars);
        }

        public BaseEncoding withPadChar(char padChar)
        {
            return _flddelegate.withPadChar(padChar).withSeparator(separator, afterEveryChars);
        }

        public BaseEncoding withSeparator(String separator, int afterEveryChars)
        {
            throw new UnsupportedOperationException("Already have a separator");
        }

        public BaseEncoding upperCase()
        {
            return _flddelegate.upperCase().withSeparator(separator, afterEveryChars);
        }

        public BaseEncoding lowerCase()
        {
            return _flddelegate.lowerCase().withSeparator(separator, afterEveryChars);
        }

        public String toString()
        {
            return (new StringBuilder()).append(_flddelegate).append(".withSeparator(\"").append(separator).append("\", ").append(afterEveryChars).append(")").toString();
        }

        private final BaseEncoding _flddelegate;
        private final String separator;
        private final int afterEveryChars;

        SeparatedBaseEncoding(BaseEncoding delegate, String separator, int afterEveryChars)
        {
            _flddelegate = (BaseEncoding)Preconditions.checkNotNull(delegate);
            this.separator = (String)Preconditions.checkNotNull(separator);
            this.afterEveryChars = afterEveryChars;
            Preconditions.checkArgument(afterEveryChars > 0, "Cannot add a separator after every %s chars", afterEveryChars);
        }
    }

    static final class Base64Encoding extends StandardBaseEncoding
    {

        void encodeTo(Appendable target, byte bytes[], int off, int len)
            throws IOException
        {
            Preconditions.checkNotNull(target);
            Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            int i = off;
            for(int remaining = len; remaining >= 3; remaining -= 3)
            {
                int chunk = (bytes[i++] & 0xff) << 16 | (bytes[i++] & 0xff) << 8 | bytes[i++] & 0xff;
                target.append(alphabet.encode(chunk >>> 18));
                target.append(alphabet.encode(chunk >>> 12 & 0x3f));
                target.append(alphabet.encode(chunk >>> 6 & 0x3f));
                target.append(alphabet.encode(chunk & 0x3f));
            }

            if(i < off + len)
                encodeChunkTo(target, bytes, i, (off + len) - i);
        }

        int decodeTo(byte target[], CharSequence chars)
            throws DecodingException
        {
            Preconditions.checkNotNull(target);
            chars = trimTrailingPadding(chars);
            if(!alphabet.isValidPaddingStartPosition(chars.length()))
                throw new DecodingException((new StringBuilder()).append("Invalid input length ").append(chars.length()).toString());
            int bytesWritten = 0;
            int i = 0;
            do
            {
                if(i >= chars.length())
                    break;
                int chunk = alphabet.decode(chars.charAt(i++)) << 18;
                chunk |= alphabet.decode(chars.charAt(i++)) << 12;
                target[bytesWritten++] = (byte)(chunk >>> 16);
                if(i < chars.length())
                {
                    chunk |= alphabet.decode(chars.charAt(i++)) << 6;
                    target[bytesWritten++] = (byte)(chunk >>> 8 & 0xff);
                    if(i < chars.length())
                    {
                        chunk |= alphabet.decode(chars.charAt(i++));
                        target[bytesWritten++] = (byte)(chunk & 0xff);
                    }
                }
            } while(true);
            return bytesWritten;
        }

        BaseEncoding newInstance(Alphabet alphabet, Character paddingChar)
        {
            return new Base64Encoding(alphabet, paddingChar);
        }

        Base64Encoding(String name, String alphabetChars, Character paddingChar)
        {
            this(new Alphabet(name, alphabetChars.toCharArray()), paddingChar);
        }

        private Base64Encoding(Alphabet alphabet, Character paddingChar)
        {
            super(alphabet, paddingChar);
            Preconditions.checkArgument(alphabet.chars.length == 64);
        }
    }

    static final class Base16Encoding extends StandardBaseEncoding
    {

        void encodeTo(Appendable target, byte bytes[], int off, int len)
            throws IOException
        {
            Preconditions.checkNotNull(target);
            Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            for(int i = 0; i < len; i++)
            {
                int b = bytes[off + i] & 0xff;
                target.append(encoding[b]);
                target.append(encoding[b | 0x100]);
            }

        }

        int decodeTo(byte target[], CharSequence chars)
            throws DecodingException
        {
            Preconditions.checkNotNull(target);
            if(chars.length() % 2 == 1)
                throw new DecodingException((new StringBuilder()).append("Invalid input length ").append(chars.length()).toString());
            int bytesWritten = 0;
            for(int i = 0; i < chars.length(); i += 2)
            {
                int decoded = alphabet.decode(chars.charAt(i)) << 4 | alphabet.decode(chars.charAt(i + 1));
                target[bytesWritten++] = (byte)decoded;
            }

            return bytesWritten;
        }

        BaseEncoding newInstance(Alphabet alphabet, Character paddingChar)
        {
            return new Base16Encoding(alphabet);
        }

        final char encoding[];

        Base16Encoding(String name, String alphabetChars)
        {
            this(new Alphabet(name, alphabetChars.toCharArray()));
        }

        private Base16Encoding(Alphabet alphabet)
        {
            super(alphabet, null);
            encoding = new char[512];
            Preconditions.checkArgument(alphabet.chars.length == 16);
            for(int i = 0; i < 256; i++)
            {
                encoding[i] = alphabet.encode(i >>> 4);
                encoding[i | 0x100] = alphabet.encode(i & 0xf);
            }

        }
    }

    static class StandardBaseEncoding extends BaseEncoding
    {

        int maxEncodedSize(int bytes)
        {
            return alphabet.charsPerChunk * IntMath.divide(bytes, alphabet.bytesPerChunk, RoundingMode.CEILING);
        }

        public OutputStream encodingStream(final Writer out)
        {
            Preconditions.checkNotNull(out);
            return new OutputStream() {

                public void write(int b)
                    throws IOException
                {
                    bitBuffer <<= 8;
                    bitBuffer |= b & 0xff;
                    for(bitBufferLength += 8; bitBufferLength >= alphabet.bitsPerChar; bitBufferLength -= alphabet.bitsPerChar)
                    {
                        int charIndex = bitBuffer >> bitBufferLength - alphabet.bitsPerChar & alphabet.mask;
                        out.write(alphabet.encode(charIndex));
                        writtenChars++;
                    }

                }

                public void flush()
                    throws IOException
                {
                    out.flush();
                }

                public void close()
                    throws IOException
                {
                    if(bitBufferLength > 0)
                    {
                        int charIndex = bitBuffer << alphabet.bitsPerChar - bitBufferLength & alphabet.mask;
                        out.write(alphabet.encode(charIndex));
                        writtenChars++;
                        if(paddingChar != null)
                            for(; writtenChars % alphabet.charsPerChunk != 0; writtenChars++)
                                out.write(paddingChar.charValue());

                    }
                    out.close();
                }

                int bitBuffer;
                int bitBufferLength;
                int writtenChars;
                final Writer val$out;
                final StandardBaseEncoding this$0;

                
                {
                    this.this$0 = StandardBaseEncoding.this;
                    out = writer;
                    super();
                    bitBuffer = 0;
                    bitBufferLength = 0;
                    writtenChars = 0;
                }
            }
;
        }

        void encodeTo(Appendable target, byte bytes[], int off, int len)
            throws IOException
        {
            Preconditions.checkNotNull(target);
            Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            for(int i = 0; i < len; i += alphabet.bytesPerChunk)
                encodeChunkTo(target, bytes, off + i, Math.min(alphabet.bytesPerChunk, len - i));

        }

        void encodeChunkTo(Appendable target, byte bytes[], int off, int len)
            throws IOException
        {
            Preconditions.checkNotNull(target);
            Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            Preconditions.checkArgument(len <= alphabet.bytesPerChunk);
            long bitBuffer = 0L;
            for(int i = 0; i < len; i++)
            {
                bitBuffer |= bytes[off + i] & 0xff;
                bitBuffer <<= 8;
            }

            int bitOffset = (len + 1) * 8 - alphabet.bitsPerChar;
            int bitsProcessed;
            for(bitsProcessed = 0; bitsProcessed < len * 8; bitsProcessed += alphabet.bitsPerChar)
            {
                int charIndex = (int)(bitBuffer >>> bitOffset - bitsProcessed) & alphabet.mask;
                target.append(alphabet.encode(charIndex));
            }

            if(paddingChar != null)
                for(; bitsProcessed < alphabet.bytesPerChunk * 8; bitsProcessed += alphabet.bitsPerChar)
                    target.append(paddingChar.charValue());

        }

        int maxDecodedSize(int chars)
        {
            return (int)(((long)alphabet.bitsPerChar * (long)chars + 7L) / 8L);
        }

        CharSequence trimTrailingPadding(CharSequence chars)
        {
            Preconditions.checkNotNull(chars);
            if(paddingChar == null)
                return chars;
            char padChar = paddingChar.charValue();
            int l;
            for(l = chars.length() - 1; l >= 0 && chars.charAt(l) == padChar; l--);
            return chars.subSequence(0, l + 1);
        }

        public boolean canDecode(CharSequence chars)
        {
            Preconditions.checkNotNull(chars);
            chars = trimTrailingPadding(chars);
            if(!alphabet.isValidPaddingStartPosition(chars.length()))
                return false;
            for(int i = 0; i < chars.length(); i++)
                if(!alphabet.canDecode(chars.charAt(i)))
                    return false;

            return true;
        }

        int decodeTo(byte target[], CharSequence chars)
            throws DecodingException
        {
            Preconditions.checkNotNull(target);
            chars = trimTrailingPadding(chars);
            if(!alphabet.isValidPaddingStartPosition(chars.length()))
                throw new DecodingException((new StringBuilder()).append("Invalid input length ").append(chars.length()).toString());
            int bytesWritten = 0;
            for(int charIdx = 0; charIdx < chars.length(); charIdx += alphabet.charsPerChunk)
            {
                long chunk = 0L;
                int charsProcessed = 0;
                for(int i = 0; i < alphabet.charsPerChunk; i++)
                {
                    chunk <<= alphabet.bitsPerChar;
                    if(charIdx + i < chars.length())
                        chunk |= alphabet.decode(chars.charAt(charIdx + charsProcessed++));
                }

                int minOffset = alphabet.bytesPerChunk * 8 - charsProcessed * alphabet.bitsPerChar;
                for(int offset = (alphabet.bytesPerChunk - 1) * 8; offset >= minOffset; offset -= 8)
                    target[bytesWritten++] = (byte)(int)(chunk >>> offset & 255L);

            }

            return bytesWritten;
        }

        public InputStream decodingStream(final Reader reader)
        {
            Preconditions.checkNotNull(reader);
            return new InputStream() {

                public int read()
                    throws IOException
                {
                    do
                    {
                        char ch;
                        do
                        {
                            int readChar = reader.read();
                            if(readChar == -1)
                                if(!hitPadding && !alphabet.isValidPaddingStartPosition(readChars))
                                    throw new DecodingException((new StringBuilder()).append("Invalid input length ").append(readChars).toString());
                                else
                                    return -1;
                            readChars++;
                            ch = (char)readChar;
                            if(paddingChar == null || paddingChar.charValue() != ch)
                                break;
                            if(!hitPadding && (readChars == 1 || !alphabet.isValidPaddingStartPosition(readChars - 1)))
                                throw new DecodingException((new StringBuilder()).append("Padding cannot start at index ").append(readChars).toString());
                            hitPadding = true;
                        } while(true);
                        if(hitPadding)
                            throw new DecodingException((new StringBuilder()).append("Expected padding character but found '").append(ch).append("' at index ").append(readChars).toString());
                        bitBuffer <<= alphabet.bitsPerChar;
                        bitBuffer |= alphabet.decode(ch);
                        bitBufferLength += alphabet.bitsPerChar;
                    } while(bitBufferLength < 8);
                    bitBufferLength -= 8;
                    return bitBuffer >> bitBufferLength & 0xff;
                }

                public void close()
                    throws IOException
                {
                    reader.close();
                }

                int bitBuffer;
                int bitBufferLength;
                int readChars;
                boolean hitPadding;
                final Reader val$reader;
                final StandardBaseEncoding this$0;

                
                {
                    this.this$0 = StandardBaseEncoding.this;
                    reader = reader1;
                    super();
                    bitBuffer = 0;
                    bitBufferLength = 0;
                    readChars = 0;
                    hitPadding = false;
                }
            }
;
        }

        public BaseEncoding omitPadding()
        {
            return ((BaseEncoding) (paddingChar != null ? newInstance(alphabet, null) : this));
        }

        public BaseEncoding withPadChar(char padChar)
        {
            if(8 % alphabet.bitsPerChar == 0 || paddingChar != null && paddingChar.charValue() == padChar)
                return this;
            else
                return newInstance(alphabet, Character.valueOf(padChar));
        }

        public BaseEncoding withSeparator(String separator, int afterEveryChars)
        {
            for(int i = 0; i < separator.length(); i++)
                Preconditions.checkArgument(!alphabet.matches(separator.charAt(i)), "Separator (%s) cannot contain alphabet characters", separator);

            if(paddingChar != null)
                Preconditions.checkArgument(separator.indexOf(paddingChar.charValue()) < 0, "Separator (%s) cannot contain padding character", separator);
            return new SeparatedBaseEncoding(this, separator, afterEveryChars);
        }

        public BaseEncoding upperCase()
        {
            BaseEncoding result = upperCase;
            if(result == null)
            {
                Alphabet upper = alphabet.upperCase();
                result = upperCase = ((BaseEncoding) (upper != alphabet ? newInstance(upper, paddingChar) : ((BaseEncoding) (this))));
            }
            return result;
        }

        public BaseEncoding lowerCase()
        {
            BaseEncoding result = lowerCase;
            if(result == null)
            {
                Alphabet lower = alphabet.lowerCase();
                result = lowerCase = ((BaseEncoding) (lower != alphabet ? newInstance(lower, paddingChar) : ((BaseEncoding) (this))));
            }
            return result;
        }

        BaseEncoding newInstance(Alphabet alphabet, Character paddingChar)
        {
            return new StandardBaseEncoding(alphabet, paddingChar);
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder("BaseEncoding.");
            builder.append(alphabet.toString());
            if(8 % alphabet.bitsPerChar != 0)
                if(paddingChar == null)
                    builder.append(".omitPadding()");
                else
                    builder.append(".withPadChar('").append(paddingChar).append("')");
            return builder.toString();
        }

        public boolean equals(Object other)
        {
            if(other instanceof StandardBaseEncoding)
            {
                StandardBaseEncoding that = (StandardBaseEncoding)other;
                return alphabet.equals(that.alphabet) && Objects.equal(paddingChar, that.paddingChar);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return alphabet.hashCode() ^ Objects.hashCode(new Object[] {
                paddingChar
            });
        }

        final Alphabet alphabet;
        final Character paddingChar;
        private transient BaseEncoding upperCase;
        private transient BaseEncoding lowerCase;

        StandardBaseEncoding(String name, String alphabetChars, Character paddingChar)
        {
            this(new Alphabet(name, alphabetChars.toCharArray()), paddingChar);
        }

        StandardBaseEncoding(Alphabet alphabet, Character paddingChar)
        {
            this.alphabet = (Alphabet)Preconditions.checkNotNull(alphabet);
            Preconditions.checkArgument(paddingChar == null || !alphabet.matches(paddingChar.charValue()), "Padding character %s was already in alphabet", paddingChar);
            this.paddingChar = paddingChar;
        }
    }

    private static final class Alphabet
    {

        char encode(int bits)
        {
            return chars[bits];
        }

        boolean isValidPaddingStartPosition(int index)
        {
            return validPadding[index % charsPerChunk];
        }

        boolean canDecode(char ch)
        {
            return ch <= '\177' && decodabet[ch] != -1;
        }

        int decode(char ch)
            throws DecodingException
        {
            if(ch > '\177')
                throw new DecodingException((new StringBuilder()).append("Unrecognized character: 0x").append(Integer.toHexString(ch)).toString());
            int result = decodabet[ch];
            if(result == -1)
            {
                if(ch <= ' ' || ch == '\177')
                    throw new DecodingException((new StringBuilder()).append("Unrecognized character: 0x").append(Integer.toHexString(ch)).toString());
                else
                    throw new DecodingException((new StringBuilder()).append("Unrecognized character: ").append(ch).toString());
            } else
            {
                return result;
            }
        }

        private boolean hasLowerCase()
        {
            char ac[] = chars;
            int i = ac.length;
            for(int j = 0; j < i; j++)
            {
                char c = ac[j];
                if(Ascii.isLowerCase(c))
                    return true;
            }

            return false;
        }

        private boolean hasUpperCase()
        {
            char ac[] = chars;
            int i = ac.length;
            for(int j = 0; j < i; j++)
            {
                char c = ac[j];
                if(Ascii.isUpperCase(c))
                    return true;
            }

            return false;
        }

        Alphabet upperCase()
        {
            if(!hasLowerCase())
                return this;
            Preconditions.checkState(!hasUpperCase(), "Cannot call upperCase() on a mixed-case alphabet");
            char upperCased[] = new char[chars.length];
            for(int i = 0; i < chars.length; i++)
                upperCased[i] = Ascii.toUpperCase(chars[i]);

            return new Alphabet((new StringBuilder()).append(name).append(".upperCase()").toString(), upperCased);
        }

        Alphabet lowerCase()
        {
            if(!hasUpperCase())
                return this;
            Preconditions.checkState(!hasLowerCase(), "Cannot call lowerCase() on a mixed-case alphabet");
            char lowerCased[] = new char[chars.length];
            for(int i = 0; i < chars.length; i++)
                lowerCased[i] = Ascii.toLowerCase(chars[i]);

            return new Alphabet((new StringBuilder()).append(name).append(".lowerCase()").toString(), lowerCased);
        }

        public boolean matches(char c)
        {
            return c < decodabet.length && decodabet[c] != -1;
        }

        public String toString()
        {
            return name;
        }

        public boolean equals(Object other)
        {
            if(other instanceof Alphabet)
            {
                Alphabet that = (Alphabet)other;
                return Arrays.equals(chars, that.chars);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Arrays.hashCode(chars);
        }

        private final String name;
        private final char chars[];
        final int mask;
        final int bitsPerChar;
        final int charsPerChunk;
        final int bytesPerChunk;
        private final byte decodabet[];
        private final boolean validPadding[];


        Alphabet(String name, char chars[])
        {
            this.name = (String)Preconditions.checkNotNull(name);
            this.chars = (char[])Preconditions.checkNotNull(chars);
            try
            {
                bitsPerChar = IntMath.log2(chars.length, RoundingMode.UNNECESSARY);
            }
            catch(ArithmeticException e)
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Illegal alphabet length ").append(chars.length).toString(), e);
            }
            int gcd = Math.min(8, Integer.lowestOneBit(bitsPerChar));
            try
            {
                charsPerChunk = 8 / gcd;
                bytesPerChunk = bitsPerChar / gcd;
            }
            catch(ArithmeticException e)
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Illegal alphabet ").append(new String(chars)).toString(), e);
            }
            mask = chars.length - 1;
            byte decodabet[] = new byte[128];
            Arrays.fill(decodabet, (byte)-1);
            for(int i = 0; i < chars.length; i++)
            {
                char c = chars[i];
                Preconditions.checkArgument(c < decodabet.length, "Non-ASCII character: %s", c);
                Preconditions.checkArgument(decodabet[c] == -1, "Duplicate character: %s", c);
                decodabet[c] = (byte)i;
            }

            this.decodabet = decodabet;
            boolean validPadding[] = new boolean[charsPerChunk];
            for(int i = 0; i < bytesPerChunk; i++)
                validPadding[IntMath.divide(i * 8, bitsPerChar, RoundingMode.CEILING)] = true;

            this.validPadding = validPadding;
        }
    }

    public static final class DecodingException extends IOException
    {

        DecodingException(String message)
        {
            super(message);
        }

        DecodingException(Throwable cause)
        {
            super(cause);
        }
    }


    BaseEncoding()
    {
    }

    public String encode(byte bytes[])
    {
        return encode(bytes, 0, bytes.length);
    }

    public final String encode(byte bytes[], int off, int len)
    {
        Preconditions.checkPositionIndexes(off, off + len, bytes.length);
        StringBuilder result = new StringBuilder(maxEncodedSize(len));
        try
        {
            encodeTo(result, bytes, off, len);
        }
        catch(IOException impossible)
        {
            throw new AssertionError(impossible);
        }
        return result.toString();
    }

    public abstract OutputStream encodingStream(Writer writer);

    public final ByteSink encodingSink(final CharSink encodedSink)
    {
        Preconditions.checkNotNull(encodedSink);
        return new ByteSink() {

            public OutputStream openStream()
                throws IOException
            {
                return encodingStream(encodedSink.openStream());
            }

            final CharSink val$encodedSink;
            final BaseEncoding this$0;

            
            {
                this.this$0 = BaseEncoding.this;
                encodedSink = charsink;
                super();
            }
        }
;
    }

    private static byte[] extract(byte result[], int length)
    {
        if(length == result.length)
        {
            return result;
        } else
        {
            byte trunc[] = new byte[length];
            System.arraycopy(result, 0, trunc, 0, length);
            return trunc;
        }
    }

    public abstract boolean canDecode(CharSequence charsequence);

    public final byte[] decode(CharSequence chars)
    {
        try
        {
            return decodeChecked(chars);
        }
        catch(DecodingException badInput)
        {
            throw new IllegalArgumentException(badInput);
        }
    }

    final byte[] decodeChecked(CharSequence chars)
        throws DecodingException
    {
        chars = trimTrailingPadding(chars);
        byte tmp[] = new byte[maxDecodedSize(chars.length())];
        int len = decodeTo(tmp, chars);
        return extract(tmp, len);
    }

    public abstract InputStream decodingStream(Reader reader);

    public final ByteSource decodingSource(final CharSource encodedSource)
    {
        Preconditions.checkNotNull(encodedSource);
        return new ByteSource() {

            public InputStream openStream()
                throws IOException
            {
                return decodingStream(encodedSource.openStream());
            }

            final CharSource val$encodedSource;
            final BaseEncoding this$0;

            
            {
                this.this$0 = BaseEncoding.this;
                encodedSource = charsource;
                super();
            }
        }
;
    }

    abstract int maxEncodedSize(int i);

    abstract void encodeTo(Appendable appendable, byte abyte0[], int i, int j)
        throws IOException;

    abstract int maxDecodedSize(int i);

    abstract int decodeTo(byte abyte0[], CharSequence charsequence)
        throws DecodingException;

    CharSequence trimTrailingPadding(CharSequence chars)
    {
        return (CharSequence)Preconditions.checkNotNull(chars);
    }

    public abstract BaseEncoding omitPadding();

    public abstract BaseEncoding withPadChar(char c);

    public abstract BaseEncoding withSeparator(String s, int i);

    public abstract BaseEncoding upperCase();

    public abstract BaseEncoding lowerCase();

    public static BaseEncoding base64()
    {
        return BASE64;
    }

    public static BaseEncoding base64Url()
    {
        return BASE64_URL;
    }

    public static BaseEncoding base32()
    {
        return BASE32;
    }

    public static BaseEncoding base32Hex()
    {
        return BASE32_HEX;
    }

    public static BaseEncoding base16()
    {
        return BASE16;
    }

    static Reader ignoringReader(Reader delegate, String toIgnore)
    {
        Preconditions.checkNotNull(delegate);
        Preconditions.checkNotNull(toIgnore);
        return new Reader(delegate, toIgnore) {

            public int read()
                throws IOException
            {
                int readChar;
                do
                    readChar = delegate.read();
                while(readChar != -1 && toIgnore.indexOf((char)readChar) >= 0);
                return readChar;
            }

            public int read(char cbuf[], int off, int len)
                throws IOException
            {
                throw new UnsupportedOperationException();
            }

            public void close()
                throws IOException
            {
                delegate.close();
            }

            final Reader val$delegate;
            final String val$toIgnore;

            
            {
                delegate = reader;
                toIgnore = s;
                super();
            }
        }
;
    }

    static Appendable separatingAppendable(Appendable delegate, String separator, int afterEveryChars)
    {
        Preconditions.checkNotNull(delegate);
        Preconditions.checkNotNull(separator);
        Preconditions.checkArgument(afterEveryChars > 0);
        return new Appendable(afterEveryChars, delegate, separator) {

            public Appendable append(char c)
                throws IOException
            {
                if(charsUntilSeparator == 0)
                {
                    delegate.append(separator);
                    charsUntilSeparator = afterEveryChars;
                }
                delegate.append(c);
                charsUntilSeparator--;
                return this;
            }

            public Appendable append(CharSequence chars, int off, int len)
                throws IOException
            {
                throw new UnsupportedOperationException();
            }

            public Appendable append(CharSequence chars)
                throws IOException
            {
                throw new UnsupportedOperationException();
            }

            int charsUntilSeparator;
            final int val$afterEveryChars;
            final Appendable val$delegate;
            final String val$separator;

            
            {
                afterEveryChars = i;
                delegate = appendable;
                separator = s;
                super();
                charsUntilSeparator = afterEveryChars;
            }
        }
;
    }

    static Writer separatingWriter(Writer delegate, String separator, int afterEveryChars)
    {
        Appendable seperatingAppendable = separatingAppendable(delegate, separator, afterEveryChars);
        return new Writer(seperatingAppendable, delegate) {

            public void write(int c)
                throws IOException
            {
                seperatingAppendable.append((char)c);
            }

            public void write(char chars[], int off, int len)
                throws IOException
            {
                throw new UnsupportedOperationException();
            }

            public void flush()
                throws IOException
            {
                delegate.flush();
            }

            public void close()
                throws IOException
            {
                delegate.close();
            }

            final Appendable val$seperatingAppendable;
            final Writer val$delegate;

            
            {
                seperatingAppendable = appendable;
                delegate = writer;
                super();
            }
        }
;
    }

    private static final BaseEncoding BASE64 = new Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", Character.valueOf('='));
    private static final BaseEncoding BASE64_URL = new Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", Character.valueOf('='));
    private static final BaseEncoding BASE32 = new StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", Character.valueOf('='));
    private static final BaseEncoding BASE32_HEX = new StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", Character.valueOf('='));
    private static final BaseEncoding BASE16 = new Base16Encoding("base16()", "0123456789ABCDEF");

}
