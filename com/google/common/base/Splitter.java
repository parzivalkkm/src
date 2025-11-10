// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Splitter.java

package com.google.common.base;

import java.util.*;
import java.util.regex.Pattern;

// Referenced classes of package com.google.common.base:
//            JdkPattern, CharMatcher, Preconditions, CommonPattern, 
//            CommonMatcher, Platform, AbstractIterator, Joiner

public final class Splitter
{
    private static abstract class SplittingIterator extends AbstractIterator
    {

        abstract int separatorStart(int i);

        abstract int separatorEnd(int i);

        protected String computeNext()
        {
            int nextStart = offset;
            do
            {
                if(offset == -1)
                    break;
                int start = nextStart;
                int separatorPosition = separatorStart(offset);
                int end;
                if(separatorPosition == -1)
                {
                    end = toSplit.length();
                    offset = -1;
                } else
                {
                    end = separatorPosition;
                    offset = separatorEnd(separatorPosition);
                }
                if(offset == nextStart)
                {
                    offset++;
                    if(offset > toSplit.length())
                        offset = -1;
                } else
                {
                    for(; start < end && trimmer.matches(toSplit.charAt(start)); start++);
                    for(; end > start && trimmer.matches(toSplit.charAt(end - 1)); end--);
                    if(omitEmptyStrings && start == end)
                    {
                        nextStart = offset;
                    } else
                    {
                        if(limit == 1)
                        {
                            end = toSplit.length();
                            offset = -1;
                            for(; end > start && trimmer.matches(toSplit.charAt(end - 1)); end--);
                        } else
                        {
                            limit--;
                        }
                        return toSplit.subSequence(start, end).toString();
                    }
                }
            } while(true);
            return (String)endOfData();
        }

        protected volatile Object computeNext()
        {
            return computeNext();
        }

        final CharSequence toSplit;
        final CharMatcher trimmer;
        final boolean omitEmptyStrings;
        int offset;
        int limit;

        protected SplittingIterator(Splitter splitter, CharSequence toSplit)
        {
            offset = 0;
            trimmer = splitter.trimmer;
            omitEmptyStrings = splitter.omitEmptyStrings;
            limit = splitter.limit;
            this.toSplit = toSplit;
        }
    }

    private static interface Strategy
    {

        public abstract Iterator iterator(Splitter splitter, CharSequence charsequence);
    }

    public static final class MapSplitter
    {

        public Map split(CharSequence sequence)
        {
            Map map = new LinkedHashMap();
            String entry;
            Iterator entryFields;
            for(Iterator iterator = outerSplitter.split(sequence).iterator(); iterator.hasNext(); Preconditions.checkArgument(!entryFields.hasNext(), "Chunk [%s] is not a valid entry", entry))
            {
                entry = (String)iterator.next();
                entryFields = entrySplitter.splittingIterator(entry);
                Preconditions.checkArgument(entryFields.hasNext(), "Chunk [%s] is not a valid entry", entry);
                String key = (String)entryFields.next();
                Preconditions.checkArgument(!map.containsKey(key), "Duplicate key [%s] found.", key);
                Preconditions.checkArgument(entryFields.hasNext(), "Chunk [%s] is not a valid entry", entry);
                String value = (String)entryFields.next();
                map.put(key, value);
            }

            return Collections.unmodifiableMap(map);
        }

        private static final String INVALID_ENTRY_MESSAGE = "Chunk [%s] is not a valid entry";
        private final Splitter outerSplitter;
        private final Splitter entrySplitter;

        private MapSplitter(Splitter outerSplitter, Splitter entrySplitter)
        {
            this.outerSplitter = outerSplitter;
            this.entrySplitter = (Splitter)Preconditions.checkNotNull(entrySplitter);
        }

    }


    private Splitter(Strategy strategy)
    {
        this(strategy, false, CharMatcher.none(), 0x7fffffff);
    }

    private Splitter(Strategy strategy, boolean omitEmptyStrings, CharMatcher trimmer, int limit)
    {
        this.strategy = strategy;
        this.omitEmptyStrings = omitEmptyStrings;
        this.trimmer = trimmer;
        this.limit = limit;
    }

    public static Splitter on(char separator)
    {
        return on(CharMatcher.is(separator));
    }

