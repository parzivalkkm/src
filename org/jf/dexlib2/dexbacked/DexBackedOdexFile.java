// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedOdexFile.java

package org.jf.dexlib2.dexbacked;

import com.google.common.io.ByteStreams;
import java.io.*;
import java.util.List;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.raw.OdexHeaderItem;
import org.jf.dexlib2.dexbacked.util.VariableSizeList;
import org.jf.dexlib2.util.DexUtil;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedDexFile, DexBuffer, DexReader

public class DexBackedOdexFile extends DexBackedDexFile
{
    public static class NotAnOdexFile extends RuntimeException
    {

        public NotAnOdexFile()
        {
        }

        public NotAnOdexFile(Throwable cause)
        {
            super(cause);
        }

        public NotAnOdexFile(String message)
        {
            super(message);
        }

        public NotAnOdexFile(String message, Throwable cause)
        {
            super(message, cause);
        }
    }


    public DexBackedOdexFile(Opcodes opcodes, byte odexBuf[], byte dexBuf[])
    {
        super(opcodes, dexBuf);
        this.odexBuf = odexBuf;
    }

    public boolean supportsOptimizedOpcodes()
    {
        return true;
    }

    public List getDependencies()
    {
        int dexOffset = OdexHeaderItem.getDexOffset(odexBuf);
        int dependencyOffset = OdexHeaderItem.getDependenciesOffset(odexBuf) - dexOffset;
        DexBuffer fromStartBuffer = new DexBuffer(getBuffer().buf, 0);
        int dependencyCount = fromStartBuffer.readInt(dependencyOffset + 12);
        return new VariableSizeList(dependencyOffset + 16, dependencyCount, fromStartBuffer) {

            protected String readNextItem(DexReader reader, int index)
            {
                int length = reader.readInt();
                int offset = reader.getOffset();
                reader.moveRelative(length + 20);
                try
                {
                    return new String(fromStartBuffer.buf, offset, length - 1, "US-ASCII");
                }
                catch(UnsupportedEncodingException ex)
                {
                    throw new RuntimeException(ex);
                }
            }

            protected volatile Object readNextItem(DexReader dexreader, int i)
            {
                return readNextItem(dexreader, i);
            }

            final DexBuffer val$fromStartBuffer;
            final DexBackedOdexFile this$0;

            
            {
                this.this$0 = DexBackedOdexFile.this;
                fromStartBuffer = dexbuffer;
                super(buffer, offset, size);
            }
        }
;
    }

    public static DexBackedOdexFile fromInputStream(Opcodes opcodes, InputStream is)
        throws IOException
    {
        DexUtil.verifyOdexHeader(is);
        is.reset();
        byte odexBuf[] = new byte[40];
        ByteStreams.readFully(is, odexBuf);
        int dexOffset = OdexHeaderItem.getDexOffset(odexBuf);
        if(dexOffset > 40)
            ByteStreams.skipFully(is, dexOffset - 40);
        byte dexBuf[] = ByteStreams.toByteArray(is);
        return new DexBackedOdexFile(opcodes, odexBuf, dexBuf);
    }

    public int getOdexVersion()
    {
        return OdexHeaderItem.getVersion(odexBuf, 0);
    }

    private static final int DEPENDENCY_COUNT_OFFSET = 12;
    private static final int DEPENDENCY_START_OFFSET = 16;
    private final byte odexBuf[];
}
