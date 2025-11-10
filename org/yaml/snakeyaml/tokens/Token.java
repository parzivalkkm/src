// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Token.java

package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;

public abstract class Token
{
    public static final class ID extends Enum
    {

        public static ID[] values()
        {
            return (ID[])$VALUES.clone();
        }

        public static ID valueOf(String name)
        {
            return (ID)Enum.valueOf(org/yaml/snakeyaml/tokens/Token$ID, name);
        }

        public String toString()
        {
            return description;
        }

        public static final ID Alias;
        public static final ID Anchor;
        public static final ID BlockEnd;
        public static final ID BlockEntry;
        public static final ID BlockMappingStart;
        public static final ID BlockSequenceStart;
        public static final ID Directive;
        public static final ID DocumentEnd;
        public static final ID DocumentStart;
        public static final ID FlowEntry;
        public static final ID FlowMappingEnd;
        public static final ID FlowMappingStart;
        public static final ID FlowSequenceEnd;
        public static final ID FlowSequenceStart;
        public static final ID Key;
        public static final ID Scalar;
        public static final ID StreamEnd;
        public static final ID StreamStart;
        public static final ID Tag;
        public static final ID Value;
        public static final ID Whitespace;
        public static final ID Comment;
        public static final ID Error;
        private final String description;
        private static final ID $VALUES[];

        static 
        {
            Alias = new ID("Alias", 0, "<alias>");
            Anchor = new ID("Anchor", 1, "<anchor>");
            BlockEnd = new ID("BlockEnd", 2, "<block end>");
            BlockEntry = new ID("BlockEntry", 3, "-");
            BlockMappingStart = new ID("BlockMappingStart", 4, "<block mapping start>");
            BlockSequenceStart = new ID("BlockSequenceStart", 5, "<block sequence start>");
            Directive = new ID("Directive", 6, "<directive>");
            DocumentEnd = new ID("DocumentEnd", 7, "<document end>");
            DocumentStart = new ID("DocumentStart", 8, "<document start>");
            FlowEntry = new ID("FlowEntry", 9, ",");
            FlowMappingEnd = new ID("FlowMappingEnd", 10, "}");
            FlowMappingStart = new ID("FlowMappingStart", 11, "{");
            FlowSequenceEnd = new ID("FlowSequenceEnd", 12, "]");
            FlowSequenceStart = new ID("FlowSequenceStart", 13, "[");
            Key = new ID("Key", 14, "?");
            Scalar = new ID("Scalar", 15, "<scalar>");
            StreamEnd = new ID("StreamEnd", 16, "<stream end>");
            StreamStart = new ID("StreamStart", 17, "<stream start>");
            Tag = new ID("Tag", 18, "<tag>");
            Value = new ID("Value", 19, ":");
            Whitespace = new ID("Whitespace", 20, "<whitespace>");
            Comment = new ID("Comment", 21, "#");
            Error = new ID("Error", 22, "<error>");
            $VALUES = (new ID[] {
                Alias, Anchor, BlockEnd, BlockEntry, BlockMappingStart, BlockSequenceStart, Directive, DocumentEnd, DocumentStart, FlowEntry, 
                FlowMappingEnd, FlowMappingStart, FlowSequenceEnd, FlowSequenceStart, Key, Scalar, StreamEnd, StreamStart, Tag, Value, 
                Whitespace, Comment, Error
            });
        }

        private ID(String s1, int i, String s)
        {
            super(s1, i);
            description = s;
        }
    }


    public Token(Mark startMark, Mark endMark)
    {
        if(startMark == null || endMark == null)
        {
            throw new YAMLException("Token requires marks.");
        } else
        {
            this.startMark = startMark;
            this.endMark = endMark;
            return;
        }
    }

    public Mark getStartMark()
    {
        return startMark;
    }

    public Mark getEndMark()
    {
        return endMark;
    }

    public abstract ID getTokenId();

    private final Mark startMark;
    private final Mark endMark;
}
