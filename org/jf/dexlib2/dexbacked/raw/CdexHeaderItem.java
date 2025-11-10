// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CdexHeaderItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.util.AnnotatedBytes;

public class CdexHeaderItem
{

    public CdexHeaderItem()
    {
    }

    public static boolean verifyMagic(byte buf[], int offset)
    {
        if(buf.length - offset < 8)
            return false;
        for(int i = 0; i < 4; i++)
            if(buf[offset + i] != MAGIC_VALUE[i])
                return false;

        for(int i = 4; i < 7; i++)
            if(buf[offset + i] < 48 || buf[offset + i] > 57)
                return false;

        return buf[offset + 7] == MAGIC_VALUE[7];
    }

    public static int getVersion(byte buf[], int offset)
    {
        if(!verifyMagic(buf, offset))
            return -1;
        else
            return getVersionUnchecked(buf, offset);
    }

    private static int getVersionUnchecked(byte buf[], int offset)
    {
        int version = (buf[offset + 4] - 48) * 100;
        version += (buf[offset + 5] - 48) * 10;
        version += buf[offset + 6] - 48;
        return version;
    }

    public static boolean isSupportedCdexVersion(int version)
    {
        for(int i = 0; i < SUPPORTED_CDEX_VERSIONS.length; i++)
            if(SUPPORTED_CDEX_VERSIONS[i] == version)
                return true;

        return false;
    }

    public static void annotateCdexHeaderFields(AnnotatedBytes out, DexBuffer buf)
    {
        out.annotate(4, "feature_flags: 0x%x", new Object[] {
            Integer.valueOf(buf.readInt(out.getCursor()))
        });
        out.annotate(4, "debug_info_offsets_pos: 0x%x", new Object[] {
            Integer.valueOf(buf.readInt(out.getCursor()))
        });
        out.annotate(4, "debug_info_offsets_table_offset: 0x%x", new Object[] {
            Integer.valueOf(buf.readInt(out.getCursor()))
        });
        out.annotate(4, "debug_info_base: 0x%x", new Object[] {
            Integer.valueOf(buf.readInt(out.getCursor()))
        });
    }

    private static final byte MAGIC_VALUE[] = {
        99, 100, 101, 120, 0, 0, 0, 0
    };
    private static final int SUPPORTED_CDEX_VERSIONS[] = {
        1
    };
    public static final int FEATURE_FLAGS_OFFSET = 112;
    public static final int DEBUG_INFO_OFFSETS_POS_OFFSET = 116;
    public static final int DEBUG_INFO_OFFSETS_TABLE_OFFSET = 120;
    public static final int DEBUG_INFO_BASE = 124;

}
