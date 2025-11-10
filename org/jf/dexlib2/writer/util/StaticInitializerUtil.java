// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticInitializerUtil.java

package org.jf.dexlib2.writer.util;

import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import java.util.*;
import org.jf.dexlib2.base.value.BaseArrayEncodedValue;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.immutable.value.ImmutableEncodedValueFactory;
import org.jf.dexlib2.util.EncodedValueUtils;
import org.jf.util.AbstractForwardSequentialList;
import org.jf.util.CollectionUtils;

public class StaticInitializerUtil
{

    public StaticInitializerUtil()
    {
    }

    public static ArrayEncodedValue getStaticInitializers(final SortedSet sortedStaticFields)
    {
        final int lastIndex = CollectionUtils.lastIndexOf(sortedStaticFields, HAS_INITIALIZER);
        if(lastIndex > -1)
            return new BaseArrayEncodedValue() {

                public List getValue()
                {
                    return new AbstractForwardSequentialList() {

                        public Iterator iterator()
                        {
                            return FluentIterable.from(sortedStaticFields).limit(lastIndex + 1).transform(StaticInitializerUtil.GET_INITIAL_VALUE).iterator();
                        }

                        public int size()
                        {
                            return lastIndex + 1;
                        }

                        final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
                    }
;
                }

                final SortedSet val$sortedStaticFields;
                final int val$lastIndex;

            
            {
                sortedStaticFields = sortedset;
                lastIndex = i;
                super();
            }
            }
;
        else
            return null;
    }

    private static final Predicate HAS_INITIALIZER = new Predicate() {

        public boolean apply(Field input)
        {
            EncodedValue encodedValue = input.getInitialValue();
            return encodedValue != null && !EncodedValueUtils.isDefaultValue(encodedValue);
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Field)obj);
        }

    }
;
    private static final Function GET_INITIAL_VALUE = new Function() {

        public EncodedValue apply(Field input)
        {
            EncodedValue initialValue = input.getInitialValue();
            if(initialValue == null)
                return ImmutableEncodedValueFactory.defaultValueForType(input.getType());
            else
                return initialValue;
        }

        public volatile Object apply(Object obj)
        {
            return apply((Field)obj);
        }

    }
;


}
