// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommentToken.java

package org.yaml.snakeyaml.tokens;

import java.util.Objects;
import org.yaml.snakeyaml.comments.CommentType;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.tokens:
//            Token

public final class CommentToken extends Token
{

    public CommentToken(CommentType type, String value, Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
        Objects.requireNonNull(type);
        this.type = type;
        Objects.requireNonNull(value);
        this.value = value;
    }

    public CommentType getCommentType()
    {
        return type;
    }

    public String getValue()
    {
        return value;
    }

    public Token.ID getTokenId()
    {
        return Token.ID.Comment;
    }

    private final CommentType type;
    private final String value;
}
