// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Document;
import java.io.*;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

// Referenced classes of package com.lowagie.text.pdf:
//            MappedRandomAccessFile, BaseFont

public class RandomAccessFileOrArray
    implements DataInput
{

    public RandomAccessFileOrArray(String s)
        throws IOException
    {
        this(s, false, Document.plainRandomAccess);
    }

    public RandomAccessFileOrArray(String s, boolean flag, boolean flag1)
        throws IOException
    {
        File file;
        InputStream inputstream;
        isBack = false;
        startOffset = 0;
        plainRandomAccess = flag1;
        file = new File(s);
        if(file.canRead())
            break MISSING_BLOCK_LABEL_194;
        if(!s.startsWith("file:/") && !s.startsWith("http://") && !s.startsWith("https://") && !s.startsWith("jar:"))
            break MISSING_BLOCK_LABEL_121;
        inputstream = (new URL(s)).openStream();
        arrayIn = InputStreamToArray(inputstream);
        try
        {
            inputstream.close();
        }
        catch(IOException ioexception) { }
        return;
        Exception exception;
        exception;
        try
        {
            inputstream.close();
        }
        catch(IOException ioexception2) { }
        throw exception;
        inputstream = BaseFont.getResourceStream(s);
        if(inputstream == null)
            throw new IOException(s + " not found as file or resource.");
        arrayIn = InputStreamToArray(inputstream);
        try
        {
            inputstream.close();
        }
        catch(IOException ioexception1) { }
        return;
        Exception exception1;
        exception1;
        try
        {
            inputstream.close();
        }
        catch(IOException ioexception3) { }
        throw exception1;
        if(flag)
        {
            FileInputStream fileinputstream = null;
            try
            {
                fileinputstream = new FileInputStream(file);
                arrayIn = InputStreamToArray(fileinputstream);
            }
            finally
            {
                try
                {
                    if(fileinputstream != null)
                        fileinputstream.close();
                }
                catch(Exception exception3) { }
            }
            return;
        }
        filename = s;
        if(flag1)
            trf = new RandomAccessFile(s, "r");
        else
            rf = new MappedRandomAccessFile(s, "r");
        return;
    }

    public RandomAccessFileOrArray(URL url)
        throws IOException
    {
        InputStream inputstream;
        isBack = false;
        startOffset = 0;
        inputstream = url.openStream();
        arrayIn = InputStreamToArray(inputstream);
        try
        {
            inputstream.close();
        }
        catch(IOException ioexception) { }
        break MISSING_BLOCK_LABEL_52;
        Exception exception;
        exception;
        try
        {
            inputstream.close();
        }
        catch(IOException ioexception1) { }
        throw exception;
    }

    public RandomAccessFileOrArray(InputStream inputstream)
        throws IOException
    {
        isBack = false;
        startOffset = 0;
        arrayIn = InputStreamToArray(inputstream);
    }

    public static byte[] InputStreamToArray(InputStream inputstream)
        throws IOException
    {
        byte abyte0[] = new byte[8192];
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        do
        {
            int i = inputstream.read(abyte0);
            if(i >= 1)
            {
                bytearrayoutputstream.write(abyte0, 0, i);
            } else
            {
                bytearrayoutputstream.close();
                return bytearrayoutputstream.toByteArray();
            }
        } while(true);
    }

    public RandomAccessFileOrArray(byte abyte0[])
    {
        isBack = false;
        startOffset = 0;
        arrayIn = abyte0;
    }

    public RandomAccessFileOrArray(RandomAccessFileOrArray randomaccessfileorarray)
    {
        isBack = false;
        startOffset = 0;
        filename = randomaccessfileorarray.filename;
        arrayIn = randomaccessfileorarray.arrayIn;
        startOffset = randomaccessfileorarray.startOffset;
        plainRandomAccess = randomaccessfileorarray.plainRandomAccess;
    }

    public void pushBack(byte byte0)
    {
        back = byte0;
        isBack = true;
    }

    public int read()
        throws IOException
    {
        if(isBack)
        {
            isBack = false;
            return back & 0xff;
        }
        if(arrayIn == null)
            return plainRandomAccess ? trf.read() : rf.read();
        if(arrayInPtr >= arrayIn.length)
            return -1;
        else
            return arrayIn[arrayInPtr++] & 0xff;
    }

    public int read(byte abyte0[], int i, int j)
        throws IOException
    {
        if(j == 0)
            return 0;
        int k = 0;
        if(isBack)
        {
            isBack = false;
            if(j == 1)
            {
                abyte0[i] = back;
                return 1;
            }
            k = 1;
            abyte0[i++] = back;
            j--;
        }
        if(arrayIn == null)
            return (plainRandomAccess ? trf.read(abyte0, i, j) : rf.read(abyte0, i, j)) + k;
        if(arrayInPtr >= arrayIn.length)
            return -1;
        if(arrayInPtr + j > arrayIn.length)
            j = arrayIn.length - arrayInPtr;
        System.arraycopy(arrayIn, arrayInPtr, abyte0, i, j);
        arrayInPtr += j;
        return j + k;
    }

    public int read(byte abyte0[])
        throws IOException
    {
        return read(abyte0, 0, abyte0.length);
    }

    public void readFully(byte abyte0[])
        throws IOException
    {
        readFully(abyte0, 0, abyte0.length);
    }

    public void readFully(byte abyte0[], int i, int j)
        throws IOException
    {
        int k = 0;
        do
        {
            int l = read(abyte0, i + k, j - k);
            if(l < 0)
                throw new EOFException();
            k += l;
        } while(k < j);
    }

    public long skip(long l)
        throws IOException
    {
        return (long)skipBytes((int)l);
    }

    public int skipBytes(int i)
        throws IOException
    {
        if(i <= 0)
            return 0;
        int j = 0;
        if(isBack)
        {
            isBack = false;
            if(i == 1)
                return 1;
            i--;
            j = 1;
        }
        int k = getFilePointer();
        int l = length();
        int i1 = k + i;
        if(i1 > l)
            i1 = l;
        seek(i1);
        return (i1 - k) + j;
    }

    public void reOpen()
        throws IOException
    {
        if(filename != null && rf == null && trf == null)
            if(plainRandomAccess)
                trf = new RandomAccessFile(filename, "r");
            else
                rf = new MappedRandomAccessFile(filename, "r");
        seek(0);
    }

    protected void insureOpen()
        throws IOException
    {
        if(filename != null && rf == null && trf == null)
            reOpen();
    }

    public boolean isOpen()
    {
        return filename == null || rf != null || trf != null;
    }

    public void close()
        throws IOException
    {
        isBack = false;
        if(rf != null)
        {
            rf.close();
            rf = null;
            plainRandomAccess = true;
        } else
        if(trf != null)
        {
            trf.close();
            trf = null;
        }
    }

    public int length()
        throws IOException
    {
        if(arrayIn == null)
        {
            insureOpen();
            return (int)(plainRandomAccess ? trf.length() : rf.length()) - startOffset;
        } else
        {
            return arrayIn.length - startOffset;
        }
    }

    public void seek(int i)
        throws IOException
    {
        i += startOffset;
        isBack = false;
        if(arrayIn == null)
        {
            insureOpen();
            if(plainRandomAccess)
                trf.seek(i);
            else
                rf.seek(i);
        } else
        {
            arrayInPtr = i;
        }
    }

    public void seek(long l)
        throws IOException
    {
        seek((int)l);
    }

    public int getFilePointer()
        throws IOException
    {
        insureOpen();
        int i = isBack ? 1 : 0;
        if(arrayIn == null)
            return (int)(plainRandomAccess ? trf.getFilePointer() : rf.getFilePointer()) - i - startOffset;
        else
            return arrayInPtr - i - startOffset;
    }

    public boolean readBoolean()
        throws IOException
    {
        int i = read();
        if(i < 0)
            throw new EOFException();
        else
            return i != 0;
    }

    public byte readByte()
        throws IOException
    {
        int i = read();
        if(i < 0)
            throw new EOFException();
        else
            return (byte)i;
    }

    public int readUnsignedByte()
        throws IOException
    {
        int i = read();
        if(i < 0)
            throw new EOFException();
        else
            return i;
    }

    public short readShort()
        throws IOException
    {
        int i = read();
        int j = read();
        if((i | j) < 0)
            throw new EOFException();
        else
            return (short)((i << 8) + j);
    }

    public final short readShortLE()
        throws IOException
    {
        int i = read();
        int j = read();
        if((i | j) < 0)
            throw new EOFException();
        else
            return (short)((j << 8) + (i << 0));
    }

    public int readUnsignedShort()
        throws IOException
    {
        int i = read();
        int j = read();
        if((i | j) < 0)
            throw new EOFException();
        else
            return (i << 8) + j;
    }

    public final int readUnsignedShortLE()
        throws IOException
    {
        int i = read();
        int j = read();
        if((i | j) < 0)
            throw new EOFException();
        else
            return (j << 8) + (i << 0);
    }

    public char readChar()
        throws IOException
    {
        int i = read();
        int j = read();
        if((i | j) < 0)
            throw new EOFException();
        else
            return (char)((i << 8) + j);
    }

    public final char readCharLE()
        throws IOException
    {
        int i = read();
        int j = read();
        if((i | j) < 0)
            throw new EOFException();
        else
            return (char)((j << 8) + (i << 0));
    }

    public int readInt()
        throws IOException
    {
        int i = read();
        int j = read();
        int k = read();
        int l = read();
        if((i | j | k | l) < 0)
            throw new EOFException();
        else
            return (i << 24) + (j << 16) + (k << 8) + l;
    }

    public final int readIntLE()
        throws IOException
    {
        int i = read();
        int j = read();
        int k = read();
        int l = read();
        if((i | j | k | l) < 0)
            throw new EOFException();
        else
            return (l << 24) + (k << 16) + (j << 8) + (i << 0);
    }

    public final long readUnsignedInt()
        throws IOException
    {
        long l = read();
        long l1 = read();
        long l2 = read();
        long l3 = read();
        if((l | l1 | l2 | l3) < 0L)
            throw new EOFException();
        else
            return (l << 24) + (l1 << 16) + (l2 << 8) + (l3 << 0);
    }

    public final long readUnsignedIntLE()
        throws IOException
    {
        long l = read();
        long l1 = read();
        long l2 = read();
        long l3 = read();
        if((l | l1 | l2 | l3) < 0L)
            throw new EOFException();
        else
            return (l3 << 24) + (l2 << 16) + (l1 << 8) + (l << 0);
    }

    public long readLong()
        throws IOException
    {
        return ((long)readInt() << 32) + ((long)readInt() & 0xffffffffL);
    }

    public final long readLongLE()
        throws IOException
    {
        int i = readIntLE();
        int j = readIntLE();
        return ((long)j << 32) + ((long)i & 0xffffffffL);
    }

    public float readFloat()
        throws IOException
    {
        return Float.intBitsToFloat(readInt());
    }

    public final float readFloatLE()
        throws IOException
    {
        return Float.intBitsToFloat(readIntLE());
    }

    public double readDouble()
        throws IOException
    {
        return Double.longBitsToDouble(readLong());
    }

    public final double readDoubleLE()
        throws IOException
    {
        return Double.longBitsToDouble(readLongLE());
    }

    public String readLine()
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        int i = -1;
        boolean flag = false;
        do
        {
            if(flag)
                break;
            switch(i = read())
            {
            case -1: 
            case 10: // '\n'
                flag = true;
                break;

            case 13: // '\r'
                flag = true;
                int j = getFilePointer();
                if(read() != 10)
                    seek(j);
                break;

            default:
                stringbuffer.append((char)i);
                break;
            }
        } while(true);
        if(i == -1 && stringbuffer.length() == 0)
            return null;
        else
            return stringbuffer.toString();
    }

    public String readUTF()
        throws IOException
    {
        return DataInputStream.readUTF(this);
    }

    public int getStartOffset()
    {
        return startOffset;
    }

    public void setStartOffset(int i)
    {
        startOffset = i;
    }

    public ByteBuffer getNioByteBuffer()
        throws IOException
    {
        if(filename != null)
        {
            FileChannel filechannel;
            if(plainRandomAccess)
                filechannel = trf.getChannel();
            else
                filechannel = rf.getChannel();
            return filechannel.map(java.nio.channels.FileChannel.MapMode.READ_ONLY, 0L, filechannel.size());
        } else
        {
            return ByteBuffer.wrap(arrayIn);
        }
    }

    MappedRandomAccessFile rf;
    RandomAccessFile trf;
    boolean plainRandomAccess;
    String filename;
    byte arrayIn[];
    int arrayInPtr;
    byte back;
    boolean isBack;
    private int startOffset;
}
