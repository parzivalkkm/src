// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Event.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

public abstract class Event
{
    public static final class ID extends Enum
    {

        public static ID[] values()
        {
            return (ID[])$VALUES.clone();
        }

        public static ID valueOf(String name)
        {
            return (ID)Enum.valueOf(org/yaml/snakeyaml/events/Event$ID, name);
        }

        public static final ID Alias;
        public static final ID Comment;
        public static final ID DocumentEnd;
        public static final ID DocumentStart;
        public static final ID MappingEnd;
        public static final ID MappingStart;
        public static final ID Scalar;
        public static final ID SequenceEnd;
        public static final ID SequenceStart;
        public static final ID StreamEnd;
        public static final ID StreamStart;
        private static final ID $VALUES[];

        static 
        {
            Alias = new ID("Alias", 0);
            Comment = new ID("Comment", 1);
            DocumentEnd = new ID("DocumentEnd", 2);
            DocumentStart = new ID("DocumentStart", 3);
            MappingEnd = new ID("MappingEnd", 4);
            MappingStart = new ID("MappingStart", 5);
            Scalar = new ID("Scalar", 6);
            SequenceEnd = new ID("SequenceEnd", 7);
            SequenceStart = new ID("SequenceStart", 8);
            StreamEnd = new ID("StreamEnd", 9);
            StreamStart = new ID("StreamStart", 10);
            $VALUES = (new ID[] {
                Alias, Comment, DocumentEnd, DocumentStart, MappingEnd, MappingStart, Scalar, SequenceEnd, SequenceStart, StreamEnd, 
                StreamStart
            });
        }

        private ID(String s, int i)
        {
            super(s, i);
        }
    }


    public Event(Mark startMark, Mark endMark)
    {
        this.startMark = startMark;
        this.endMark = endMark;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(getClass().getName()).append("(").append(getArguments()).append(")>").toString();
    }

    public Mark getStartMark()
    {
        return startMark;
    }

    public Mark getEndMark()
    {
        return endMark;
    }

    protected String getArguments()
    {
        return "";
    }

    public boolean is(ID id)
    {
        return getEventId() == id;
    }

    public abstract ID getEventId();

    public boolean equals(Object obj)
    {
        if(obj instanceof Event)
            return toString().equals(obj.toString());
        else
            return false;
    }

    public int hashCode()
    {
        return toString().hashCode();
    }

    private final Mark startMark;
    private final Mark endMark;
}
