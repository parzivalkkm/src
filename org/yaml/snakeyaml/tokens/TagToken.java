// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TagToken.java

package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.tokens:
//            Token, TagTuple

public final class TagToken extends Token
{

    public TagToken(TagTuple value, Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
        this.value = value;
    }

    public TagTuple getValue()
    {
        return value;
    }

    public Token.ID getTokenId()
    {
        return Token.ID.Tag;
    }

    private final TagTuple value;
}
