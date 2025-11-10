// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpriteManager.java

package org.graphstream.ui.spriteManager;

import java.io.PrintStream;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.graphstream.graph.Graph;
import org.graphstream.stream.AttributeSink;
import org.graphstream.ui.graphicGraph.stylesheet.*;

// Referenced classes of package org.graphstream.ui.spriteManager:
//            SpriteFactory, Sprite, InvalidSpriteIDException

public class SpriteManager
    implements Iterable, AttributeSink
{

    public SpriteManager(Graph graph)
        throws InvalidSpriteIDException
    {
        sprites = new HashMap();
        factory = new SpriteFactory();
        attributeLock = false;
        this.graph = graph;
        lookForExistingSprites();
        graph.addAttributeSink(this);
    }

    protected void lookForExistingSprites()
        throws InvalidSpriteIDException
    {
        if(graph.getAttributeCount() > 0)
        {
            Iterator i$ = graph.getAttributeKeySet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                String attr = (String)i$.next();
                if(attr.startsWith("ui.sprite."))
                {
                    String id = attr.substring(10);
                    if(id.indexOf('.') < 0)
                    {
                        addSprite(id);
                    } else
                    {
                        String sattr = id.substring(id.indexOf('.') + 1);
                        id = id.substring(0, id.indexOf('.'));
                        Sprite s = getSprite(id);
                        if(s == null)
                            s = addSprite(id);
                        s.addAttribute(sattr, new Object[] {
                            graph.getAttribute(attr)
                        });
                    }
                }
            } while(true);
        }
    }

    public int getSpriteCount()
    {
        return sprites.size();
    }

    public boolean hasSprite(String identifier)
    {
        return sprites.get(identifier) != null;
    }

    public Sprite getSprite(String identifier)
    {
        return (Sprite)sprites.get(identifier);
    }

    public Iterable sprites()
    {
        return sprites.values();
    }

    public Iterator spriteIterator()
    {
        return sprites.values().iterator();
    }

    public Iterator iterator()
    {
        return sprites.values().iterator();
    }

    public SpriteFactory getSpriteFactory()
    {
        return factory;
    }

    public void detach()
    {
        graph.removeAttributeSink(this);
        sprites.clear();
        graph = null;
    }

    public void setSpriteFactory(SpriteFactory factory)
    {
        this.factory = factory;
    }

    public void resetSpriteFactory()
    {
        factory = new SpriteFactory();
    }

    public Sprite addSprite(String identifier)
        throws InvalidSpriteIDException
    {
        return addSprite(identifier, (Values)null);
    }

    protected Sprite addSprite(String identifier, Values position)
        throws InvalidSpriteIDException
    {
        if(identifier.indexOf('.') >= 0)
            throw new InvalidSpriteIDException("Sprite identifiers cannot contain dots.");
        Sprite sprite = (Sprite)sprites.get(identifier);
        if(sprite == null)
        {
            attributeLock = true;
            sprite = factory.newSprite(identifier, this, position);
            sprites.put(identifier, sprite);
            attributeLock = false;
        } else
        if(position != null)
            sprite.setPosition(position);
        return sprite;
    }

    public Sprite addSprite(String identifier, Class spriteClass)
    {
        return addSprite(identifier, spriteClass, null);
    }

    public Sprite addSprite(String identifier, Class spriteClass, Values position)
    {
        try
        {
            Sprite sprite = (Sprite)spriteClass.newInstance();
            sprite.init(identifier, this, position);
            return sprite;
        }
        catch(Exception e)
        {
            logger.log(Level.WARNING, String.format("Error while trying to instantiate class %s.", new Object[] {
                spriteClass.getName()
            }), e);
        }
        return null;
    }

    public void removeSprite(String identifier)
    {
        Sprite sprite = (Sprite)sprites.get(identifier);
        if(sprite != null)
        {
            attributeLock = true;
            sprites.remove(identifier);
            sprite.removed();
            attributeLock = false;
        }
    }

    protected static Values getPositionValue(Object value)
    {
        if(value instanceof Object[])
        {
            Object values[] = (Object[])(Object[])value;
            if(values.length == 4)
            {
                if((values[0] instanceof Number) && (values[1] instanceof Number) && (values[2] instanceof Number) && (values[3] instanceof org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units))
                    return new Values((org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units)values[3], new double[] {
                        (double)((Number)values[0]).floatValue(), (double)((Number)values[1]).floatValue(), (double)((Number)values[2]).floatValue()
                    });
                logger.warning("Cannot parse values[4] for sprite position.");
            } else
            if(values.length == 3)
            {
                if((values[0] instanceof Number) && (values[1] instanceof Number) && (values[2] instanceof Number))
                    return new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
                        (double)((Number)values[0]).floatValue(), (double)((Number)values[1]).floatValue(), (double)((Number)values[2]).floatValue()
                    });
                logger.warning("Cannot parse values[3] for sprite position.");
            } else
            if(values.length == 1)
            {
                if(values[0] instanceof Number)
                    return new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
                        (double)((Number)values[0]).floatValue()
                    });
                logger.warning(String.format("Sprite position percent is not a number.", new Object[0]));
            } else
            {
                logger.warning(String.format("Cannot transform value '%s' (length=%d) into a position.", new Object[] {
                    Arrays.toString(values), Integer.valueOf(values.length)
                }));
            }
        } else
        {
            if(value instanceof Number)
                return new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
                    (double)((Number)value).floatValue()
                });
            if(value instanceof Value)
                return new Values((Value)value);
            if(value instanceof Values)
                return new Values((Values)value);
            System.err.printf("GraphicGraph : cannot place sprite with posiiton '%s' (instance of %s)%n", new Object[] {
                value, value.getClass().getName()
            });
        }
        return null;
    }

    public void graphAttributeAdded(String graphId, long time, String attribute, Object value)
    {
        if(attributeLock)
            return;
        if(attribute.startsWith("ui.sprite."))
        {
            String spriteId = attribute.substring(10);
            if(spriteId.indexOf('.') < 0 && getSprite(spriteId) == null)
            {
                Values position = null;
                if(value != null)
                    position = getPositionValue(value);
                try
                {
                    addSprite(spriteId, position);
                }
                catch(InvalidSpriteIDException e)
                {
                    e.printStackTrace();
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public void graphAttributeChanged(String graphId, long time, String attribute, Object oldValue, Object newValue)
    {
        if(attributeLock)
            return;
        if(attribute.startsWith("ui.sprite."))
        {
            String spriteId = attribute.substring(10);
            if(spriteId.indexOf('.') < 0)
            {
                Sprite s = getSprite(spriteId);
                if(s != null)
                {
                    if(newValue != null)
                    {
                        Values position = getPositionValue(newValue);
                        s.setPosition(position);
                    } else
                    {
                        logger.warning(String.format("%s changed but newValue == null ! (old=%s).", new Object[] {
                            spriteId, oldValue
                        }));
                    }
                } else
                {
                    throw new IllegalStateException("Sprite changed, but not added.");
                }
            }
        }
    }

    public void graphAttributeRemoved(String graphId, long time, String attribute)
    {
        if(attributeLock)
            return;
        if(attribute.startsWith("ui.sprite."))
        {
            String spriteId = attribute.substring(10);
            if(spriteId.indexOf('.') < 0 && getSprite(spriteId) != null)
                removeSprite(spriteId);
        }
    }

    public void edgeAttributeAdded(String s, long l, String s1, String s2, Object obj)
    {
    }

    public void edgeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void edgeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void nodeAttributeAdded(String s, long l, String s1, String s2, Object obj)
    {
    }

    public void nodeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/spriteManager/SpriteManager.getName());
    protected Graph graph;
    protected HashMap sprites;
    protected SpriteFactory factory;
    boolean attributeLock;

}
