// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultimapBuilder.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            CollectPreconditions, Ordering, Multimap, SortedSetMultimap, 
//            SetMultimap, Platform, ListMultimap, Multimaps

public abstract class MultimapBuilder
{
    public static abstract class SortedSetMultimapBuilder extends SetMultimapBuilder
    {

        public abstract SortedSetMultimap build();

        public SortedSetMultimap build(Multimap multimap)
        {
            return (SortedSetMultimap)super.build(multimap);
        }

        public volatile SetMultimap build(Multimap multimap)
        {
            return build(multimap);
        }

        public volatile SetMultimap build()
        {
            return build();
        }

        public volatile Multimap build(Multimap multimap)
        {
            return build(multimap);
        }

        public volatile Multimap build()
        {
            return build();
        }

        SortedSetMultimapBuilder()
        {
        }
    }

    public static abstract class SetMultimapBuilder extends MultimapBuilder
    {

        public abstract SetMultimap build();

        public SetMultimap build(Multimap multimap)
        {
            return (SetMultimap)build(multimap);
        }

        public volatile Multimap build(Multimap multimap)
        {
            return build(multimap);
        }

        public volatile Multimap build()
        {
            return build();
        }

        SetMultimapBuilder()
        {
        }
    }

    public static abstract class ListMultimapBuilder extends MultimapBuilder
    {

        public abstract ListMultimap build();

        public ListMultimap build(Multimap multimap)
        {
            return (ListMultimap)build(multimap);
        }

        public volatile Multimap build(Multimap multimap)
        {
            return build(multimap);
        }

        public volatile Multimap build()
        {
            return build();
        }

        ListMultimapBuilder()
        {
        }
    }

    public static abstract class MultimapBuilderWithKeys
    {

        abstract Map createMap();

        public ListMultimapBuilder arrayListValues()
        {
            return arrayListValues(2);
        }

        public ListMultimapBuilder arrayListValues(final int expectedValuesPerKey)
        {
            CollectPreconditions.checkNonnegative(expectedValuesPerKey, "expectedValuesPerKey");
            return new ListMultimapBuilder() {

                public ListMultimap build()
                {
                    return Multimaps.newListMultimap(createMap(), new ArrayListSupplier(expectedValuesPerKey));
                }

                public volatile Multimap build()
                {
                    return build();
                }

                final int val$expectedValuesPerKey;
                final MultimapBuilderWithKeys this$0;

                
                {
                    this.this$0 = MultimapBuilderWithKeys.this;
                    expectedValuesPerKey = i;
                    super();
                }
            }
;
        }

        public ListMultimapBuilder linkedListValues()
        {
            return new ListMultimapBuilder() {

                public ListMultimap build()
                {
                    return Multimaps.newListMultimap(createMap(), LinkedListSupplier.instance());
                }

                public volatile Multimap build()
                {
                    return build();
                }

                final MultimapBuilderWithKeys this$0;

                
                {
                    this.this$0 = MultimapBuilderWithKeys.this;
                    super();
                }
            }
;
        }

        public SetMultimapBuilder hashSetValues()
        {
            return hashSetValues(2);
        }

        public SetMultimapBuilder hashSetValues(final int expectedValuesPerKey)
        {
            CollectPreconditions.checkNonnegative(expectedValuesPerKey, "expectedValuesPerKey");
            return new SetMultimapBuilder() {

                public SetMultimap build()
                {
                    return Multimaps.newSetMultimap(createMap(), new HashSetSupplier(expectedValuesPerKey));
                }

                public volatile Multimap build()
                {
                    return build();
                }

                final int val$expectedValuesPerKey;
                final MultimapBuilderWithKeys this$0;

                
                {
                    this.this$0 = MultimapBuilderWithKeys.this;
                    expectedValuesPerKey = i;
                    super();
                }
            }
;
        }

        public SetMultimapBuilder linkedHashSetValues()
        {
            return linkedHashSetValues(2);
        }

        public SetMultimapBuilder linkedHashSetValues(final int expectedValuesPerKey)
        {
            CollectPreconditions.checkNonnegative(expectedValuesPerKey, "expectedValuesPerKey");
            return new SetMultimapBuilder() {

                public SetMultimap build()
                {
                    return Multimaps.newSetMultimap(createMap(), new LinkedHashSetSupplier(expectedValuesPerKey));
                }

                public volatile Multimap build()
                {
                    return build();
                }

                final int val$expectedValuesPerKey;
                final MultimapBuilderWithKeys this$0;

                
                {
                    this.this$0 = MultimapBuilderWithKeys.this;
                    expectedValuesPerKey = i;
                    super();
                }
            }
;
        }

        public SortedSetMultimapBuilder treeSetValues()
        {
            return treeSetValues(((Comparator) (Ordering.natural())));
        }

        public SortedSetMultimapBuilder treeSetValues(final Comparator comparator)
        {
            Preconditions.checkNotNull(comparator, "comparator");
            return new SortedSetMultimapBuilder() {

                public SortedSetMultimap build()
                {
                    return Multimaps.newSortedSetMultimap(createMap(), new TreeSetSupplier(comparator));
                }

                public volatile SetMultimap build()
                {
                    return build();
                }

                public volatile Multimap build()
                {
                    return build();
                }

                final Comparator val$comparator;
                final MultimapBuilderWithKeys this$0;

                
                {
                    this.this$0 = MultimapBuilderWithKeys.this;
                    comparator = comparator1;
                    super();
                }
            }
;
        }

