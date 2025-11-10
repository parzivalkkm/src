// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerialUtilities.java

package org.jfree.io;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.util.HashMap;
import java.util.Map;

public class SerialUtilities
{

    private SerialUtilities()
    {
    }

    public static boolean isSerializable(Class c)
    {
        return (java.io.Serializable.class).isAssignableFrom(c);
    }

    public static Paint readPaint(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        Paint result = null;
        boolean isNull = stream.readBoolean();
        if(!isNull)
        {
            Class c = (Class)stream.readObject();
            if(isSerializable(c))
                result = (Paint)stream.readObject();
            else
            if(c.equals(java.awt.GradientPaint.class))
            {
                float x1 = stream.readFloat();
                float y1 = stream.readFloat();
                Color c1 = (Color)stream.readObject();
                float x2 = stream.readFloat();
                float y2 = stream.readFloat();
                Color c2 = (Color)stream.readObject();
                boolean isCyclic = stream.readBoolean();
                result = new GradientPaint(x1, y1, c1, x2, y2, c2, isCyclic);
            }
        }
        return result;
    }

    public static void writePaint(Paint paint, ObjectOutputStream stream)
        throws IOException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        if(paint != null)
        {
            stream.writeBoolean(false);
            stream.writeObject(paint.getClass());
            if(paint instanceof Serializable)
                stream.writeObject(paint);
            else
            if(paint instanceof GradientPaint)
            {
                GradientPaint gp = (GradientPaint)paint;
                stream.writeFloat((float)gp.getPoint1().getX());
                stream.writeFloat((float)gp.getPoint1().getY());
                stream.writeObject(gp.getColor1());
                stream.writeFloat((float)gp.getPoint2().getX());
                stream.writeFloat((float)gp.getPoint2().getY());
                stream.writeObject(gp.getColor2());
                stream.writeBoolean(gp.isCyclic());
            }
        } else
        {
            stream.writeBoolean(true);
        }
    }

    public static Stroke readStroke(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        Stroke result = null;
        boolean isNull = stream.readBoolean();
        if(!isNull)
        {
            Class c = (Class)stream.readObject();
            if(c.equals(java.awt.BasicStroke.class))
            {
                float width = stream.readFloat();
                int cap = stream.readInt();
                int join = stream.readInt();
                float miterLimit = stream.readFloat();
                float dash[] = (float[])(float[])stream.readObject();
                float dashPhase = stream.readFloat();
                result = new BasicStroke(width, cap, join, miterLimit, dash, dashPhase);
            } else
            {
                result = (Stroke)stream.readObject();
            }
        }
        return result;
    }

    public static void writeStroke(Stroke stroke, ObjectOutputStream stream)
        throws IOException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        if(stroke != null)
        {
            stream.writeBoolean(false);
            if(stroke instanceof BasicStroke)
            {
                BasicStroke s = (BasicStroke)stroke;
                stream.writeObject(java.awt.BasicStroke.class);
                stream.writeFloat(s.getLineWidth());
                stream.writeInt(s.getEndCap());
                stream.writeInt(s.getLineJoin());
                stream.writeFloat(s.getMiterLimit());
                stream.writeObject(s.getDashArray());
                stream.writeFloat(s.getDashPhase());
            } else
            {
                stream.writeObject(stroke.getClass());
                stream.writeObject(stroke);
            }
        } else
        {
            stream.writeBoolean(true);
        }
    }

    public static Composite readComposite(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        Composite result = null;
        boolean isNull = stream.readBoolean();
        if(!isNull)
        {
            Class c = (Class)stream.readObject();
            if(isSerializable(c))
                result = (Composite)stream.readObject();
            else
            if(c.equals(java.awt.AlphaComposite.class))
            {
                int rule = stream.readInt();
                float alpha = stream.readFloat();
                result = AlphaComposite.getInstance(rule, alpha);
            }
        }
        return result;
    }

    public static void writeComposite(Composite composite, ObjectOutputStream stream)
        throws IOException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        if(composite != null)
        {
            stream.writeBoolean(false);
            stream.writeObject(composite.getClass());
            if(composite instanceof Serializable)
                stream.writeObject(composite);
            else
            if(composite instanceof AlphaComposite)
            {
                AlphaComposite ac = (AlphaComposite)composite;
                stream.writeInt(ac.getRule());
                stream.writeFloat(ac.getAlpha());
            }
        } else
        {
            stream.writeBoolean(true);
        }
    }

    public static Shape readShape(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        Shape result = null;
        boolean isNull = stream.readBoolean();
        if(!isNull)
        {
            Class c = (Class)stream.readObject();
            if(c.equals(java.awt.geom.Line2D.class))
            {
                double x1 = stream.readDouble();
                double y1 = stream.readDouble();
                double x2 = stream.readDouble();
                double y2 = stream.readDouble();
                result = new java.awt.geom.Line2D.Double(x1, y1, x2, y2);
            } else
            if(c.equals(java.awt.geom.Rectangle2D.class))
            {
                double x = stream.readDouble();
                double y = stream.readDouble();
                double w = stream.readDouble();
                double h = stream.readDouble();
                result = new java.awt.geom.Rectangle2D.Double(x, y, w, h);
            } else
            if(c.equals(java.awt.geom.Ellipse2D.class))
            {
                double x = stream.readDouble();
                double y = stream.readDouble();
                double w = stream.readDouble();
                double h = stream.readDouble();
                result = new java.awt.geom.Ellipse2D.Double(x, y, w, h);
            } else
            if(c.equals(java.awt.geom.Arc2D.class))
            {
                double x = stream.readDouble();
                double y = stream.readDouble();
                double w = stream.readDouble();
                double h = stream.readDouble();
                double as = stream.readDouble();
                double ae = stream.readDouble();
                int at = stream.readInt();
                result = new java.awt.geom.Arc2D.Double(x, y, w, h, as, ae, at);
            } else
            if(c.equals(java.awt.geom.GeneralPath.class))
            {
                GeneralPath gp = new GeneralPath();
                float args[] = new float[6];
                for(boolean hasNext = stream.readBoolean(); !hasNext; hasNext = stream.readBoolean())
                {
                    int type = stream.readInt();
                    for(int i = 0; i < 6; i++)
                        args[i] = stream.readFloat();

                    switch(type)
                    {
                    case 0: // '\0'
                        gp.moveTo(args[0], args[1]);
                        break;

                    case 1: // '\001'
                        gp.lineTo(args[0], args[1]);
                        break;

                    case 3: // '\003'
                        gp.curveTo(args[0], args[1], args[2], args[3], args[4], args[5]);
                        break;

                    case 2: // '\002'
                        gp.quadTo(args[0], args[1], args[2], args[3]);
                        break;

                    case 4: // '\004'
                        gp.closePath();
                        break;

                    default:
                        throw new RuntimeException("JFreeChart - No path exists");
                    }
                    gp.setWindingRule(stream.readInt());
                }

                result = gp;
            } else
            {
                result = (Shape)stream.readObject();
            }
        }
        return result;
    }

    public static void writeShape(Shape shape, ObjectOutputStream stream)
        throws IOException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        if(shape != null)
        {
            stream.writeBoolean(false);
            if(shape instanceof Line2D)
            {
                Line2D line = (Line2D)shape;
                stream.writeObject(java.awt.geom.Line2D.class);
                stream.writeDouble(line.getX1());
                stream.writeDouble(line.getY1());
                stream.writeDouble(line.getX2());
                stream.writeDouble(line.getY2());
            } else
            if(shape instanceof Rectangle2D)
            {
                Rectangle2D rectangle = (Rectangle2D)shape;
                stream.writeObject(java.awt.geom.Rectangle2D.class);
                stream.writeDouble(rectangle.getX());
                stream.writeDouble(rectangle.getY());
                stream.writeDouble(rectangle.getWidth());
                stream.writeDouble(rectangle.getHeight());
            } else
            if(shape instanceof Ellipse2D)
            {
                Ellipse2D ellipse = (Ellipse2D)shape;
                stream.writeObject(java.awt.geom.Ellipse2D.class);
                stream.writeDouble(ellipse.getX());
                stream.writeDouble(ellipse.getY());
                stream.writeDouble(ellipse.getWidth());
                stream.writeDouble(ellipse.getHeight());
            } else
            if(shape instanceof Arc2D)
            {
                Arc2D arc = (Arc2D)shape;
                stream.writeObject(java.awt.geom.Arc2D.class);
                stream.writeDouble(arc.getX());
                stream.writeDouble(arc.getY());
                stream.writeDouble(arc.getWidth());
                stream.writeDouble(arc.getHeight());
                stream.writeDouble(arc.getAngleStart());
                stream.writeDouble(arc.getAngleExtent());
                stream.writeInt(arc.getArcType());
            } else
            if(shape instanceof GeneralPath)
            {
                stream.writeObject(java.awt.geom.GeneralPath.class);
                PathIterator pi = shape.getPathIterator(null);
                float args[] = new float[6];
                stream.writeBoolean(pi.isDone());
                for(; !pi.isDone(); stream.writeBoolean(pi.isDone()))
                {
                    int type = pi.currentSegment(args);
                    stream.writeInt(type);
                    for(int i = 0; i < 6; i++)
                        stream.writeFloat(args[i]);

                    stream.writeInt(pi.getWindingRule());
                    pi.next();
                }

            } else
            {
                stream.writeObject(shape.getClass());
                stream.writeObject(shape);
            }
        } else
        {
            stream.writeBoolean(true);
        }
    }

    public static Point2D readPoint2D(ObjectInputStream stream)
        throws IOException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        Point2D result = null;
        boolean isNull = stream.readBoolean();
        if(!isNull)
        {
            double x = stream.readDouble();
            double y = stream.readDouble();
            result = new java.awt.geom.Point2D.Double(x, y);
        }
        return result;
    }

    public static void writePoint2D(Point2D p, ObjectOutputStream stream)
        throws IOException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        if(p != null)
        {
            stream.writeBoolean(false);
            stream.writeDouble(p.getX());
            stream.writeDouble(p.getY());
        } else
        {
            stream.writeBoolean(true);
        }
    }

    public static AttributedString readAttributedString(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        AttributedString result = null;
        boolean isNull = stream.readBoolean();
        if(!isNull)
        {
            String plainStr = (String)stream.readObject();
            result = new AttributedString(plainStr);
            char c = stream.readChar();
            int start = 0;
            for(; c != '\uFFFF'; c = stream.readChar())
            {
                int limit = stream.readInt();
                Map atts = (Map)stream.readObject();
                result.addAttributes(atts, start, limit);
                start = limit;
            }

        }
        return result;
    }

    public static void writeAttributedString(AttributedString as, ObjectOutputStream stream)
        throws IOException
    {
        if(stream == null)
            throw new IllegalArgumentException("Null 'stream' argument.");
        if(as != null)
        {
            stream.writeBoolean(false);
            AttributedCharacterIterator aci = as.getIterator();
            StringBuffer plainStr = new StringBuffer();
            char current;
            for(current = aci.first(); current != '\uFFFF'; current = aci.next())
                plainStr = plainStr.append(current);

            stream.writeObject(plainStr.toString());
            current = aci.first();
            int begin = aci.getBeginIndex();
            int limit;
            for(; current != '\uFFFF'; current = aci.setIndex(limit))
            {
                stream.writeChar(current);
                limit = aci.getRunLimit();
                stream.writeInt(limit - begin);
                Map atts = new HashMap(aci.getAttributes());
                stream.writeObject(atts);
            }

            stream.writeChar(65535);
        } else
        {
            stream.writeBoolean(true);
        }
    }
}
