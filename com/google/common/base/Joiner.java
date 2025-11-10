// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Joiner.java

package com.google.common.base;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.google.common.base:
//            Preconditions

public class Joiner
{
    public static final class MapJoiner
    {

        public Appendable appendTo(Appendable appendable, Map map)
            throws IOException
        {
            return appendTo(appendable, ((Iterable) (map.entrySet())));
        }

        public StringBuilder appendTo(StringBuilder builder, Map map)
        {
            return appendTo(builder, ((Iterable) (map.entrySet())));
        }

        public Appendable appendTo(Appendable appendable, Iterable entries)
            throws IOException
        {
            return appendTo(appendable, entries.iterator());
        }

        public Appendable appendTo(Appendable appendable, Iterator parts)
            throws IOException
        {
            Preconditions.checkNotNull(appendable);
            if(parts.hasNext())
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)parts.next();
                appendable.append(joiner.toString(entry.getKey()));
                appendable.append(keyValueSeparator);
                appendable.append(joiner.toString(entry.getValue()));
                java.util.Map.Entry e;
                for(; parts.hasNext(); appendable.append(joiner.toString(e.getValue())))
                {
                    appendable.append(joiner.separator);
                    e = (java.util.Map.Entry)parts.next();
                    appendable.append(joiner.toString(e.getKey()));
                    appendable.append(keyValueSeparator);
                }

            }
            return appendable;
        }

        public StringBuilder appendTo(StringBuilder builder, Iterable entries)
        {
            return appendTo(builder, entries.iterator());
        }

        public StringBuilder appendTo(StringBuilder builder, Iterator entries)
        {
            try
            {
                appendTo(((Appendable) (builder)), entries);
            }
            catch(IOException impossible)
            {
                throw new AssertionError(impossible);
            }
            return builder;
        }

        public String join(Map map)
        {
            return join(((Iterable) (map.entrySet())));
        }

        public String join(Iterable entries)
        {
            return join(entries.iterator());
        }

        public String join(Iterator entries)
        {
            return appendTo(new StringBuilder(), entries).toString();
        }

        public MapJoiner useForNull(String nullText)
        {
            return new MapJoiner(joiner.useForNull(nullText), keyValueSeparator);
        }

        private final Joiner joiner;
        private final String keyValueSeparator;

        private MapJoiner(Joiner joiner, String keyValueSeparator)
        {
            this.joiner = joiner;
            this.keyValueSeparator = (String)Preconditions.checkNotNull(keyValueSeparator);
        }

    }


    public static Joiner on(String separator)
    {
        return new Joiner(separator);
    }

    public static Joiner on(char separator)
    {
        return new Joiner(String.valueOf(separator));
    }

    private Joiner(String separator)
    {
        this.separator = (String)Preconditions.checkNotNull(separator);
    }

    private Joiner(Joiner prototype)
    {
        separator = prototype.separator;
    }

    public Appendable appendTo(Appendable appendable, Iterable parts)
        throws IOException
    {
        return appendTo(appendable, parts.iterator());
    }

    public Appendable appendTo(Appendable appendable, Iterator parts)
        throws IOException
    {
        Preconditions.checkNotNull(appendable);
        if(parts.hasNext())
        {
            appendable.append(toString(parts.next()));
            for(; parts.hasNext(); appendable.append(toString(parts.next())))
                appendable.append(separator);

        }
        return appendable;
    }

    public final Appendable appendTo(Appendable appendable, Object parts[])
        throws IOException
    {
        return appendTo(appendable, ((Iterable) (Arrays.asList(parts))));
    }

    public final transient Appendable appendTo(Appendable appendable, Object first, Object second, Object rest[])
        throws IOException
    {
        return appendTo(appendable, iterable(first, second, rest));
    }

    public final StringBuilder appendTo(StringBuilder builder, Iterable parts)
    {
        return appendTo(builder, parts.iterator());
    }

    public final StringBuilder appendTo(StringBuilder builder, Iterator parts)
    {
        try
        {
            appendTo(((Appendable) (builder)), parts);
        }
        catch(IOException impossible)
        {
            throw new AssertionError(impossible);
        }
        return builder;
    }

    public final StringBuilder appendTo(StringBuilder builder, Object parts[])
    {
        return appendTo(builder, ((Iterable) (Arrays.asList(parts))));
    }

    public final transient StringBuilder appendTo(StringBuilder builder, Object first, Object second, Object rest[])
    {
        return appendTo(builder, iterable(first, second, rest));
    }

    public final String join(Iterable parts)
    {
        return join(parts.iterator());
    }

    public final String join(Iterator parts)
    {
        return appendTo(new StringBuilder(), parts).toString();
    }

    public final String join(Object parts[])
    {
        return join(((Iterable) (Arrays.asList(parts))));
    }

    public final transient String join(Object first, Object second, Object rest[])
    {
        return join(iterable(first, second, rest));
    }

    public Joiner useForNull(String nullText)
    {
        Preconditions.checkNotNull(nullText);
        return new Joiner(nullText) {

            CharSequence toString(Object part)
            {
                return ((CharSequence) (part != null ? Joiner.this.toString(part) : nullText));
            }

            public Joiner useForNull(String nullText)
            {
                throw new UnsupportedOperationException("already specified useForNull");
            }

            public Joiner skipNulls()
            {
                throw new UnsupportedOperationException("already specified useForNull");
            }

            final String val$nullText;
            final Joiner this$0;

            
            {
                this.this$0 = Joiner.this;
                nullText = s;
                super(prototype, null);
            }
        }
;
    }

    public Joiner skipNulls()
    {
        return new Joiner(this) {

            public Appendable appendTo(Appendable appendable, Iterator parts)
                throws IOException
            {
                Preconditions.checkNotNull(appendable, "appendable");
                Preconditions.checkNotNull(parts, "parts");
                do
                {
                    if(!parts.hasNext())
                        break;
                    Object part = parts.next();
                    if(part == null)
                        continue;
                    appendable.append(toString(part));
                    break;
                } while(true);
                do
                {
                    if(!parts.hasNext())
                        break;
                    Object part = parts.next();
                    if(part != null)
                    {
                        appendable.append(separator);
                        appendable.append(toString(part));
                    }
                } while(true);
                return appendable;
            }

            public Joiner useForNull(String nullText)
            {
                throw new UnsupportedOperationException("already specified skipNulls");
            }

            public MapJoiner withKeyValueSeparator(String kvs)
            {
                throw new UnsupportedOperationException("can't use .skipNulls() with maps");
            }

            final Joiner this$0;

            
            {
                this.this$0 = Joiner.this;
                super(prototype, null);
            }
        }
;
    }

    public MapJoiner withKeyValueSeparator(char keyValueSeparator)
    {
        return withKeyValueSeparator(String.valueOf(keyValueSeparator));
    }

    public MapJoiner withKeyValueSeparator(String keyValueSeparator)
    {
        return new MapJoiner(this, keyValueSeparator);
    }

    CharSequence toString(Object part)
    {
        Preconditions.checkNotNull(part);
        return ((CharSequence) ((part instanceof CharSequence) ? (CharSequence)part : part.toString()));
    }

    private static Iterable iterable(Object first, Object second, Object rest[])
    {
        Preconditions.checkNotNull(((Object) (rest)));
        return new AbstractList(rest, first, second) {

            public int size()
            {
                return rest.length + 2;
            }

            public Object get(int index)
            {
                switch(index)
                {
                case 0: // '\0'
                    return first;

                case 1: // '\001'
                    return second;
                }
                return rest[index - 2];
            }

            final Object val$rest[];
            final Object val$first;
            final Object val$second;

            
            {
                rest = aobj;
                first = obj;
                second = obj1;
                super();
            }
        }
;
    }


    private final String separator;

}