    public static Splitter on(CharMatcher separatorMatcher)
    {
        Preconditions.checkNotNull(separatorMatcher);
        return new Splitter(new Strategy(separatorMatcher) {

            public SplittingIterator iterator(Splitter splitter, CharSequence toSplit)
            {
                return splitter. new SplittingIterator(toSplit) {

                    int separatorStart(int start)
                    {
                        return separatorMatcher.indexIn(toSplit, start);
                    }

                    int separatorEnd(int separatorPosition)
                    {
                        return separatorPosition + 1;
                    }

                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super(Splitter.this, toSplit);
                    }
                }
;
            }

            public volatile Iterator iterator(Splitter splitter, CharSequence charsequence)
            {
                return iterator(splitter, charsequence);
            }

            final CharMatcher val$separatorMatcher;

            
            {
                separatorMatcher = charmatcher;
                super();
            }
        }
);
    }

    public static Splitter on(String separator)
    {
        Preconditions.checkArgument(separator.length() != 0, "The separator may not be the empty string.");
        if(separator.length() == 1)
            return on(separator.charAt(0));
        else
            return new Splitter(new Strategy(separator) {

                public SplittingIterator iterator(Splitter splitter, CharSequence toSplit)
                {
                    return splitter. new SplittingIterator(toSplit) {

                        public int separatorStart(int start)
                        {
                            int separatorLength = separator.length();
                            int p = start;
                            int last = toSplit.length() - separatorLength;
label0:
                            do
                            {
label1:
                                {
                                    if(p > last)
                                        break label0;
                                    for(int i = 0; i < separatorLength; i++)
                                        if(toSplit.charAt(i + p) != separator.charAt(i))
                                            break label1;

                                    return p;
                                }
                                p++;
                            } while(true);
                            return -1;
                        }

                        public int separatorEnd(int separatorPosition)
                        {
                            return separatorPosition + separator.length();
                        }

                        final _cls2 this$0;

                    
                    {
                        this.this$0 = _cls2.this;
                        super(Splitter.this, toSplit);
                    }
                    }
;
                }

                public volatile Iterator iterator(Splitter splitter, CharSequence charsequence)
                {
                    return iterator(splitter, charsequence);
                }

                final String val$separator;

            
            {
                separator = s;
                super();
            }
            }
);
    }

    public static Splitter on(Pattern separatorPattern)
    {
        return on(((CommonPattern) (new JdkPattern(separatorPattern))));
    }

    private static Splitter on(CommonPattern separatorPattern)
    {
        Preconditions.checkArgument(!separatorPattern.matcher("").matches(), "The pattern may not match the empty string: %s", separatorPattern);
        return new Splitter(new Strategy(separatorPattern) {

            public SplittingIterator iterator(Splitter splitter, final CharSequence toSplit)
            {
                CommonMatcher matcher = separatorPattern.matcher(toSplit);
                return splitter. new SplittingIterator(matcher) {

                    public int separatorStart(int start)
                    {
                        return matcher.find(start) ? matcher.start() : -1;
                    }

                    public int separatorEnd(int separatorPosition)
                    {
                        return matcher.end();
                    }

                    final CommonMatcher val$matcher;
                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        matcher = commonmatcher;
                        super(Splitter.this, toSplit);
                    }
                }
;
            }

            public volatile Iterator iterator(Splitter splitter, CharSequence charsequence)
            {
                return iterator(splitter, charsequence);
            }

            final CommonPattern val$separatorPattern;

            
            {
                separatorPattern = commonpattern;
                super();
            }
        }
);
    }

    public static Splitter onPattern(String separatorPattern)
    {
        return on(Platform.compilePattern(separatorPattern));
    }

    public static Splitter fixedLength(int length)
    {
        Preconditions.checkArgument(length > 0, "The length may not be less than 1");
        return new Splitter(new Strategy(length) {

            public SplittingIterator iterator(Splitter splitter, CharSequence toSplit)
            {
                return splitter. new SplittingIterator(toSplit) {

                    public int separatorStart(int start)
                    {
                        int nextChunkStart = start + length;
                        return nextChunkStart >= toSplit.length() ? -1 : nextChunkStart;
                    }

                    public int separatorEnd(int separatorPosition)
                    {
                        return separatorPosition;
                    }

                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        super(Splitter.this, toSplit);
                    }
                }
;
            }

            public volatile Iterator iterator(Splitter splitter, CharSequence charsequence)
            {
                return iterator(splitter, charsequence);
            }

            final int val$length;

            
            {
                length = i;
                super();
            }
        }
);
    }

    public Splitter omitEmptyStrings()
    {
        return new Splitter(strategy, true, trimmer, limit);
    }

    public Splitter limit(int limit)
    {
        Preconditions.checkArgument(limit > 0, "must be greater than zero: %s", limit);
        return new Splitter(strategy, omitEmptyStrings, trimmer, limit);
    }

    public Splitter trimResults()
    {
        return trimResults(CharMatcher.whitespace());
    }

    public Splitter trimResults(CharMatcher trimmer)
    {
        Preconditions.checkNotNull(trimmer);
        return new Splitter(strategy, omitEmptyStrings, trimmer, limit);
    }

    public Iterable split(final CharSequence sequence)
    {
        Preconditions.checkNotNull(sequence);
        return new Iterable() {

            public Iterator iterator()
            {
                return splittingIterator(sequence);
            }

            public String toString()
            {
                return Joiner.on(", ").appendTo((new StringBuilder()).append('['), this).append(']').toString();
            }

            final CharSequence val$sequence;
            final Splitter this$0;

            
            {
                this.this$0 = Splitter.this;
                sequence = charsequence;
                super();
            }
        }
;
    }

    private Iterator splittingIterator(CharSequence sequence)
    {
        return strategy.iterator(this, sequence);
    }

    public List splitToList(CharSequence sequence)
    {
        Preconditions.checkNotNull(sequence);
        Iterator iterator = splittingIterator(sequence);
        List result = new ArrayList();
        for(; iterator.hasNext(); result.add(iterator.next()));
        return Collections.unmodifiableList(result);
    }

    public MapSplitter withKeyValueSeparator(String separator)
    {
        return withKeyValueSeparator(on(separator));
    }

    public MapSplitter withKeyValueSeparator(char separator)
    {
        return withKeyValueSeparator(on(separator));
    }

    public MapSplitter withKeyValueSeparator(Splitter keyValueSplitter)
    {
        return new MapSplitter(this, keyValueSplitter);
    }

    private final CharMatcher trimmer;
    private final boolean omitEmptyStrings;
    private final Strategy strategy;
    private final int limit;




}
