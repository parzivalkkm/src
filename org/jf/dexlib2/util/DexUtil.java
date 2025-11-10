// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexUtil.java

package org.jf.dexlib2.util;

import com.google.common.io.ByteStreams;
import java.io.*;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBackedOdexFile;
import org.jf.dexlib2.dexbacked.raw.*;

public class DexUtil
{
    public static class UnsupportedFile extends RuntimeException
    {

        public UnsupportedFile()
        {
        }

        public UnsupportedFile(String message)
        {
            super(message);
        }

        public UnsupportedFile(String message, Throwable cause)
        {
            super(message, cause);
        }

        public UnsupportedFile(Throwable cause)
        {
            super(cause);
        }
    }

    public static class InvalidFile extends RuntimeException
    {

        public InvalidFile()
        {
        }

        public InvalidFile(String message)
        {
            super(message);
        }

        public InvalidFile(String message, Throwable cause)
        {
            super(message, cause);
        }

        public InvalidFile(Throwable cause)
        {
            super(cause);
        }
    }


    public DexUtil()
    {
    }

    public static int verifyDexHeader(InputStream inputStream)
        throws IOException
    {
        byte partialHeader[];
        if(!inputStream.markSupported())
            throw new IllegalArgumentException("InputStream must support mark");
        inputStream.mark(44);
        partialHeader = new byte[44];
        try
        {
            ByteStreams.readFully(inputStream, partialHeader);
        }
        catch(EOFException ex)
        {
            throw new org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile("File is too short");
        }
        inputStream.reset();
        break MISSING_BLOCK_LABEL_58;
        Exception exception;
        exception;
        inputStream.reset();
        throw exception;
        return verifyDexHeader(partialHeader, 0);
    }

    public static int verifyDexHeader(byte buf[], int offset)
    {
        int dexVersion = HeaderItem.getVersion(buf, offset);
        if(dexVersion == -1)
        {
            StringBuilder sb = new StringBuilder("Not a valid dex magic value:");
            for(int i = 0; i < 8; i++)
                sb.append(String.format(" %02x", new Object[] {
                    Byte.valueOf(buf[i])
                }));

            throw new org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile(sb.toString());
        }
        if(!HeaderItem.isSupportedDexVersion(dexVersion))
            throw new UnsupportedFile(String.format("Dex version %03d is not supported", new Object[] {
                Integer.valueOf(dexVersion)
            }));
        int endian = HeaderItem.getEndian(buf, offset);
        if(endian == 0x78563412)
            throw new UnsupportedFile("Big endian dex files are not supported");
        if(endian != 0x12345678)
            throw new InvalidFile(String.format("Invalid endian tag: 0x%x", new Object[] {
                Integer.valueOf(endian)
            }));
        else
            return dexVersion;
    }

    public static int verifyCdexHeader(byte buf[], int offset)
    {
        int cdexVersion = CdexHeaderItem.getVersion(buf, offset);
        if(cdexVersion == -1)
        {
            StringBuilder sb = new StringBuilder("Not a valid cdex magic value:");
            for(int i = 0; i < 8; i++)
                sb.append(String.format(" %02x", new Object[] {
                    Byte.valueOf(buf[offset + i])
                }));

            throw new org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile(sb.toString());
        }
        if(!CdexHeaderItem.isSupportedCdexVersion(cdexVersion))
            throw new UnsupportedFile(String.format("Dex version %03d is not supported", new Object[] {
                Integer.valueOf(cdexVersion)
            }));
        int endian = HeaderItem.getEndian(buf, offset);
        if(endian == 0x78563412)
            throw new UnsupportedFile("Big endian dex files are not supported");
        if(endian != 0x12345678)
            throw new InvalidFile(String.format("Invalid endian tag: 0x%x", new Object[] {
                Integer.valueOf(endian)
            }));
        else
            return cdexVersion;
    }

    public static void verifyOdexHeader(InputStream inputStream)
        throws IOException
    {
        byte partialHeader[];
        if(!inputStream.markSupported())
            throw new IllegalArgumentException("InputStream must support mark");
        inputStream.mark(8);
        partialHeader = new byte[8];
        try
        {
            ByteStreams.readFully(inputStream, partialHeader);
        }
        catch(EOFException ex)
        {
            throw new org.jf.dexlib2.dexbacked.DexBackedOdexFile.NotAnOdexFile("File is too short");
        }
        inputStream.reset();
        break MISSING_BLOCK_LABEL_58;
        Exception exception;
        exception;
        inputStream.reset();
        throw exception;
        verifyOdexHeader(partialHeader, 0);
        return;
    }

    public static void verifyOdexHeader(byte buf[], int offset)
    {
        int odexVersion = OdexHeaderItem.getVersion(buf, offset);
        if(odexVersion == -1)
        {
            StringBuilder sb = new StringBuilder("Not a valid odex magic value:");
            for(int i = 0; i < 8; i++)
                sb.append(String.format(" %02x", new Object[] {
                    Byte.valueOf(buf[i])
                }));

            throw new org.jf.dexlib2.dexbacked.DexBackedOdexFile.NotAnOdexFile(sb.toString());
        }
        if(!OdexHeaderItem.isSupportedOdexVersion(odexVersion))
            throw new UnsupportedFile(String.format("Odex version %03d is not supported", new Object[] {
                Integer.valueOf(odexVersion)
            }));
        else
            return;
    }
}
