// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package com.google.common.util.concurrent:
//            AggregateFuture

abstract class CollectionFuture extends AggregateFuture
{
    static final class ListFuture extends CollectionFuture
    {
        private final class ListFutureRunningState extends CollectionFutureRunningState
        {

            public List combine(List values)
            {
                List result = Lists.newArrayListWithCapacity(values.size());
                Optional element;
                for(Iterator iterator = values.iterator(); iterator.hasNext(); result.add(element == null ? null : element.orNull()))
                    element = (Optional)iterator.next();

                return Collections.unmodifiableList(result);
            }

            public volatile Object combine(List list)
            {
                return combine(list);
            }

            final ListFuture this$0;

            ListFutureRunningState(ImmutableCollection futures, boolean allMustSucceed)
            {
                this$0 = ListFuture.this;
                super(futures, allMustSucceed);
            }
        }


        ListFuture(ImmutableCollection futures, boolean allMustSucceed)
        {
            init(new ListFutureRunningState(futures, allMustSucceed));
        }
    }

    abstract class CollectionFutureRunningState extends AggregateFuture.RunningState
    {

        final void collectOneValue(boolean allMustSucceed, int index, Object returnValue)
        {
            List localValues = values;
            if(localValues != null)
                localValues.set(index, Optional.fromNullable(returnValue));
            else
                Preconditions.checkState(allMustSucceed || isCancelled(), "Future was done before all dependencies completed");
        }

        final void handleAllCompleted()
        {
            List localValues = values;
            if(localValues != null)
                set(combine(localValues));
            else
                Preconditions.checkState(isDone());
        }

        void releaseResourcesAfterFailure()
        {
            super.releaseResourcesAfterFailure();
            values = null;
        }

        abstract Object combine(List list);

        private List values;
        final CollectionFuture this$0;

        CollectionFutureRunningState(ImmutableCollection futures, boolean allMustSucceed)
        {
            this.this$0 = CollectionFuture.this;
            super(CollectionFuture.this, futures, allMustSucceed, true);
            values = (List)(futures.isEmpty() ? ImmutableList.of() : Lists.newArrayListWithCapacity(futures.size()));
            for(int i = 0; i < futures.size(); i++)
                values.add(null);

        }
    }


    CollectionFuture()
    {
    }
}
