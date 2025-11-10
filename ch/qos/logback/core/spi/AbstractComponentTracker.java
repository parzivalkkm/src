// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractComponentTracker.java

package ch.qos.logback.core.spi;

import ch.qos.logback.core.CoreConstants;
import java.util.*;

// Referenced classes of package ch.qos.logback.core.spi:
//            ComponentTracker

public abstract class AbstractComponentTracker
    implements ComponentTracker
{
    private static interface RemovalPredicator
    {

        public abstract boolean isSlatedForRemoval(Entry entry, long l);
    }

    /* member class not found */
    class Entry {}


    public AbstractComponentTracker()
    {
        maxComponents = 0x7fffffff;
        timeout = 0x1b7740L;
        liveMap = new LinkedHashMap(32, 0.75F, true);
        lingerersMap = new LinkedHashMap(16, 0.75F, true);
        lastCheck = 0L;
        byExcedent = new RemovalPredicator() {

            public boolean isSlatedForRemoval(Entry entry, long timestamp)
            {
                return liveMap.size() > maxComponents;
            }

            final AbstractComponentTracker this$0;

            
            {
                this.this$0 = AbstractComponentTracker.this;
                super();
            }
        }
;
        byTimeout = new RemovalPredicator() {

            public boolean isSlatedForRemoval(Entry entry, long timestamp)
            {
                return isEntryStale(entry, timestamp);
            }

            final AbstractComponentTracker this$0;

            
            {
                this.this$0 = AbstractComponentTracker.this;
                super();
            }
        }
;
        byLingering = new RemovalPredicator() {

            public boolean isSlatedForRemoval(Entry entry, long timestamp)
            {
                return isEntryDoneLingering(entry, timestamp);
            }

            final AbstractComponentTracker this$0;

            
            {
                this.this$0 = AbstractComponentTracker.this;
                super();
            }
        }
;
    }

    protected abstract void processPriorToRemoval(Object obj);

    protected abstract Object buildComponent(String s);

    protected abstract boolean isComponentStale(Object obj);

    public int getComponentCount()
    {
        return liveMap.size() + lingerersMap.size();
    }

    private Entry getFromEitherMap(String key)
    {
        Entry entry = (Entry)liveMap.get(key);
        if(entry != null)
            return entry;
        else
            return (Entry)lingerersMap.get(key);
    }

    public synchronized Object find(String key)
    {
        Entry entry = getFromEitherMap(key);
        if(entry == null)
            return null;
        else
            return entry.component;
    }

    public synchronized Object getOrCreate(String key, long timestamp)
    {
        Entry entry = getFromEitherMap(key);
        if(entry == null)
        {
            Object c = buildComponent(key);
            entry = new Entry(key, c, timestamp);
            liveMap.put(key, entry);
        } else
        {
            entry.setTimestamp(timestamp);
        }
        return entry.component;
    }

    public void endOfLife(String key)
    {
        Entry entry = (Entry)liveMap.remove(key);
        if(entry == null)
        {
            return;
        } else
        {
            lingerersMap.put(key, entry);
            return;
        }
    }

    public synchronized void removeStaleComponents(long now)
    {
        if(isTooSoonForRemovalIteration(now))
        {
            return;
        } else
        {
            removeExcedentComponents();
            removeStaleComponentsFromMainMap(now);
            removeStaleComponentsFromLingerersMap(now);
            return;
        }
    }

    private void removeExcedentComponents()
    {
        genericStaleComponentRemover(liveMap, 0L, byExcedent);
    }

    private void removeStaleComponentsFromMainMap(long now)
    {
        genericStaleComponentRemover(liveMap, now, byTimeout);
    }

    private void removeStaleComponentsFromLingerersMap(long now)
    {
        genericStaleComponentRemover(lingerersMap, now, byLingering);
    }

    private void genericStaleComponentRemover(LinkedHashMap map, long now, RemovalPredicator removalPredicator)
    {
        Iterator iter = map.entrySet().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry mapEntry = (java.util.Map.Entry)iter.next();
            Entry entry = (Entry)mapEntry.getValue();
            if(!removalPredicator.isSlatedForRemoval(entry, now))
                break;
            iter.remove();
            Object c = entry.component;
            processPriorToRemoval(c);
        } while(true);
    }

    private boolean isTooSoonForRemovalIteration(long now)
    {
        if(lastCheck + 1000L > now)
        {
            return true;
        } else
        {
            lastCheck = now;
            return false;
        }
    }

    private boolean isEntryStale(Entry entry, long now)
    {
        Object c = entry.component;
        if(isComponentStale(c))
            return true;
        else
            return entry.timestamp + timeout < now;
    }

    private boolean isEntryDoneLingering(Entry entry, long now)
    {
        return entry.timestamp + 10000L < now;
    }

    public Set allKeys()
    {
        HashSet allKeys = new HashSet(liveMap.keySet());
        allKeys.addAll(lingerersMap.keySet());
        return allKeys;
    }

    public Collection allComponents()
    {
        List allComponents = new ArrayList();
        Entry e;
        for(Iterator iterator = liveMap.values().iterator(); iterator.hasNext(); allComponents.add(e.component))
            e = (Entry)iterator.next();

        Entry e;
        for(Iterator iterator1 = lingerersMap.values().iterator(); iterator1.hasNext(); allComponents.add(e.component))
            e = (Entry)iterator1.next();

        return allComponents;
    }

    public long getTimeout()
    {
        return timeout;
    }

    public void setTimeout(long timeout)
    {
        this.timeout = timeout;
    }

    public int getMaxComponents()
    {
        return maxComponents;
    }

    public void setMaxComponents(int maxComponents)
    {
        this.maxComponents = maxComponents;
    }

    private static final boolean ACCESS_ORDERED = true;
    public static final long LINGERING_TIMEOUT = 10000L;
    public static final long WAIT_BETWEEN_SUCCESSIVE_REMOVAL_ITERATIONS = 1000L;
    protected int maxComponents;
    protected long timeout;
    LinkedHashMap liveMap;
    LinkedHashMap lingerersMap;
    long lastCheck;
    private RemovalPredicator byExcedent;
    private RemovalPredicator byTimeout;
    private RemovalPredicator byLingering;
}
