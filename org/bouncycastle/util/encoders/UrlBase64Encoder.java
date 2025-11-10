// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.encoders;


// Referenced classes of package org.bouncycastle.util.encoders:
//            Base64Encoder

public class UrlBase64Encoder extends Base64Encoder
{

    public UrlBase64Encoder()
    {
        encodingTable[encodingTable.length - 2] = 45;
        encodingTable[encodingTable.length - 1] = 95;
        padding = 46;
        initialiseDecodingTable();
    }
}
