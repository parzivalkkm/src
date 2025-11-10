// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommentType.java

package org.yaml.snakeyaml.comments;


public final class CommentType extends Enum
{

    public static CommentType[] values()
    {
        return (CommentType[])$VALUES.clone();
    }

    public static CommentType valueOf(String name)
    {
        return (CommentType)Enum.valueOf(org/yaml/snakeyaml/comments/CommentType, name);
    }

    private CommentType(String s, int i)
    {
        super(s, i);
    }

    public static final CommentType BLANK_LINE;
    public static final CommentType BLOCK;
    public static final CommentType IN_LINE;
    private static final CommentType $VALUES[];

    static 
    {
        BLANK_LINE = new CommentType("BLANK_LINE", 0);
        BLOCK = new CommentType("BLOCK", 1);
        IN_LINE = new CommentType("IN_LINE", 2);
        $VALUES = (new CommentType[] {
            BLANK_LINE, BLOCK, IN_LINE
        });
    }
}
