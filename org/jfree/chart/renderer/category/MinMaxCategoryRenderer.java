// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MinMaxCategoryRenderer.java

package org.jfree.chart.renderer.category;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import javax.swing.Icon;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.chart.renderer.category:
//            AbstractCategoryItemRenderer, CategoryItemRendererState

public class MinMaxCategoryRenderer extends AbstractCategoryItemRenderer
{

    public MinMaxCategoryRenderer()
    {
        plotLines = false;
        groupPaint = Color.black;
        groupStroke = new BasicStroke(1.0F);
        minIcon = getIcon(new java.awt.geom.Arc2D.Double(-4D, -4D, 8D, 8D, 0.0D, 360D, 0), ((Paint) (null)), Color.black);
        maxIcon = getIcon(new java.awt.geom.Arc2D.Double(-4D, -4D, 8D, 8D, 0.0D, 360D, 0), ((Paint) (null)), Color.black);
        objectIcon = getIcon(new java.awt.geom.Line2D.Double(-4D, 0.0D, 4D, 0.0D), false, true);
        lastCategory = -1;
    }

    public boolean isDrawLines()
    {
        return plotLines;
    }

    public void setDrawLines(boolean draw)
    {
        if(plotLines != draw)
        {
            plotLines = draw;
            fireChangeEvent();
        }
    }

    public Paint getGroupPaint()
    {
        return groupPaint;
    }

