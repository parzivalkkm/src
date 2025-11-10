// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedLists.java

package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Ordering, Lists

final class SortedLists
{
    static abstract class KeyAbsentBehavior extends Enum
    {

        public static KeyAbsentBehavior[] values()
        {
            return (KeyAbsentBehavior[])$VALUES.clone();
        }

        public static KeyAbsentBehavior valueOf(String name)
        {
            return (KeyAbsentBehavior)Enum.valueOf(com/google/common/collect/SortedLists$KeyAbsentBehavior, name);
        }

        abstract int resultIndex(int i);

        public static final KeyAbsentBehavior NEXT_LOWER;
        public static final KeyAbsentBehavior NEXT_HIGHER;
        public static final KeyAbsentBehavior INVERTED_INSERTION_INDEX;
        private static final KeyAbsentBehavior $VALUES[];

        static 
        {
            NEXT_LOWER = new KeyAbsentBehavior("NEXT_LOWER", 0) {

                int resultIndex(int higherIndex)
                {
                    return higherIndex - 1;
                }

            }
;
            NEXT_HIGHER = new KeyAbsentBehavior("NEXT_HIGHER", 1) {

                public int resultIndex(int higherIndex)
                {
                    return higherIndex;
                }

            }
;
            INVERTED_INSERTION_INDEX = new KeyAbsentBehavior("INVERTED_INSERTION_INDEX", 2) {

                public int resultIndex(int higherIndex)
                {
                    return ~higherIndex;
                }

            }
;
            $VALUES = (new KeyAbsentBehavior[] {
                NEXT_LOWER, NEXT_HIGHER, INVERTED_INSERTION_INDEX
            });
        }

        private KeyAbsentBehavior(String s, int i)
        {
            super(s, i);
        }

    }

    static abstract class KeyPresentBehavior extends Enum
    {

        public static KeyPresentBehavior[] values()
        {
            return (KeyPresentBehavior[])$VALUES.clone();
        }

        public static KeyPresentBehavior valueOf(String name)
        {
            return (KeyPresentBehavior)Enum.valueOf(com/google/common/collect/SortedLists$KeyPresentBehavior, name);
        }

        abstract int resultIndex(Comparator comparator, Object obj, List list, int i);

        public static final KeyPresentBehavior ANY_PRESENT;
        public static final KeyPresentBehavior LAST_PRESENT;
        public static final KeyPresentBehavior FIRST_PRESENT;
        public static final KeyPresentBehavior FIRST_AFTER;
        public static final KeyPresentBehavior LAST_BEFORE;
        private static final KeyPresentBehavior $VALUES[];

        static 
        {
            ANY_PRESENT = new KeyPresentBehavior("ANY_PRESENT", 0) {

                int resultIndex(Comparator comparator, Object key, List list, int foundIndex)
                {
                    return foundIndex;
                }

            }
;
            LAST_PRESENT = new KeyPresentBehavior("LAST_PRESENT", 1) {

                int resultIndex(Comparator comparator, Object key, List list, int foundIndex)
                {
                    int lower = foundIndex;
                    for(int upper = list.size() - 1; lower < upper;)
                    {
                        int middle = lower + upper + 1 >>> 1;
                        int c = comparator.compare(list.get(middle), key);
                        if(c > 0)
                            upper = middle - 1;
                        else
                            lower = middle;
                    }

                    return lower;
                }

            }
;
            FIRST_PRESENT = new KeyPresentBehavior("FIRST_PRESENT", 2) {

                int resultIndex(Comparator comparator, Object key, List list, int foundIndex)
                {
                    int lower = 0;
                    for(int upper = foundIndex; lower < upper;)
                    {
                        int middle = lower + upper >>> 1;
                        int c = comparator.compare(list.get(middle), key);
                        if(c < 0)
                            lower = middle + 1;
                        else
                            upper = middle;
                    }

                    return lower;
                }

            }
;
            FIRST_AFTER = new KeyPresentBehavior("FIRST_AFTER", 3) {

                public int resultIndex(Comparator comparator, Object key, List list, int foundIndex)
                {
                    return LAST_PRESENT.resultIndex(comparator, key, list, foundIndex) + 1;
                }

            }
;
            LAST_BEFORE = new KeyPresentBehavior("LAST_BEFORE", 4) {

                public int resultIndex(Comparator comparator, Object key, List list, int foundIndex)
                {
                    return FIRST_PRESENT.resultIndex(comparator, key, list, foundIndex) - 1;
                }

            }
;
            $VALUES = (new KeyPresentBehavior[] {
                ANY_PRESENT, LAST_PRESENT, FIRST_PRESENT, FIRST_AFTER, LAST_BEFORE
            });
        }

        private KeyPresentBehavior(String s, int i)
        {
            super(s, i);
        }

    }


    private SortedLists()
    {
    }

    public static int binarySearch(List list, Comparable e, KeyPresentBehavior presentBehavior, KeyAbsentBehavior absentBehavior)
    {
        Preconditions.checkNotNull(e);
        return binarySearch(list, e, ((Comparator) (Ordering.natural())), presentBehavior, absentBehavior);
    }

    public static int binarySearch(List list, Function keyFunction, Comparable key, KeyPresentBehavior presentBehavior, KeyAbsentBehavior absentBehavior)
    {
        return binarySearch(list, keyFunction, key, ((Comparator) (Ordering.natural())), presentBehavior, absentBehavior);
    }

    public static int binarySearch(List list, Function keyFunction, Object key, Comparator keyComparator, KeyPresentBehavior presentBehavior, KeyAbsentBehavior absentBehavior)
    {
        return binarySearch(Lists.transform(list, keyFunction), key, keyComparator, presentBehavior, absentBehavior);
    }

    public static int binarySearch(List list, Object key, Comparator comparator, KeyPresentBehavior presentBehavior, KeyAbsentBehavior absentBehavior)
    {
        Preconditions.checkNotNull(comparator);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(presentBehavior);
        Preconditions.checkNotNull(absentBehavior);
        if(!(list instanceof RandomAccess))
            list = Lists.newArrayList(list);
        int lower = 0;
        for(int upper = list.size() - 1; lower <= upper;)
        {
            int middle = lower + upper >>> 1;
            int c = comparator.compare(key, list.get(middle));
            if(c < 0)
                upper = middle - 1;
            else
            if(c > 0)
                lower = middle + 1;
            else
                return lower + presentBehavior.resultIndex(comparator, key, list.subList(lower, upper + 1), middle - lower);
        }

        return absentBehavior.resultIndex(lower);
    }
}
