// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sprite.java

package org.graphstream.ui.spriteManager;

import java.util.*;
import org.graphstream.graph.Element;
import org.graphstream.graph.Graph;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Values;

// Referenced classes of package org.graphstream.ui.spriteManager:
//            SpriteManager

public class Sprite
    implements Element
{

    protected Sprite()
    {
    }

    protected Sprite(String id, SpriteManager manager)
    {
        this(id, manager, null);
    }

    protected Sprite(String id, SpriteManager manager, Values position)
    {
        init(id, manager, position);
    }

    protected void init(String id, SpriteManager manager, Values position)
    {
        this.id = id;
        completeId = String.format("ui.sprite.%s", new Object[] {
            id
        });
        this.manager = manager;
        if(!manager.graph.hasAttribute(completeId))
        {
            if(position != null)
            {
                manager.graph.addAttribute(completeId, new Object[] {
                    position
                });
                this.position = position;
            } else
            {
                this.position = new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
                    0.0D, 0.0D, 0.0D
                });
                manager.graph.addAttribute(completeId, new Object[] {
                    this.position
                });
            }
        } else
        if(position != null)
        {
            manager.graph.setAttribute(completeId, new Object[] {
                position
            });
            this.position = position;
        } else
        {
            this.position = SpriteManager.getPositionValue(manager.graph.getAttribute(completeId));
        }
    }

    protected void removed()
    {
        manager.graph.removeAttribute(completeId);
        String start = String.format("%s.", new Object[] {
            completeId
        });
        if(attached())
            detach();
        ArrayList keys = new ArrayList();
        Iterator i$ = manager.graph.getAttributeKeySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String key = (String)i$.next();
            if(key.startsWith(start))
                keys.add(key);
        } while(true);
        String key;
        for(i$ = keys.iterator(); i$.hasNext(); manager.graph.removeAttribute(key))
            key = (String)i$.next();

    }

    public Element getAttachment()
    {
        return attachment;
    }

    public boolean attached()
    {
        return attachment != null;
    }

    public double getX()
    {
        if(position.values.size() > 0)
            return ((Double)position.values.get(0)).doubleValue();
        else
            return 0.0D;
    }

    public double getY()
    {
        if(position.values.size() > 1)
            return ((Double)position.values.get(1)).doubleValue();
        else
            return 0.0D;
    }

    public double getZ()
    {
        if(position.values.size() > 2)
            return ((Double)position.values.get(2)).doubleValue();
        else
            return 0.0D;
    }

    public org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units getUnits()
    {
        return position.units;
    }

    public void attachToNode(String id)
    {
        if(attachment != null)
            detach();
        attachment = manager.graph.getNode(id);
        if(attachment != null)
            attachment.addAttribute(completeId, new Object[0]);
    }

    public void attachToEdge(String id)
    {
        if(attachment != null)
            detach();
        attachment = manager.graph.getEdge(id);
        if(attachment != null)
            attachment.addAttribute(completeId, new Object[0]);
    }

    public void detach()
    {
        if(attachment != null)
        {
            attachment.removeAttribute(completeId);
            attachment = null;
        }
    }

    public void setPosition(double percent)
    {
        setPosition(position.units, percent, 0.0D, 0.0D);
    }

    public void setPosition(double x, double y, double z)
    {
        setPosition(position.units, x, y, z);
    }

    public void setPosition(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units, double x, double y, double z)
    {
        boolean changed = false;
        if(position.get(0) != x)
        {
            changed = true;
            position.setValue(0, x);
        }
        if(position.get(1) != y)
        {
            changed = true;
            position.setValue(1, y);
        }
        if(position.get(2) != z)
        {
            changed = true;
            position.setValue(2, z);
        }
        if(position.units != units)
        {
            changed = true;
            position.setUnits(units);
        }
        if(changed)
            manager.graph.setAttribute(completeId, new Object[] {
                new Values(position)
            });
    }

    protected void setPosition(Values values)
    {
        if(values != null)
        {
            int n = values.values.size();
            if(n > 2)
                setPosition(values.units, values.get(0), values.get(1), values.get(2));
            else
            if(n > 0)
                setPosition(values.get(0));
        }
    }

    public String getId()
    {
        return id;
    }

    public CharSequence getLabel(String key)
    {
        return manager.graph.getLabel(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public Object getAttribute(String key)
    {
        return manager.graph.getAttribute(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public Object getAttribute(String key, Class clazz)
    {
        return manager.graph.getAttribute(String.format("%s.%s", new Object[] {
            completeId, key
        }), clazz);
    }

    public int getAttributeCount()
    {
        String start = String.format("%s.", new Object[] {
            completeId
        });
        int count = 0;
        Iterator i$ = manager.graph.getAttributeKeySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String key = (String)i$.next();
            if(key.startsWith(start))
                count++;
        } while(true);
        return count;
    }

    public Iterator getAttributeKeyIterator()
    {
        throw new RuntimeException("not implemented");
    }

    public Iterable getEachAttributeKey()
    {
        return getAttributeKeySet();
    }

    public Collection getAttributeKeySet()
    {
        throw new RuntimeException("not implemented");
    }

    public Map getAttributeMap()
    {
        throw new RuntimeException("not implemented");
    }

    public transient Object getFirstAttributeOf(String keys[])
    {
        String completeKeys[] = new String[keys.length];
        int i = 0;
        String arr$[] = keys;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String key = arr$[i$];
            completeKeys[i] = String.format("%s.%s", new Object[] {
                completeId, key
            });
            i++;
        }

        return manager.graph.getFirstAttributeOf(completeKeys);
    }

    public transient Object getFirstAttributeOf(Class clazz, String keys[])
    {
        String completeKeys[] = new String[keys.length];
        int i = 0;
        String arr$[] = keys;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String key = arr$[i$];
            completeKeys[i] = String.format("%s.%s", new Object[] {
                completeId, key
            });
            i++;
        }

        return manager.graph.getFirstAttributeOf(clazz, completeKeys);
    }

    public Object[] getArray(String key)
    {
        return manager.graph.getArray(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public HashMap getHash(String key)
    {
        return manager.graph.getHash(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public double getNumber(String key)
    {
        return manager.graph.getNumber(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public ArrayList getVector(String key)
    {
        return manager.graph.getVector(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public boolean hasAttribute(String key)
    {
        return manager.graph.hasAttribute(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public boolean hasArray(String key)
    {
        return manager.graph.hasArray(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public boolean hasAttribute(String key, Class clazz)
    {
        return manager.graph.hasAttribute(String.format("%s.%s", new Object[] {
            completeId, key
        }), clazz);
    }

    public boolean hasHash(String key)
    {
        return manager.graph.hasHash(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public boolean hasLabel(String key)
    {
        return manager.graph.hasLabel(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public boolean hasNumber(String key)
    {
        return manager.graph.hasNumber(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public boolean hasVector(String key)
    {
        return manager.graph.hasVector(String.format("%s.%s", new Object[] {
            completeId, key
        }));
    }

    public transient void addAttribute(String attribute, Object values[])
    {
        manager.graph.addAttribute(String.format("%s.%s", new Object[] {
            completeId, attribute
        }), values);
    }

    public void addAttributes(Map attributes)
    {
        String key;
        for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); manager.graph.addAttribute(String.format("%s.%s", new Object[] {
    completeId, key
}), new Object[] {
    attributes.get(key)
}))
            key = (String)i$.next();

    }

    public transient void setAttribute(String attribute, Object values[])
    {
        manager.graph.setAttribute(String.format("%s.%s", new Object[] {
            completeId, attribute
        }), values);
    }

    public transient void changeAttribute(String attribute, Object values[])
    {
        manager.graph.changeAttribute(String.format("%s.%s", new Object[] {
            completeId, attribute
        }), values);
    }

    public void clearAttributes()
    {
        String start = String.format("%s.", new Object[] {
            completeId
        });
        ArrayList keys = new ArrayList();
        Iterator i$ = manager.graph.getAttributeKeySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String key = (String)i$.next();
            if(key.startsWith(start))
                keys.add(key);
        } while(true);
        String key;
        for(i$ = keys.iterator(); i$.hasNext(); manager.graph.removeAttribute(key))
            key = (String)i$.next();

    }

    public void removeAttribute(String attribute)
    {
        manager.graph.removeAttribute(String.format("%s.%s", new Object[] {
            completeId, attribute
        }));
    }

    public int getIndex()
    {
        return 0;
    }

    protected String id;
    protected String completeId;
    protected SpriteManager manager;
    protected Values position;
    protected Element attachment;
}