        public SetMultimapBuilder enumSetValues(final Class valueClass)
        {
            Preconditions.checkNotNull(valueClass, "valueClass");
            return new SetMultimapBuilder() {

                public SetMultimap build()
                {
                    Supplier factory = new EnumSetSupplier(valueClass);
                    return Multimaps.newSetMultimap(createMap(), factory);
                }

                public volatile Multimap build()
                {
                    return build();
                }

                final Class val$valueClass;
                final MultimapBuilderWithKeys this$0;

                
                {
                    this.this$0 = MultimapBuilderWithKeys.this;
                    valueClass = class1;
                    super();
                }
            }
;
        }

        private static final int DEFAULT_EXPECTED_VALUES_PER_KEY = 2;

        MultimapBuilderWithKeys()
        {
        }
    }

    private static final class EnumSetSupplier
        implements Supplier, Serializable
    {

        public Set get()
        {
            return EnumSet.noneOf(clazz);
        }

        public volatile Object get()
        {
            return get();
        }

        private final Class clazz;

        EnumSetSupplier(Class clazz)
        {
            this.clazz = (Class)Preconditions.checkNotNull(clazz);
        }
    }

    private static final class TreeSetSupplier
        implements Supplier, Serializable
    {

        public SortedSet get()
        {
            return new TreeSet(comparator);
        }

        public volatile Object get()
        {
            return get();
        }

        private final Comparator comparator;

        TreeSetSupplier(Comparator comparator)
        {
            this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
        }
    }

    private static final class LinkedHashSetSupplier
        implements Supplier, Serializable
    {

        public Set get()
        {
            return Platform.newLinkedHashSetWithExpectedSize(expectedValuesPerKey);
        }

        public volatile Object get()
        {
            return get();
        }

        private final int expectedValuesPerKey;

        LinkedHashSetSupplier(int expectedValuesPerKey)
        {
            this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(expectedValuesPerKey, "expectedValuesPerKey");
        }
    }

    private static final class HashSetSupplier
        implements Supplier, Serializable
    {

        public Set get()
        {
            return Platform.newHashSetWithExpectedSize(expectedValuesPerKey);
        }

        public volatile Object get()
        {
            return get();
        }

        private final int expectedValuesPerKey;

        HashSetSupplier(int expectedValuesPerKey)
        {
            this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(expectedValuesPerKey, "expectedValuesPerKey");
        }
    }

    private static final class LinkedListSupplier extends Enum
        implements Supplier
    {

        public static LinkedListSupplier[] values()
        {
            return (LinkedListSupplier[])$VALUES.clone();
        }

        public static LinkedListSupplier valueOf(String name)
        {
            return (LinkedListSupplier)Enum.valueOf(com/google/common/collect/MultimapBuilder$LinkedListSupplier, name);
        }

        public static Supplier instance()
        {
            Supplier result = INSTANCE;
            return result;
        }

        public List get()
        {
            return new LinkedList();
        }

        public volatile Object get()
        {
            return get();
        }

        public static final LinkedListSupplier INSTANCE;
        private static final LinkedListSupplier $VALUES[];

        static 
        {
            INSTANCE = new LinkedListSupplier("INSTANCE", 0);
            $VALUES = (new LinkedListSupplier[] {
                INSTANCE
            });
        }

        private LinkedListSupplier(String s, int i)
        {
            super(s, i);
        }
    }

    private static final class ArrayListSupplier
        implements Supplier, Serializable
    {

        public List get()
        {
            return new ArrayList(expectedValuesPerKey);
        }

        public volatile Object get()
        {
            return get();
        }

        private final int expectedValuesPerKey;

        ArrayListSupplier(int expectedValuesPerKey)
        {
            this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(expectedValuesPerKey, "expectedValuesPerKey");
        }
    }


    private MultimapBuilder()
    {
    }

    public static MultimapBuilderWithKeys hashKeys()
    {
        return hashKeys(8);
    }

    public static MultimapBuilderWithKeys hashKeys(int expectedKeys)
    {
        CollectPreconditions.checkNonnegative(expectedKeys, "expectedKeys");
        return new MultimapBuilderWithKeys(expectedKeys) {

            Map createMap()
            {
                return Platform.newHashMapWithExpectedSize(expectedKeys);
            }

            final int val$expectedKeys;

            
            {
                expectedKeys = i;
                super();
            }
        }
;
    }

    public static MultimapBuilderWithKeys linkedHashKeys()
    {
        return linkedHashKeys(8);
    }

    public static MultimapBuilderWithKeys linkedHashKeys(int expectedKeys)
    {
        CollectPreconditions.checkNonnegative(expectedKeys, "expectedKeys");
        return new MultimapBuilderWithKeys(expectedKeys) {

            Map createMap()
            {
                return Platform.newLinkedHashMapWithExpectedSize(expectedKeys);
            }

            final int val$expectedKeys;

            
            {
                expectedKeys = i;
                super();
            }
        }
;
    }

    public static MultimapBuilderWithKeys treeKeys()
    {
        return treeKeys(((Comparator) (Ordering.natural())));
    }

    public static MultimapBuilderWithKeys treeKeys(Comparator comparator)
    {
        Preconditions.checkNotNull(comparator);
        return new MultimapBuilderWithKeys(comparator) {

            Map createMap()
            {
                return new TreeMap(comparator);
            }

            final Comparator val$comparator;

            
            {
                comparator = comparator1;
                super();
            }
        }
;
    }

    public static MultimapBuilderWithKeys enumKeys(Class keyClass)
    {
        Preconditions.checkNotNull(keyClass);
        return new MultimapBuilderWithKeys(keyClass) {

            Map createMap()
            {
                return new EnumMap(keyClass);
            }

            final Class val$keyClass;

            
            {
                keyClass = class1;
                super();
            }
        }
;
    }

    public abstract Multimap build();

    public Multimap build(Multimap multimap)
    {
        Multimap result = build();
        result.putAll(multimap);
        return result;
    }


    private static final int DEFAULT_EXPECTED_KEYS = 8;
}
