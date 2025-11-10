// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocatedItems.java

package org.jf.dexlib2.builder;

import com.google.common.collect.ImmutableList;
import java.util.*;

// Referenced classes of package org.jf.dexlib2.builder:
//            ItemWithLocation, MethodLocation

public abstract class LocatedItems
{

    public LocatedItems()
    {
        items = null;
    }

    private List getItems()
    {
        if(items == null)
            return ImmutableList.of();
        else
            return items;
    }

    public Set getModifiableItems(final MethodLocation newItemsLocation)
    {
        return new AbstractSet() {

            public Iterator iterator()
            {
                final Iterator it = getItems().iterator();
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return it.hasNext();
                    }

                    public ItemWithLocation next()
                    {
                        currentItem = (ItemWithLocation)it.next();
                        return currentItem;
                    }

                    public void remove()
                    {
                        if(currentItem != null)
                            currentItem.setLocation(null);
                        it.remove();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    private ItemWithLocation currentItem;
                    final Iterator val$it;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        it = iterator1;
                        super();
                        currentItem = null;
                    }
                }
;
            }

            public int size()
            {
                return getItems().size();
            }

            public boolean add(ItemWithLocation item)
            {
                if(item.isPlaced())
                {
                    throw new IllegalArgumentException(getAddLocatedItemError());
                } else
                {
                    item.setLocation(newItemsLocation);
                    addItem(item);
                    return true;
                }
            }

            public volatile boolean add(Object obj)
            {
                return add((ItemWithLocation)obj);
            }

            final MethodLocation val$newItemsLocation;
            final LocatedItems this$0;

            
            {
                this.this$0 = LocatedItems.this;
                newItemsLocation = methodlocation;
                super();
            }
        }
;
    }

    private void addItem(ItemWithLocation item)
    {
        if(items == null)
            items = new ArrayList(1);
        items.add(item);
    }

    protected abstract String getAddLocatedItemError();

    public void mergeItemsIntoNext(MethodLocation nextLocation, LocatedItems otherLocatedItems)
    {
        if(otherLocatedItems == this)
            return;
        if(items != null)
        {
            ItemWithLocation item;
            for(Iterator iterator = items.iterator(); iterator.hasNext(); item.setLocation(nextLocation))
                item = (ItemWithLocation)iterator.next();

            List mergedItems = items;
            mergedItems.addAll(otherLocatedItems.getItems());
            otherLocatedItems.items = mergedItems;
            items = null;
        }
    }

    private List items;


}
