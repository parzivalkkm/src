// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOUtils.java

package org.apache.commons.io;

import java.io.*;
import java.net.*;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.Selector;
import java.nio.charset.Charset;
import java.util.*;
import java.util.function.Consumer;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.output.AppendableWriter;
import org.apache.commons.io.output.ByteArrayOutputStream;
import org.apache.commons.io.output.StringBuilderWriter;

// Referenced classes of package org.apache.commons.io:
//            LineIterator, Charsets

public class IOUtils
{

    public static BufferedInputStream buffer(InputStream inputStream)
    {
        Objects.requireNonNull(inputStream, "inputStream");
        return (inputStream instanceof BufferedInputStream) ? (BufferedInputStream)inputStream : new BufferedInputStream(inputStream);
    }

    public static BufferedInputStream buffer(InputStream inputStream, int size)
    {
        Objects.requireNonNull(inputStream, "inputStream");
        return (inputStream instanceof BufferedInputStream) ? (BufferedInputStream)inputStream : new BufferedInputStream(inputStream, size);
    }

    public static BufferedOutputStream buffer(OutputStream outputStream)
    {
        Objects.requireNonNull(outputStream, "outputStream");
        return (outputStream instanceof BufferedOutputStream) ? (BufferedOutputStream)outputStream : new BufferedOutputStream(outputStream);
    }

    public static BufferedOutputStream buffer(OutputStream outputStream, int size)
    {
        Objects.requireNonNull(outputStream, "outputStream");
        return (outputStream instanceof BufferedOutputStream) ? (BufferedOutputStream)outputStream : new BufferedOutputStream(outputStream, size);
    }

    public static BufferedReader buffer(Reader reader)
    {
        return (reader instanceof BufferedReader) ? (BufferedReader)reader : new BufferedReader(reader);
    }

    public static BufferedReader buffer(Reader reader, int size)
    {
        return (reader instanceof BufferedReader) ? (BufferedReader)reader : new BufferedReader(reader, size);
    }

    public static BufferedWriter buffer(Writer writer)
    {
        return (writer instanceof BufferedWriter) ? (BufferedWriter)writer : new BufferedWriter(writer);
    }