    public void setGroupPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            groupPaint = paint;
            fireChangeEvent();
            return;
        }
    }

    public Stroke getGroupStroke()
    {
        return groupStroke;
    }

    public void setGroupStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            groupStroke = stroke;
            fireChangeEvent();
            return;
        }
    }

    public Icon getObjectIcon()
    {
        return objectIcon;
    }

    public void setObjectIcon(Icon icon)
    {
        if(icon == null)
        {
            throw new IllegalArgumentException("Null 'icon' argument.");
        } else
        {
            objectIcon = icon;
            fireChangeEvent();
            return;
        }
    }

    public Icon getMaxIcon()
    {
        return maxIcon;
    }

    public void setMaxIcon(Icon icon)
    {
        if(icon == null)
        {
            throw new IllegalArgumentException("Null 'icon' argument.");
        } else
        {
            maxIcon = icon;
            fireChangeEvent();
            return;
        }
    }

    public Icon getMinIcon()
    {
        return minIcon;
    }

    public void setMinIcon(Icon icon)
    {
        if(icon == null)
        {
            throw new IllegalArgumentException("Null 'icon' argument.");
        } else
        {
            minIcon = icon;
            fireChangeEvent();
            return;
        }
    }

    public void drawItem(Graphics2D g2, CategoryItemRendererState state, Rectangle2D dataArea, CategoryPlot plot, CategoryAxis domainAxis, ValueAxis rangeAxis, CategoryDataset dataset, 
            int row, int column, int pass)
    {
        Number value = dataset.getValue(row, column);
        if(value != null)
        {
            double x1 = domainAxis.getCategoryMiddle(column, getColumnCount(), dataArea, plot.getDomainAxisEdge());
            double y1 = rangeAxis.valueToJava2D(value.doubleValue(), dataArea, plot.getRangeAxisEdge());
            g2.setPaint(getItemPaint(row, column));
            g2.setStroke(getItemStroke(row, column));
            Shape shape = null;
            shape = new java.awt.geom.Rectangle2D.Double(x1 - 4D, y1 - 4D, 8D, 8D);
            PlotOrientation orient = plot.getOrientation();
            if(orient == PlotOrientation.VERTICAL)
                objectIcon.paintIcon(null, g2, (int)x1, (int)y1);
            else
                objectIcon.paintIcon(null, g2, (int)y1, (int)x1);
            if(lastCategory == column)
            {
                if(min > value.doubleValue())
                    min = value.doubleValue();
                if(max < value.doubleValue())
                    max = value.doubleValue();
                if(dataset.getRowCount() - 1 == row)
                {
                    g2.setPaint(groupPaint);
                    g2.setStroke(groupStroke);
                    double minY = rangeAxis.valueToJava2D(min, dataArea, plot.getRangeAxisEdge());
                    double maxY = rangeAxis.valueToJava2D(max, dataArea, plot.getRangeAxisEdge());
                    if(orient == PlotOrientation.VERTICAL)
                    {
                        g2.draw(new java.awt.geom.Line2D.Double(x1, minY, x1, maxY));
                        minIcon.paintIcon(null, g2, (int)x1, (int)minY);
                        maxIcon.paintIcon(null, g2, (int)x1, (int)maxY);
                    } else
                    {
                        g2.draw(new java.awt.geom.Line2D.Double(minY, x1, maxY, x1));
                        minIcon.paintIcon(null, g2, (int)minY, (int)x1);
                        maxIcon.paintIcon(null, g2, (int)maxY, (int)x1);
                    }
                }
            } else
            {
                lastCategory = column;
                min = value.doubleValue();
                max = value.doubleValue();
            }
            if(plotLines && column != 0)
            {
                Number previousValue = dataset.getValue(row, column - 1);
                if(previousValue != null)
                {
                    double previous = previousValue.doubleValue();
                    double x0 = domainAxis.getCategoryMiddle(column - 1, getColumnCount(), dataArea, plot.getDomainAxisEdge());
                    double y0 = rangeAxis.valueToJava2D(previous, dataArea, plot.getRangeAxisEdge());
                    g2.setPaint(getItemPaint(row, column));
                    g2.setStroke(getItemStroke(row, column));
                    Line2D line;
                    if(orient == PlotOrientation.VERTICAL)
                        line = new java.awt.geom.Line2D.Double(x0, y0, x1, y1);
                    else
                        line = new java.awt.geom.Line2D.Double(y0, x0, y1, x1);
                    g2.draw(line);
                }
            }
            org.jfree.chart.entity.EntityCollection entities = state.getEntityCollection();
            if(entities != null && shape != null)
                addItemEntity(entities, dataset, row, column, shape);
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof MinMaxCategoryRenderer))
            return false;
        MinMaxCategoryRenderer that = (MinMaxCategoryRenderer)obj;
        if(plotLines != that.plotLines)
            return false;
        if(!PaintUtilities.equal(groupPaint, that.groupPaint))
            return false;
        if(!groupStroke.equals(that.groupStroke))
            return false;
        else
            return super.equals(obj);
    }

    private Icon getIcon(Shape shape, final Paint fillPaint, final Paint outlinePaint)
    {
        final int width = shape.getBounds().width;
        final int height = shape.getBounds().height;
        final GeneralPath path = new GeneralPath(shape);
        return new Icon() {

            public void paintIcon(Component c, Graphics g, int x, int y)
            {
                Graphics2D g2 = (Graphics2D)g;
                path.transform(AffineTransform.getTranslateInstance(x, y));
                if(fillPaint != null)
                {
                    g2.setPaint(fillPaint);
                    g2.fill(path);
                }
                if(outlinePaint != null)
                {
                    g2.setPaint(outlinePaint);
                    g2.draw(path);
                }
                path.transform(AffineTransform.getTranslateInstance(-x, -y));
            }

            public int getIconWidth()
            {
                return width;
            }

            public int getIconHeight()
            {
                return height;
            }

        }
;
    }

    private Icon getIcon(Shape shape, final boolean fill, final boolean outline)
    {
        final int width = shape.getBounds().width;
        final int height = shape.getBounds().height;
        final GeneralPath path = new GeneralPath(shape);
        return new Icon() {

            public void paintIcon(Component c, Graphics g, int x, int y)
            {
                Graphics2D g2 = (Graphics2D)g;
                path.transform(AffineTransform.getTranslateInstance(x, y));
                if(fill)
                    g2.fill(path);
                if(outline)
                    g2.draw(path);
                path.transform(AffineTransform.getTranslateInstance(-x, -y));
            }

            public int getIconWidth()
            {
                return width;
            }

            public int getIconHeight()
            {
                return height;
            }

        }
;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeStroke(groupStroke, stream);
        SerialUtilities.writePaint(groupPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        groupStroke = SerialUtilities.readStroke(stream);
        groupPaint = SerialUtilities.readPaint(stream);
        minIcon = getIcon(new java.awt.geom.Arc2D.Double(-4D, -4D, 8D, 8D, 0.0D, 360D, 0), ((Paint) (null)), Color.black);
        maxIcon = getIcon(new java.awt.geom.Arc2D.Double(-4D, -4D, 8D, 8D, 0.0D, 360D, 0), ((Paint) (null)), Color.black);
        objectIcon = getIcon(new java.awt.geom.Line2D.Double(-4D, 0.0D, 4D, 0.0D), false, true);
    }

    private static final long serialVersionUID = 0x28bd672449dbed4fL;
    private boolean plotLines;
    private transient Paint groupPaint;
    private transient Stroke groupStroke;
    private transient Icon minIcon;
    private transient Icon maxIcon;
    private transient Icon objectIcon;
    private int lastCategory;
    private double min;
    private double max;
}
