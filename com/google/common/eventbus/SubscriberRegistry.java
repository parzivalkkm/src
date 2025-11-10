// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubscriberRegistry.java

package com.google.common.eventbus;

import com.google.common.base.*;
import com.google.common.cache.*;
import com.google.common.collect.*;
import com.google.common.reflect.TypeToken;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

// Referenced classes of package com.google.common.eventbus:
//            EventBus, Subscribe, Subscriber

final class SubscriberRegistry
{
    private static final class MethodIdentifier
    {

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                name, parameterTypes
            });
        }

        public boolean equals(Object o)
        {
            if(o instanceof MethodIdentifier)
            {
                MethodIdentifier ident = (MethodIdentifier)o;
                return name.equals(ident.name) && parameterTypes.equals(ident.parameterTypes);
            } else
            {
                return false;
            }
        }

        private final String name;
        private final List parameterTypes;

        MethodIdentifier(Method method)
        {
            name = method.getName();
            parameterTypes = Arrays.asList(method.getParameterTypes());
        }
    }


    SubscriberRegistry(EventBus bus)
    {
        this.bus = (EventBus)Preconditions.checkNotNull(bus);
    }

    void register(Object listener)
    {
        Multimap listenerMethods = findAllSubscribers(listener);
        Collection eventMethodsInListener;
        CopyOnWriteArraySet eventSubscribers;
        for(Iterator iterator = listenerMethods.asMap().entrySet().iterator(); iterator.hasNext(); eventSubscribers.addAll(eventMethodsInListener))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Class eventType = (Class)entry.getKey();
            eventMethodsInListener = (Collection)entry.getValue();
            eventSubscribers = (CopyOnWriteArraySet)subscribers.get(eventType);
            if(eventSubscribers == null)
            {
                CopyOnWriteArraySet newSet = new CopyOnWriteArraySet();
                eventSubscribers = (CopyOnWriteArraySet)MoreObjects.firstNonNull(subscribers.putIfAbsent(eventType, newSet), newSet);
            }
        }

    }

    void unregister(Object listener)
    {
        Multimap listenerMethods = findAllSubscribers(listener);
        for(Iterator iterator = listenerMethods.asMap().entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Class eventType = (Class)entry.getKey();
            Collection listenerMethodsForType = (Collection)entry.getValue();
            CopyOnWriteArraySet currentSubscribers = (CopyOnWriteArraySet)subscribers.get(eventType);
            if(currentSubscribers == null || !currentSubscribers.removeAll(listenerMethodsForType))
                throw new IllegalArgumentException((new StringBuilder()).append("missing event subscriber for an annotated method. Is ").append(listener).append(" registered?").toString());
        }

    }

    Set getSubscribersForTesting(Class eventType)
    {
        return (Set)MoreObjects.firstNonNull(subscribers.get(eventType), ImmutableSet.of());
    }

    Iterator getSubscribers(Object event)
    {
        ImmutableSet eventTypes = flattenHierarchy(event.getClass());
        List subscriberIterators = Lists.newArrayListWithCapacity(eventTypes.size());
        com.google.common.collect.UnmodifiableIterator unmodifiableiterator = eventTypes.iterator();
        do
        {
            if(!unmodifiableiterator.hasNext())
                break;
            Class eventType = (Class)unmodifiableiterator.next();
            CopyOnWriteArraySet eventSubscribers = (CopyOnWriteArraySet)subscribers.get(eventType);
            if(eventSubscribers != null)
                subscriberIterators.add(eventSubscribers.iterator());
        } while(true);
        return Iterators.concat(subscriberIterators.iterator());
    }

    private Multimap findAllSubscribers(Object listener)
    {
        Multimap methodsInListener = HashMultimap.create();
        Class clazz = listener.getClass();
        Method method;
        Class eventType;
        for(com.google.common.collect.UnmodifiableIterator unmodifiableiterator = getAnnotatedMethods(clazz).iterator(); unmodifiableiterator.hasNext(); methodsInListener.put(eventType, Subscriber.create(bus, listener, method)))
        {
            method = (Method)unmodifiableiterator.next();
            Class parameterTypes[] = method.getParameterTypes();
            eventType = parameterTypes[0];
        }

        return methodsInListener;
    }

    private static ImmutableList getAnnotatedMethods(Class clazz)
    {
        return (ImmutableList)subscriberMethodsCache.getUnchecked(clazz);
    }

    private static ImmutableList getAnnotatedMethodsNotCached(Class clazz)
    {
        Set supertypes = TypeToken.of(clazz).getTypes().rawTypes();
        Map identifiers = Maps.newHashMap();
        for(Iterator iterator = supertypes.iterator(); iterator.hasNext();)
        {
            Class supertype = (Class)iterator.next();
            Method amethod[] = supertype.getDeclaredMethods();
            int i = amethod.length;
            int j = 0;
            while(j < i) 
            {
                Method method = amethod[j];
                if(method.isAnnotationPresent(com/google/common/eventbus/Subscribe) && !method.isSynthetic())
                {
                    Class parameterTypes[] = method.getParameterTypes();
                    Preconditions.checkArgument(parameterTypes.length == 1, "Method %s has @Subscribe annotation but has %s parameters.Subscriber methods must have exactly 1 parameter.", method, parameterTypes.length);
                    MethodIdentifier ident = new MethodIdentifier(method);
                    if(!identifiers.containsKey(ident))
                        identifiers.put(ident, method);
                }
                j++;
            }
        }

        return ImmutableList.copyOf(identifiers.values());
    }

    static ImmutableSet flattenHierarchy(Class concreteClass)
    {
        try
        {
            return (ImmutableSet)flattenHierarchyCache.getUnchecked(concreteClass);
        }
        catch(UncheckedExecutionException e)
        {
            throw Throwables.propagate(e.getCause());
        }
    }

    private final ConcurrentMap subscribers = Maps.newConcurrentMap();
    private final EventBus bus;
    private static final LoadingCache subscriberMethodsCache = CacheBuilder.newBuilder().weakKeys().build(new CacheLoader() {

        public ImmutableList load(Class concreteClass)
            throws Exception
        {
            return SubscriberRegistry.getAnnotatedMethodsNotCached(concreteClass);
        }

        public volatile Object load(Object obj)
            throws Exception
        {
            return load((Class)obj);
        }

    }
);
    private static final LoadingCache flattenHierarchyCache = CacheBuilder.newBuilder().weakKeys().build(new CacheLoader() {

        public ImmutableSet load(Class concreteClass)
        {
            return ImmutableSet.copyOf(TypeToken.of(concreteClass).getTypes().rawTypes());
        }

        public volatile Object load(Object obj)
            throws Exception
        {
            return load((Class)obj);
        }

    }
);


}
