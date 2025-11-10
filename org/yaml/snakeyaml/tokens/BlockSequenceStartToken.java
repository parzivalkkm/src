// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockSequenceStartToken.java

package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.tokens:
//            Token

public final class BlockSequenceStartToken extends Token
{

    public BlockSequenceStartToken(Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
    }

    public Token.ID getTokenId()
    {
        return Token.ID.BlockSequenceStart;
    }
}
