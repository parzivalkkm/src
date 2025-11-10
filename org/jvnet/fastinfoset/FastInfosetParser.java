// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetParser.java

package org.jvnet.fastinfoset;

import java.util.Map;

public interface FastInfosetParser
{

    public abstract void setStringInterning(boolean flag);

    public abstract boolean getStringInterning();

    public abstract void setBufferSize(int i);

    public abstract int getBufferSize();

    public abstract void setRegisteredEncodingAlgorithms(Map map);

    public abstract Map getRegisteredEncodingAlgorithms();

    public abstract void setExternalVocabularies(Map map);

    /**
     * @deprecated Method getExternalVocabularies is deprecated
     */

    public abstract Map getExternalVocabularies();

    public abstract void setParseFragments(boolean flag);

    public abstract boolean getParseFragments();

    public abstract void setForceStreamClose(boolean flag);

    public abstract boolean getForceStreamClose();

    public static final String STRING_INTERNING_PROPERTY = "http://jvnet.org/fastinfoset/parser/properties/string-interning";
    public static final String BUFFER_SIZE_PROPERTY = "http://jvnet.org/fastinfoset/parser/properties/buffer-size";
    public static final String REGISTERED_ENCODING_ALGORITHMS_PROPERTY = "http://jvnet.org/fastinfoset/parser/properties/registered-encoding-algorithms";
    public static final String EXTERNAL_VOCABULARIES_PROPERTY = "http://jvnet.org/fastinfoset/parser/properties/external-vocabularies";
    public static final String FORCE_STREAM_CLOSE_PROPERTY = "http://jvnet.org/fastinfoset/parser/properties/force-stream-close";
}
