// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeflateSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.*;
import java.io.IOException;
import java.util.zip.*;

public class DeflateSerializer extends Serializer
{

    public DeflateSerializer(Serializer serializer)
    {
        noHeaders = true;
        compressionLevel = 4;
        this.serializer = serializer;
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        OutputChunked outputChunked;
        Deflater deflater;
        outputChunked = new OutputChunked(output, 256);
        deflater = new Deflater(compressionLevel, noHeaders);
        try
        {
            DeflaterOutputStream deflaterStream = new DeflaterOutputStream(outputChunked, deflater);
            Output deflaterOutput = new Output(deflaterStream, 256);
            serializer.write(kryo, deflaterOutput, object);
            deflaterOutput.flush();
            deflaterStream.finish();
        }
        catch(IOException ex)
        {
            throw new KryoException(ex);
        }
        deflater.end();
        break MISSING_BLOCK_LABEL_108;
        Exception exception;
        exception;
        deflater.end();
        throw exception;
        outputChunked.endChunk();
        return;
    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        Inflater inflater = new Inflater(noHeaders);
        Object obj;
        InflaterInputStream inflaterStream = new InflaterInputStream(new InputChunked(input, 256), inflater);
        obj = serializer.read(kryo, new Input(inflaterStream, 256), type);
        inflater.end();
        return obj;
        Exception exception;
        exception;
        inflater.end();
        throw exception;
    }

    public void setNoHeaders(boolean noHeaders)
    {
        this.noHeaders = noHeaders;
    }

    public void setCompressionLevel(int compressionLevel)
    {
        this.compressionLevel = compressionLevel;
    }

    public Object copy(Kryo kryo, Object original)
    {
        return serializer.copy(kryo, original);
    }

    private final Serializer serializer;
    private boolean noHeaders;
    private int compressionLevel;
}
