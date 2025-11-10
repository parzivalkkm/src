// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlowfishSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;

public class BlowfishSerializer extends Serializer
{

    public BlowfishSerializer(Serializer serializer, byte key[])
    {
        this.serializer = serializer;
        keySpec = new SecretKeySpec(key, "Blowfish");
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        Cipher cipher = getCipher(1);
        CipherOutputStream cipherStream = new CipherOutputStream(output, cipher);
        Output cipherOutput = new Output(cipherStream, 256) {

            public void close()
                throws KryoException
            {
            }

            final BlowfishSerializer this$0;

            
            {
                this.this$0 = BlowfishSerializer.this;
                super(outputStream, bufferSize);
            }
        }
;
        serializer.write(kryo, cipherOutput, object);
        cipherOutput.flush();
        try
        {
            cipherStream.close();
        }
        catch(IOException ex)
        {
            throw new KryoException(ex);
        }
    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        Cipher cipher = getCipher(2);
        CipherInputStream cipherInput = new CipherInputStream(input, cipher);
        return serializer.read(kryo, new Input(cipherInput, 256), type);
    }

    public Object copy(Kryo kryo, Object original)
    {
        return serializer.copy(kryo, original);
    }

    private static Cipher getCipher(int mode)
    {
        try
        {
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(mode, keySpec);
            return cipher;
        }
        catch(Exception ex)
        {
            throw new KryoException(ex);
        }
    }

    private final Serializer serializer;
    private static SecretKeySpec keySpec;
}