    public static BufferedWriter buffer(Writer writer, int size)
    {
        return (writer instanceof BufferedWriter) ? (BufferedWriter)writer : new BufferedWriter(writer, size);
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(Closeable closeable)
    {
        closeQuietly(closeable, (Consumer)null);
    }

    public static void closeQuietly(Closeable closeable, Consumer consumer)
    {
        if(closeable != null)
            try
            {
                closeable.close();
            }
            catch(IOException e)
            {
                if(consumer != null)
                    consumer.accept(e);
            }
    }

    public static void close(Closeable closeable)
        throws IOException
    {
        if(closeable != null)
            closeable.close();
    }

    public static void close(Closeable closeable, IOConsumer consumer)
        throws IOException
    {
        if(closeable != null)
            try
            {
                closeable.close();
            }
            catch(IOException e)
            {
                if(consumer != null)
                    consumer.accept(e);
            }
    }

    public static void close(URLConnection conn)
    {
        if(conn instanceof HttpURLConnection)
            ((HttpURLConnection)conn).disconnect();
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static transient void closeQuietly(Closeable closeables[])
    {
        if(closeables == null)
            return;
        Closeable acloseable[] = closeables;
        int i = acloseable.length;
        for(int j = 0; j < i; j++)
        {
            Closeable closeable = acloseable[j];
            closeQuietly(closeable);
        }

    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(InputStream input)
    {
        closeQuietly(((Closeable) (input)));
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(OutputStream output)
    {
        closeQuietly(((Closeable) (output)));
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(Reader input)
    {
        closeQuietly(((Closeable) (input)));
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(Selector selector)
    {
        closeQuietly(((Closeable) (selector)));
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(ServerSocket serverSocket)
    {
        closeQuietly(((Closeable) (serverSocket)));
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(Socket socket)
    {
        closeQuietly(((Closeable) (socket)));
    }

    /**
     * @deprecated Method closeQuietly is deprecated
     */

    public static void closeQuietly(Writer output)
    {
        closeQuietly(((Closeable) (output)));
    }

    public static boolean contentEquals(InputStream input1, InputStream input2)
        throws IOException
    {
        if(input1 == input2)
            return true;
        if((input1 == null) ^ (input2 == null))
            return false;
        BufferedInputStream bufferedInput1 = buffer(input1);
        BufferedInputStream bufferedInput2 = buffer(input2);
        for(int ch = bufferedInput1.read(); -1 != ch; ch = bufferedInput1.read())
        {
            int ch2 = bufferedInput2.read();
            if(ch != ch2)
                return false;
        }

        return bufferedInput2.read() == -1;
    }

    public static boolean contentEquals(Reader input1, Reader input2)
        throws IOException
    {
        if(input1 == input2)
            return true;
        if((input1 == null) ^ (input2 == null))
            return false;
        BufferedReader bufferedInput1 = toBufferedReader(input1);
        BufferedReader bufferedInput2 = toBufferedReader(input2);
        for(int ch = bufferedInput1.read(); -1 != ch; ch = bufferedInput1.read())
        {
            int ch2 = bufferedInput2.read();
            if(ch != ch2)
                return false;
        }

        return bufferedInput2.read() == -1;
    }

    public static boolean contentEqualsIgnoreEOL(Reader input1, Reader input2)
        throws IOException
    {
        if(input1 == input2)
            return true;
        if((input1 == null) ^ (input2 == null))
            return false;
        BufferedReader br1 = toBufferedReader(input1);
        BufferedReader br2 = toBufferedReader(input2);
        String line1 = br1.readLine();
        String line2;
        for(line2 = br2.readLine(); line1 != null && line1.equals(line2); line2 = br2.readLine())
            line1 = br1.readLine();

        return Objects.equals(line1, line2);
    }

    public static int copy(InputStream input, OutputStream output)
        throws IOException
    {
        long count = copyLarge(input, output);
        if(count > 0x7fffffffL)
            return -1;
        else
            return (int)count;
    }

    public static long copy(InputStream input, OutputStream output, int bufferSize)
        throws IOException
    {
        return copyLarge(input, output, new byte[bufferSize]);
    }

    /**
     * @deprecated Method copy is deprecated
     */

    public static void copy(InputStream input, Writer output)
        throws IOException
    {
        copy(input, output, Charset.defaultCharset());
    }

    public static void copy(InputStream input, Writer output, Charset inputCharset)
        throws IOException
    {
        InputStreamReader in = new InputStreamReader(input, Charsets.toCharset(inputCharset));
        copy(((Reader) (in)), output);
    }

    public static void copy(InputStream input, Writer output, String inputCharsetName)
        throws IOException
    {
        copy(input, output, Charsets.toCharset(inputCharsetName));
    }

    public static long copy(Reader input, Appendable output)
        throws IOException
    {
        return copy(input, output, CharBuffer.allocate(8192));
    }

    public static long copy(Reader input, Appendable output, CharBuffer buffer)
        throws IOException
    {
        long count;
        int n;
        for(count = 0L; -1 != (n = input.read(buffer)); count += n)
        {
            buffer.flip();
            output.append(buffer, 0, n);
        }

        return count;
    }

    /**
     * @deprecated Method copy is deprecated
     */

    public static void copy(Reader input, OutputStream output)
        throws IOException
    {
        copy(input, output, Charset.defaultCharset());
    }

    public static void copy(Reader input, OutputStream output, Charset outputCharset)
        throws IOException
    {
        OutputStreamWriter out = new OutputStreamWriter(output, Charsets.toCharset(outputCharset));
        copy(input, ((Writer) (out)));
        out.flush();
    }

    public static void copy(Reader input, OutputStream output, String outputCharsetName)
        throws IOException
    {
        copy(input, output, Charsets.toCharset(outputCharsetName));
    }

    public static int copy(Reader input, Writer output)
        throws IOException
    {
        long count = copyLarge(input, output);
        if(count > 0x7fffffffL)
            return -1;
        else
            return (int)count;
    }

    public static long copyLarge(InputStream input, OutputStream output)
        throws IOException
    {
        return copy(input, output, 8192);
    }

    public static long copyLarge(InputStream input, OutputStream output, byte buffer[])
        throws IOException
    {
        long count;
        int n;
        for(count = 0L; -1 != (n = input.read(buffer)); count += n)
            output.write(buffer, 0, n);

        return count;
    }

    public static long copyLarge(InputStream input, OutputStream output, long inputOffset, long length)
        throws IOException
    {
        return copyLarge(input, output, inputOffset, length, new byte[8192]);
    }

    public static long copyLarge(InputStream input, OutputStream output, long inputOffset, long length, byte buffer[])
        throws IOException
    {
        if(inputOffset > 0L)
            skipFully(input, inputOffset);
        if(length == 0L)
            return 0L;
        int bufferLength = buffer.length;
        int bytesToRead = bufferLength;
        if(length > 0L && length < (long)bufferLength)
            bytesToRead = (int)length;
        long totalRead = 0L;
        do
        {
            int read;
            if(bytesToRead <= 0 || -1 == (read = input.read(buffer, 0, bytesToRead)))
                break;
            output.write(buffer, 0, read);
            totalRead += read;
            if(length > 0L)
                bytesToRead = (int)Math.min(length - totalRead, bufferLength);
        } while(true);
        return totalRead;
    }

    public static long copyLarge(Reader input, Writer output)
        throws IOException
    {
        return copyLarge(input, output, new char[8192]);
    }

    public static long copyLarge(Reader input, Writer output, char buffer[])
        throws IOException
    {
        long count;
        int n;
        for(count = 0L; -1 != (n = input.read(buffer)); count += n)
            output.write(buffer, 0, n);

        return count;
    }

    public static long copyLarge(Reader input, Writer output, long inputOffset, long length)
        throws IOException
    {
        return copyLarge(input, output, inputOffset, length, new char[8192]);
    }

    public static long copyLarge(Reader input, Writer output, long inputOffset, long length, char buffer[])
        throws IOException
    {
        if(inputOffset > 0L)
            skipFully(input, inputOffset);
        if(length == 0L)
            return 0L;
        int bytesToRead = buffer.length;
        if(length > 0L && length < (long)buffer.length)
            bytesToRead = (int)length;
        long totalRead = 0L;
        do
        {
            int read;
            if(bytesToRead <= 0 || -1 == (read = input.read(buffer, 0, bytesToRead)))
                break;
            output.write(buffer, 0, read);
            totalRead += read;
            if(length > 0L)
                bytesToRead = (int)Math.min(length - totalRead, buffer.length);
        } while(true);
        return totalRead;
    }

    public static int length(byte array[])
    {
        return array != null ? array.length : 0;
    }

    public static int length(char array[])
    {
        return array != null ? array.length : 0;
    }

    public static int length(CharSequence csq)
    {
        return csq != null ? csq.length() : 0;
    }

    public static int length(Object array[])
    {
        return array != null ? array.length : 0;
    }

    public static LineIterator lineIterator(InputStream input, Charset charset)
        throws IOException
    {
        return new LineIterator(new InputStreamReader(input, Charsets.toCharset(charset)));
    }

    public static LineIterator lineIterator(InputStream input, String charsetName)
        throws IOException
    {
        return lineIterator(input, Charsets.toCharset(charsetName));
    }

    public static LineIterator lineIterator(Reader reader)
    {
        return new LineIterator(reader);
    }

    public static int read(InputStream input, byte buffer[])
        throws IOException
    {
        return read(input, buffer, 0, buffer.length);
    }

    public static int read(InputStream input, byte buffer[], int offset, int length)
        throws IOException
    {
        if(length < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Length must not be negative: ").append(length).toString());
        int remaining = length;
        do
        {
            if(remaining <= 0)
                break;
            int location = length - remaining;
            int count = input.read(buffer, offset + location, remaining);
            if(-1 == count)
                break;
            remaining -= count;
        } while(true);
        return length - remaining;
    }

    public static int read(ReadableByteChannel input, ByteBuffer buffer)
        throws IOException
    {
        int length = buffer.remaining();
        int count;
        do
        {
            if(buffer.remaining() <= 0)
                break;
            count = input.read(buffer);
        } while(-1 != count);
        return length - buffer.remaining();
    }

    public static int read(Reader input, char buffer[])
        throws IOException
    {
        return read(input, buffer, 0, buffer.length);
    }

    public static int read(Reader input, char buffer[], int offset, int length)
        throws IOException
    {
        if(length < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Length must not be negative: ").append(length).toString());
        int remaining = length;
        do
        {
            if(remaining <= 0)
                break;
            int location = length - remaining;
            int count = input.read(buffer, offset + location, remaining);
            if(-1 == count)
                break;
            remaining -= count;
        } while(true);
        return length - remaining;
    }

    public static void readFully(InputStream input, byte buffer[])
        throws IOException
    {
        readFully(input, buffer, 0, buffer.length);
    }

    public static void readFully(InputStream input, byte buffer[], int offset, int length)
        throws IOException
    {
        int actual = read(input, buffer, offset, length);
        if(actual != length)
            throw new EOFException((new StringBuilder()).append("Length to read: ").append(length).append(" actual: ").append(actual).toString());
        else
            return;
    }

    public static byte[] readFully(InputStream input, int length)
        throws IOException
    {
        byte buffer[] = new byte[length];
        readFully(input, buffer, 0, buffer.length);
        return buffer;
    }

    public static void readFully(ReadableByteChannel input, ByteBuffer buffer)
        throws IOException
    {
        int expected = buffer.remaining();
        int actual = read(input, buffer);
        if(actual != expected)
            throw new EOFException((new StringBuilder()).append("Length to read: ").append(expected).append(" actual: ").append(actual).toString());
        else
            return;
    }

    public static void readFully(Reader input, char buffer[])
        throws IOException
    {
        readFully(input, buffer, 0, buffer.length);
    }

    public static void readFully(Reader input, char buffer[], int offset, int length)
        throws IOException
    {
        int actual = read(input, buffer, offset, length);
        if(actual != length)
            throw new EOFException((new StringBuilder()).append("Length to read: ").append(length).append(" actual: ").append(actual).toString());
        else
            return;
    }

    /**
     * @deprecated Method readLines is deprecated
     */

    public static List readLines(InputStream input)
        throws IOException
    {
        return readLines(input, Charset.defaultCharset());
    }

    public static List readLines(InputStream input, Charset charset)
        throws IOException
    {
        InputStreamReader reader = new InputStreamReader(input, Charsets.toCharset(charset));
        return readLines(((Reader) (reader)));
    }

    public static List readLines(InputStream input, String charsetName)
        throws IOException
    {
        return readLines(input, Charsets.toCharset(charsetName));
    }

    public static List readLines(Reader input)
        throws IOException
    {
        BufferedReader reader = toBufferedReader(input);
        List list = new ArrayList();
        for(String line = reader.readLine(); line != null; line = reader.readLine())
            list.add(line);

        return list;
    }

    public static byte[] resourceToByteArray(String name)
        throws IOException
    {
        return resourceToByteArray(name, null);
    }

    public static byte[] resourceToByteArray(String name, ClassLoader classLoader)
        throws IOException
    {
        return toByteArray(resourceToURL(name, classLoader));
    }

    public static String resourceToString(String name, Charset charset)
        throws IOException
    {
        return resourceToString(name, charset, null);
    }

    public static String resourceToString(String name, Charset charset, ClassLoader classLoader)
        throws IOException
    {
        return toString(resourceToURL(name, classLoader), charset);
    }

    public static URL resourceToURL(String name)
        throws IOException
    {
        return resourceToURL(name, null);
    }

    public static URL resourceToURL(String name, ClassLoader classLoader)
        throws IOException
    {
        URL resource = classLoader != null ? classLoader.getResource(name) : org/apache/commons/io/IOUtils.getResource(name);
        if(resource == null)
            throw new IOException((new StringBuilder()).append("Resource not found: ").append(name).toString());
        else
            return resource;
    }

    public static long skip(InputStream input, long toSkip)
        throws IOException
    {
        if(toSkip < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append("Skip count must be non-negative, actual: ").append(toSkip).toString());
        if(SKIP_BYTE_BUFFER == null)
            SKIP_BYTE_BUFFER = new byte[2048];
        long remain = toSkip;
        do
        {
            if(remain <= 0L)
                break;
            long n = input.read(SKIP_BYTE_BUFFER, 0, (int)Math.min(remain, 2048L));
            if(n < 0L)
                break;
            remain -= n;
        } while(true);
        return toSkip - remain;
    }

    public static long skip(ReadableByteChannel input, long toSkip)
        throws IOException
    {
        if(toSkip < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append("Skip count must be non-negative, actual: ").append(toSkip).toString());
        ByteBuffer skipByteBuffer = ByteBuffer.allocate((int)Math.min(toSkip, 2048L));
        long remain = toSkip;
        do
        {
            if(remain <= 0L)
                break;
            skipByteBuffer.position(0);
            skipByteBuffer.limit((int)Math.min(remain, 2048L));
            int n = input.read(skipByteBuffer);
            if(n == -1)
                break;
            remain -= n;
        } while(true);
        return toSkip - remain;
    }

    public static long skip(Reader input, long toSkip)
        throws IOException
    {
        if(toSkip < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append("Skip count must be non-negative, actual: ").append(toSkip).toString());
        if(SKIP_CHAR_BUFFER == null)
            SKIP_CHAR_BUFFER = new char[2048];
        long remain = toSkip;
        do
        {
            if(remain <= 0L)
                break;
            long n = input.read(SKIP_CHAR_BUFFER, 0, (int)Math.min(remain, 2048L));
            if(n < 0L)
                break;
            remain -= n;
        } while(true);
        return toSkip - remain;
    }

    public static void skipFully(InputStream input, long toSkip)
        throws IOException
    {
        if(toSkip < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append("Bytes to skip must not be negative: ").append(toSkip).toString());
        long skipped = skip(input, toSkip);
        if(skipped != toSkip)
            throw new EOFException((new StringBuilder()).append("Bytes to skip: ").append(toSkip).append(" actual: ").append(skipped).toString());
        else
            return;
    }

    public static void skipFully(ReadableByteChannel input, long toSkip)
        throws IOException
    {
        if(toSkip < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append("Bytes to skip must not be negative: ").append(toSkip).toString());
        long skipped = skip(input, toSkip);
        if(skipped != toSkip)
            throw new EOFException((new StringBuilder()).append("Bytes to skip: ").append(toSkip).append(" actual: ").append(skipped).toString());
        else
            return;
    }

    public static void skipFully(Reader input, long toSkip)
        throws IOException
    {
        long skipped = skip(input, toSkip);
        if(skipped != toSkip)
            throw new EOFException((new StringBuilder()).append("Chars to skip: ").append(toSkip).append(" actual: ").append(skipped).toString());
        else
            return;
    }

    public static InputStream toBufferedInputStream(InputStream input)
        throws IOException
    {
        return ByteArrayOutputStream.toBufferedInputStream(input);
    }

    public static InputStream toBufferedInputStream(InputStream input, int size)
        throws IOException
    {
        return ByteArrayOutputStream.toBufferedInputStream(input, size);
    }

    public static BufferedReader toBufferedReader(Reader reader)
    {
        return (reader instanceof BufferedReader) ? (BufferedReader)reader : new BufferedReader(reader);
    }

    public static BufferedReader toBufferedReader(Reader reader, int size)
    {
        return (reader instanceof BufferedReader) ? (BufferedReader)reader : new BufferedReader(reader, size);
    }

    public static byte[] toByteArray(InputStream input)
        throws IOException
    {
        ByteArrayOutputStream output;
        Throwable throwable;
        output = new ByteArrayOutputStream();
        throwable = null;
        byte abyte0[];
        try
        {
            copy(input, output);
            abyte0 = output.toByteArray();
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(output != null)
            if(throwable != null)
                try
                {
                    output.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                output.close();
        return abyte0;
        Exception exception;
        exception;
        if(output != null)
            if(throwable != null)
                try
                {
                    output.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                output.close();
        throw exception;
    }

    public static byte[] toByteArray(InputStream input, int size)
        throws IOException
    {
        if(size < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Size must be equal or greater than zero: ").append(size).toString());
        if(size == 0)
            return EMPTY_BYTE_ARRAY;
        byte data[] = new byte[size];
        int offset;
        int read;
        for(offset = 0; offset < size && (read = input.read(data, offset, size - offset)) != -1; offset += read);
        if(offset != size)
            throw new IOException((new StringBuilder()).append("Unexpected read size. current: ").append(offset).append(", expected: ").append(size).toString());
        else
            return data;
    }

    public static byte[] toByteArray(InputStream input, long size)
        throws IOException
    {
        if(size > 0x7fffffffL)
            throw new IllegalArgumentException((new StringBuilder()).append("Size cannot be greater than Integer max value: ").append(size).toString());
        else
            return toByteArray(input, (int)size);
    }

    /**
     * @deprecated Method toByteArray is deprecated
     */

    public static byte[] toByteArray(Reader input)
        throws IOException
    {
        return toByteArray(input, Charset.defaultCharset());
    }

    public static byte[] toByteArray(Reader input, Charset charset)
        throws IOException
    {
        ByteArrayOutputStream output;
        Throwable throwable;
        output = new ByteArrayOutputStream();
        throwable = null;
        byte abyte0[];
        try
        {
            copy(input, output, charset);
            abyte0 = output.toByteArray();
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(output != null)
            if(throwable != null)
                try
                {
                    output.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                output.close();
        return abyte0;
        Exception exception;
        exception;
        if(output != null)
            if(throwable != null)
                try
                {
                    output.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                output.close();
        throw exception;
    }

    public static byte[] toByteArray(Reader input, String charsetName)
        throws IOException
    {
        return toByteArray(input, Charsets.toCharset(charsetName));
    }

    /**
     * @deprecated Method toByteArray is deprecated
     */

    public static byte[] toByteArray(String input)
        throws IOException
    {
        return input.getBytes(Charset.defaultCharset());
    }

    public static byte[] toByteArray(URI uri)
        throws IOException
    {
        return toByteArray(uri.toURL());
    }

    public static byte[] toByteArray(URL url)
        throws IOException
    {
        URLConnection conn = url.openConnection();
        byte abyte0[] = toByteArray(conn);
        close(conn);
        return abyte0;
        Exception exception;
        exception;
        close(conn);
        throw exception;
    }

    public static byte[] toByteArray(URLConnection urlConn)
        throws IOException
    {
        InputStream inputStream;
        Throwable throwable;
        inputStream = urlConn.getInputStream();
        throwable = null;
        byte abyte0[];
        try
        {
            abyte0 = toByteArray(inputStream);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                inputStream.close();
        return abyte0;
        Exception exception;
        exception;
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                inputStream.close();
        throw exception;
    }

    /**
     * @deprecated Method toCharArray is deprecated
     */

    public static char[] toCharArray(InputStream is)
        throws IOException
    {
        return toCharArray(is, Charset.defaultCharset());
    }

    public static char[] toCharArray(InputStream is, Charset charset)
        throws IOException
    {
        CharArrayWriter output = new CharArrayWriter();
        copy(is, output, charset);
        return output.toCharArray();
    }

    public static char[] toCharArray(InputStream is, String charsetName)
        throws IOException
    {
        return toCharArray(is, Charsets.toCharset(charsetName));
    }

    public static char[] toCharArray(Reader input)
        throws IOException
    {
        CharArrayWriter sw = new CharArrayWriter();
        copy(input, sw);
        return sw.toCharArray();
    }

    /**
     * @deprecated Method toInputStream is deprecated
     */

    public static InputStream toInputStream(CharSequence input)
    {
        return toInputStream(input, Charset.defaultCharset());
    }

    public static InputStream toInputStream(CharSequence input, Charset charset)
    {
        return toInputStream(input.toString(), charset);
    }

    public static InputStream toInputStream(CharSequence input, String charsetName)
        throws IOException
    {
        return toInputStream(input, Charsets.toCharset(charsetName));
    }

    /**
     * @deprecated Method toInputStream is deprecated
     */

    public static InputStream toInputStream(String input)
    {
        return toInputStream(input, Charset.defaultCharset());
    }

    public static InputStream toInputStream(String input, Charset charset)
    {
        return new ByteArrayInputStream(input.getBytes(Charsets.toCharset(charset)));
    }

    public static InputStream toInputStream(String input, String charsetName)
        throws IOException
    {
        byte bytes[] = input.getBytes(Charsets.toCharset(charsetName));
        return new ByteArrayInputStream(bytes);
    }

    /**
     * @deprecated Method toString is deprecated
     */

    public static String toString(byte input[])
        throws IOException
    {
        return new String(input, Charset.defaultCharset());
    }

    public static String toString(byte input[], String charsetName)
        throws IOException
    {
        return new String(input, Charsets.toCharset(charsetName));
    }

    /**
     * @deprecated Method toString is deprecated
     */

    public static String toString(InputStream input)
        throws IOException
    {
        return toString(input, Charset.defaultCharset());
    }

    public static String toString(InputStream input, Charset charset)
        throws IOException
    {
        StringBuilderWriter sw;
        Throwable throwable;
        sw = new StringBuilderWriter();
        throwable = null;
        String s;
        try
        {
            copy(input, sw, charset);
            s = sw.toString();
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(sw != null)
            if(throwable != null)
                try
                {
                    sw.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                sw.close();
        return s;
        Exception exception;
        exception;
        if(sw != null)
            if(throwable != null)
                try
                {
                    sw.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                sw.close();
        throw exception;
    }

    public static String toString(InputStream input, String charsetName)
        throws IOException
    {
        return toString(input, Charsets.toCharset(charsetName));
    }

    public static String toString(Reader input)
        throws IOException
    {
        StringBuilderWriter sw;
        Throwable throwable;
        sw = new StringBuilderWriter();
        throwable = null;
        String s;
        try
        {
            copy(input, sw);
            s = sw.toString();
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(sw != null)
            if(throwable != null)
                try
                {
                    sw.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                sw.close();
        return s;
        Exception exception;
        exception;
        if(sw != null)
            if(throwable != null)
                try
                {
                    sw.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                sw.close();
        throw exception;
    }

    /**
     * @deprecated Method toString is deprecated
     */

    public static String toString(URI uri)
        throws IOException
    {
        return toString(uri, Charset.defaultCharset());
    }

    public static String toString(URI uri, Charset encoding)
        throws IOException
    {
        return toString(uri.toURL(), Charsets.toCharset(encoding));
    }

    public static String toString(URI uri, String charsetName)
        throws IOException
    {
        return toString(uri, Charsets.toCharset(charsetName));
    }

    /**
     * @deprecated Method toString is deprecated
     */

    public static String toString(URL url)
        throws IOException
    {
        return toString(url, Charset.defaultCharset());
    }

    public static String toString(URL url, Charset encoding)
        throws IOException
    {
        InputStream inputStream;
        Throwable throwable;
        inputStream = url.openStream();
        throwable = null;
        String s;
        try
        {
            s = toString(inputStream, encoding);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                inputStream.close();
        return s;
        Exception exception;
        exception;
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                inputStream.close();
        throw exception;
    }

    public static String toString(URL url, String charsetName)
        throws IOException
    {
        return toString(url, Charsets.toCharset(charsetName));
    }

    public static void write(byte data[], OutputStream output)
        throws IOException
    {
        if(data != null)
            output.write(data);
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(byte data[], Writer output)
        throws IOException
    {
        write(data, output, Charset.defaultCharset());
    }

    public static void write(byte data[], Writer output, Charset charset)
        throws IOException
    {
        if(data != null)
            output.write(new String(data, Charsets.toCharset(charset)));
    }

    public static void write(byte data[], Writer output, String charsetName)
        throws IOException
    {
        write(data, output, Charsets.toCharset(charsetName));
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(char data[], OutputStream output)
        throws IOException
    {
        write(data, output, Charset.defaultCharset());
    }

    public static void write(char data[], OutputStream output, Charset charset)
        throws IOException
    {
        if(data != null)
            output.write((new String(data)).getBytes(Charsets.toCharset(charset)));
    }

    public static void write(char data[], OutputStream output, String charsetName)
        throws IOException
    {
        write(data, output, Charsets.toCharset(charsetName));
    }

    public static void write(char data[], Writer output)
        throws IOException
    {
        if(data != null)
            output.write(data);
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(CharSequence data, OutputStream output)
        throws IOException
    {
        write(data, output, Charset.defaultCharset());
    }

    public static void write(CharSequence data, OutputStream output, Charset charset)
        throws IOException
    {
        if(data != null)
            write(data.toString(), output, charset);
    }

    public static void write(CharSequence data, OutputStream output, String charsetName)
        throws IOException
    {
        write(data, output, Charsets.toCharset(charsetName));
    }

    public static void write(CharSequence data, Writer output)
        throws IOException
    {
        if(data != null)
            write(data.toString(), output);
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(String data, OutputStream output)
        throws IOException
    {
        write(data, output, Charset.defaultCharset());
    }

    public static void write(String data, OutputStream output, Charset charset)
        throws IOException
    {
        if(data != null)
            output.write(data.getBytes(Charsets.toCharset(charset)));
    }

    public static void write(String data, OutputStream output, String charsetName)
        throws IOException
    {
        write(data, output, Charsets.toCharset(charsetName));
    }

    public static void write(String data, Writer output)
        throws IOException
    {
        if(data != null)
            output.write(data);
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(StringBuffer data, OutputStream output)
        throws IOException
    {
        write(data, output, (String)null);
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(StringBuffer data, OutputStream output, String charsetName)
        throws IOException
    {
        if(data != null)
            output.write(data.toString().getBytes(Charsets.toCharset(charsetName)));
    }

    /**
     * @deprecated Method write is deprecated
     */

    public static void write(StringBuffer data, Writer output)
        throws IOException
    {
        if(data != null)
            output.write(data.toString());
    }

    public static void writeChunked(byte data[], OutputStream output)
        throws IOException
    {
        if(data != null)
        {
            int bytes = data.length;
            int chunk;
            for(int offset = 0; bytes > 0; offset += chunk)
            {
                chunk = Math.min(bytes, 8192);
                output.write(data, offset, chunk);
                bytes -= chunk;
            }

        }
    }

    public static void writeChunked(char data[], Writer output)
        throws IOException
    {
        if(data != null)
        {
            int bytes = data.length;
            int chunk;
            for(int offset = 0; bytes > 0; offset += chunk)
            {
                chunk = Math.min(bytes, 8192);
                output.write(data, offset, chunk);
                bytes -= chunk;
            }

        }
    }

    /**
     * @deprecated Method writeLines is deprecated
     */

    public static void writeLines(Collection lines, String lineEnding, OutputStream output)
        throws IOException
    {
        writeLines(lines, lineEnding, output, Charset.defaultCharset());
    }

    public static void writeLines(Collection lines, String lineEnding, OutputStream output, Charset charset)
        throws IOException
    {
        if(lines == null)
            return;
        if(lineEnding == null)
            lineEnding = LINE_SEPARATOR;
        Charset cs = Charsets.toCharset(charset);
        for(Iterator iterator = lines.iterator(); iterator.hasNext(); output.write(lineEnding.getBytes(cs)))
        {
            Object line = iterator.next();
            if(line != null)
                output.write(line.toString().getBytes(cs));
        }

    }

    public static void writeLines(Collection lines, String lineEnding, OutputStream output, String charsetName)
        throws IOException
    {
        writeLines(lines, lineEnding, output, Charsets.toCharset(charsetName));
    }

    public static void writeLines(Collection lines, String lineEnding, Writer writer)
        throws IOException
    {
        if(lines == null)
            return;
        if(lineEnding == null)
            lineEnding = LINE_SEPARATOR;
        for(Iterator iterator = lines.iterator(); iterator.hasNext(); writer.write(lineEnding))
        {
            Object line = iterator.next();
            if(line != null)
                writer.write(line.toString());
        }

    }

    public static Writer writer(Appendable appendable)
    {
        Objects.requireNonNull(appendable, "appendable");
        if(appendable instanceof Writer)
            return (Writer)appendable;
        if(appendable instanceof StringBuilder)
            return new StringBuilderWriter((StringBuilder)appendable);
        else
            return new AppendableWriter(appendable);
    }

    public IOUtils()
    {
    }

    private static final byte EMPTY_BYTE_ARRAY[];
    public static final int DEFAULT_BUFFER_SIZE = 8192;
    public static final char DIR_SEPARATOR;
    public static final char DIR_SEPARATOR_UNIX = 47;
    public static final char DIR_SEPARATOR_WINDOWS = 92;
    public static final int EOF = -1;
    public static final String LINE_SEPARATOR;
    public static final String LINE_SEPARATOR_UNIX = "\n";
    public static final String LINE_SEPARATOR_WINDOWS = "\r\n";
    private static final int SKIP_BUFFER_SIZE = 2048;
    private static byte SKIP_BYTE_BUFFER[];
    private static char SKIP_CHAR_BUFFER[];

    static 
    {
        StringBuilderWriter buf;
        Throwable throwable;
        EMPTY_BYTE_ARRAY = new byte[0];
        DIR_SEPARATOR = File.separatorChar;
        buf = new StringBuilderWriter(4);
        throwable = null;
        PrintWriter out;
        Throwable throwable3;
        out = new PrintWriter(buf);
        throwable3 = null;
        try
        {
            out.println();
            LINE_SEPARATOR = buf.toString();
        }
        catch(Throwable throwable5)
        {
            throwable3 = throwable5;
            throw throwable5;
        }
        if(out != null)
            if(throwable3 != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable4)
                {
                    throwable3.addSuppressed(throwable4);
                }
            else
                out.close();
        break MISSING_BLOCK_LABEL_121;
        Exception exception;
        exception;
        if(out != null)
            if(throwable3 != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable6)
                {
                    throwable3.addSuppressed(throwable6);
                }
            else
                out.close();
        throw exception;
        if(buf != null)
            if(throwable != null)
                try
                {
                    buf.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                buf.close();
        break MISSING_BLOCK_LABEL_192;
        Throwable throwable2;
        throwable2;
        throwable = throwable2;
        throw throwable2;
        Exception exception1;
        exception1;
        if(buf != null)
            if(throwable != null)
                try
                {
                    buf.close();
                }
                catch(Throwable throwable7)
                {
                    throwable.addSuppressed(throwable7);
                }
            else
                buf.close();
        throw exception1;
    }
}
