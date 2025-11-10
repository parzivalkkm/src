// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberAxis.java

package org.jfree.chart.axis;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.font.LineMetrics;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import org.jfree.chart.event.AxisChangeEvent;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.ValueAxisPlot;
import org.jfree.data.Range;
import org.jfree.data.RangeType;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.RectangleInsets;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.axis:
//            ValueAxis, AxisState, TickUnits, NumberTickUnit, 
//            NumberTick, TickUnit, TickUnitSource, TickType, 
//            MarkerAxisBand

public class NumberAxis extends ValueAxis
    implements Cloneable, Serializable
{

    public NumberAxis()
    {
        this(null);
    }

    public NumberAxis(String label)
    {
        super(label, createStandardTickUnits());
        rangeType = RangeType.FULL;
        autoRangeIncludesZero = true;
        autoRangeStickyZero = true;
        tickUnit = DEFAULT_TICK_UNIT;
        numberFormatOverride = null;
        markerBand = null;
    }

    public RangeType getRangeType()
    {
        return rangeType;
    }

    public void setRangeType(RangeType rangeType)
    {
        if(rangeType == null)
        {
            throw new IllegalArgumentException("Null 'rangeType' argument.");
        } else
        {
            this.rangeType = rangeType;
            notifyListeners(new AxisChangeEvent(this));
            return;
        }
    }

    public boolean getAutoRangeIncludesZero()
    {
        return autoRangeIncludesZero;
    }

    public void setAutoRangeIncludesZero(boolean flag)
    {
        if(autoRangeIncludesZero != flag)
        {
            autoRangeIncludesZero = flag;
            if(isAutoRange())
                autoAdjustRange();
            notifyListeners(new AxisChangeEvent(this));
        }
    }

    public boolean getAutoRangeStickyZero()
    {
        return autoRangeStickyZero;
    }

    public void setAutoRangeStickyZero(boolean flag)
    {
        if(autoRangeStickyZero != flag)
        {
            autoRangeStickyZero = flag;
            if(isAutoRange())
                autoAdjustRange();
            notifyListeners(new AxisChangeEvent(this));
        }
    }

    public NumberTickUnit getTickUnit()
    {
        return tickUnit;
    }

    public void setTickUnit(NumberTickUnit unit)
    {
        setTickUnit(unit, true, true);
    }

    public void setTickUnit(NumberTickUnit unit, boolean notify, boolean turnOffAutoSelect)
    {
        if(unit == null)
            throw new IllegalArgumentException("Null 'unit' argument.");
        tickUnit = unit;
        if(turnOffAutoSelect)
            setAutoTickUnitSelection(false, false);
        if(notify)
            notifyListeners(new AxisChangeEvent(this));
    }

    public NumberFormat getNumberFormatOverride()
    {
        return numberFormatOverride;
    }

    public void setNumberFormatOverride(NumberFormat formatter)
    {
        numberFormatOverride = formatter;
        notifyListeners(new AxisChangeEvent(this));
    }

    public MarkerAxisBand getMarkerBand()
    {
        return markerBand;
    }

    public void setMarkerBand(MarkerAxisBand band)
    {
        markerBand = band;
        notifyListeners(new AxisChangeEvent(this));
    }

    public void configure()
    {
        if(isAutoRange())
            autoAdjustRange();
    }

    protected void autoAdjustRange()
    {
        org.jfree.chart.plot.Plot plot = getPlot();
        if(plot == null)
            return;
        if(plot instanceof ValueAxisPlot)
        {
            ValueAxisPlot vap = (ValueAxisPlot)plot;
            Range r = vap.getDataRange(this);
            if(r == null)
                r = getDefaultAutoRange();
            double upper = r.getUpperBound();
            double lower = r.getLowerBound();
            if(rangeType == RangeType.POSITIVE)
            {
                lower = Math.max(0.0D, lower);
                upper = Math.max(0.0D, upper);
            } else
            if(rangeType == RangeType.NEGATIVE)
            {
                lower = Math.min(0.0D, lower);
                upper = Math.min(0.0D, upper);
            }
            if(getAutoRangeIncludesZero())
            {
                lower = Math.min(lower, 0.0D);
                upper = Math.max(upper, 0.0D);
            }
            double range = upper - lower;
            double fixedAutoRange = getFixedAutoRange();
            if(fixedAutoRange > 0.0D)
            {
                lower = upper - fixedAutoRange;
            } else
            {
                double minRange = getAutoRangeMinimumSize();
                if(range < minRange)
                {
                    double expand = (minRange - range) / 2D;
                    upper += expand;
                    lower -= expand;
                    if(lower == upper)
                    {
                        double adjust = Math.abs(lower) / 10D;
                        lower -= adjust;
                        upper += adjust;
                    }
                    if(rangeType == RangeType.POSITIVE)
                    {
                        if(lower < 0.0D)
                        {
                            upper -= lower;
                            lower = 0.0D;
                        }
                    } else
                    if(rangeType == RangeType.NEGATIVE && upper > 0.0D)
                    {
                        lower -= upper;
                        upper = 0.0D;
                    }
                }
                if(getAutoRangeStickyZero())
                {
                    if(upper <= 0.0D)
                        upper = Math.min(0.0D, upper + getUpperMargin() * range);
                    else
                        upper += getUpperMargin() * range;
                    if(lower >= 0.0D)
                        lower = Math.max(0.0D, lower - getLowerMargin() * range);
                    else
                        lower -= getLowerMargin() * range;
                } else
                {
                    upper += getUpperMargin() * range;
                    lower -= getLowerMargin() * range;
                }
            }
            setRange(new Range(lower, upper), false, false);
        }
    }

    public double valueToJava2D(double value, Rectangle2D area, RectangleEdge edge)
    {
        Range range = getRange();
        double axisMin = range.getLowerBound();
        double axisMax = range.getUpperBound();
        double min = 0.0D;
        double max = 0.0D;
        if(RectangleEdge.isTopOrBottom(edge))
        {
            min = area.getX();
            max = area.getMaxX();
        } else
        if(RectangleEdge.isLeftOrRight(edge))
        {
            max = area.getMinY();
            min = area.getMaxY();
        }
        if(isInverted())
            return max - ((value - axisMin) / (axisMax - axisMin)) * (max - min);
        else
            return min + ((value - axisMin) / (axisMax - axisMin)) * (max - min);
    }

    public double java2DToValue(double java2DValue, Rectangle2D area, RectangleEdge edge)
    {
        Range range = getRange();
        double axisMin = range.getLowerBound();
        double axisMax = range.getUpperBound();
        double min = 0.0D;
        double max = 0.0D;
        if(RectangleEdge.isTopOrBottom(edge))
        {
            min = area.getX();
            max = area.getMaxX();
        } else
        if(RectangleEdge.isLeftOrRight(edge))
        {
            min = area.getMaxY();
            max = area.getY();
        }
        if(isInverted())
            return axisMax - ((java2DValue - min) / (max - min)) * (axisMax - axisMin);
        else
            return axisMin + ((java2DValue - min) / (max - min)) * (axisMax - axisMin);
    }

    protected double calculateLowestVisibleTickValue()
    {
        double unit = getTickUnit().getSize();
        double index = Math.ceil(getRange().getLowerBound() / unit);
        return index * unit;
    }

    protected double calculateHighestVisibleTickValue()
    {
        double unit = getTickUnit().getSize();
        double index = Math.floor(getRange().getUpperBound() / unit);
        return index * unit;
    }

    protected int calculateVisibleTickCount()
    {
        double unit = getTickUnit().getSize();
        Range range = getRange();
        return (int)((Math.floor(range.getUpperBound() / unit) - Math.ceil(range.getLowerBound() / unit)) + 1.0D);
    }

    public AxisState draw(Graphics2D g2, double cursor, Rectangle2D plotArea, Rectangle2D dataArea, RectangleEdge edge, PlotRenderingInfo plotState)
    {
        AxisState state = null;
        if(!isVisible())
        {
            state = new AxisState(cursor);
            java.util.List ticks = refreshTicks(g2, state, dataArea, edge);
            state.setTicks(ticks);
            return state;
        } else
        {
            state = drawTickMarksAndLabels(g2, cursor, plotArea, dataArea, edge);
            state = drawLabel(getLabel(), g2, plotArea, dataArea, edge, state);
            createAndAddEntity(cursor, state, dataArea, edge, plotState);
            return state;
        }
    }

    public static TickUnitSource createStandardTickUnits()
    {
        TickUnits units = new TickUnits();
        DecimalFormat df000 = new DecimalFormat("0.0000000000");
        DecimalFormat df00 = new DecimalFormat("0.000000000");
        DecimalFormat df0 = new DecimalFormat("0.00000000");
        DecimalFormat df1 = new DecimalFormat("0.0000000");
        DecimalFormat df2 = new DecimalFormat("0.000000");
        DecimalFormat df3 = new DecimalFormat("0.00000");
        DecimalFormat df4 = new DecimalFormat("0.0000");
        DecimalFormat df5 = new DecimalFormat("0.000");
        DecimalFormat df6 = new DecimalFormat("0.00");
        DecimalFormat df7 = new DecimalFormat("0.0");
        DecimalFormat df8 = new DecimalFormat("#,##0");
        DecimalFormat df9 = new DecimalFormat("#,###,##0");
        DecimalFormat df10 = new DecimalFormat("#,###,###,##0");
        units.add(new NumberTickUnit(1.0000000000000001E-009D, df00, 2));
        units.add(new NumberTickUnit(1E-008D, df0, 2));
        units.add(new NumberTickUnit(9.9999999999999995E-008D, df1, 2));
        units.add(new NumberTickUnit(9.9999999999999995E-007D, df2, 2));
        units.add(new NumberTickUnit(1.0000000000000001E-005D, df3, 2));
        units.add(new NumberTickUnit(0.0001D, df4, 2));
        units.add(new NumberTickUnit(0.001D, df5, 2));
        units.add(new NumberTickUnit(0.01D, df6, 2));
        units.add(new NumberTickUnit(0.10000000000000001D, df7, 2));
        units.add(new NumberTickUnit(1.0D, df8, 2));
        units.add(new NumberTickUnit(10D, df8, 2));
        units.add(new NumberTickUnit(100D, df8, 2));
        units.add(new NumberTickUnit(1000D, df8, 2));
        units.add(new NumberTickUnit(10000D, df8, 2));
        units.add(new NumberTickUnit(100000D, df8, 2));
        units.add(new NumberTickUnit(1000000D, df9, 2));
        units.add(new NumberTickUnit(10000000D, df9, 2));
        units.add(new NumberTickUnit(100000000D, df9, 2));
        units.add(new NumberTickUnit(1000000000D, df10, 2));
        units.add(new NumberTickUnit(10000000000D, df10, 2));
        units.add(new NumberTickUnit(100000000000D, df10, 2));
        units.add(new NumberTickUnit(2.5000000000000001E-009D, df000, 5));
        units.add(new NumberTickUnit(2.4999999999999999E-008D, df00, 5));
        units.add(new NumberTickUnit(2.4999999999999999E-007D, df0, 5));
        units.add(new NumberTickUnit(2.5000000000000002E-006D, df1, 5));
        units.add(new NumberTickUnit(2.5000000000000001E-005D, df2, 5));
        units.add(new NumberTickUnit(0.00025000000000000001D, df3, 5));
        units.add(new NumberTickUnit(0.0025000000000000001D, df4, 5));
        units.add(new NumberTickUnit(0.025000000000000001D, df5, 5));
        units.add(new NumberTickUnit(0.25D, df6, 5));
        units.add(new NumberTickUnit(2.5D, df7, 5));
        units.add(new NumberTickUnit(25D, df8, 5));
        units.add(new NumberTickUnit(250D, df8, 5));
        units.add(new NumberTickUnit(2500D, df8, 5));
        units.add(new NumberTickUnit(25000D, df8, 5));
        units.add(new NumberTickUnit(250000D, df8, 5));
        units.add(new NumberTickUnit(2500000D, df9, 5));
        units.add(new NumberTickUnit(25000000D, df9, 5));
        units.add(new NumberTickUnit(250000000D, df9, 5));
        units.add(new NumberTickUnit(2500000000D, df10, 5));
        units.add(new NumberTickUnit(25000000000D, df10, 5));
        units.add(new NumberTickUnit(250000000000D, df10, 5));
        units.add(new NumberTickUnit(5.0000000000000001E-009D, df00, 5));
        units.add(new NumberTickUnit(4.9999999999999998E-008D, df0, 5));
        units.add(new NumberTickUnit(4.9999999999999998E-007D, df1, 5));
        units.add(new NumberTickUnit(5.0000000000000004E-006D, df2, 5));
        units.add(new NumberTickUnit(5.0000000000000002E-005D, df3, 5));
        units.add(new NumberTickUnit(0.00050000000000000001D, df4, 5));
        units.add(new NumberTickUnit(0.0050000000000000001D, df5, 5));
        units.add(new NumberTickUnit(0.050000000000000003D, df6, 5));
        units.add(new NumberTickUnit(0.5D, df7, 5));
        units.add(new NumberTickUnit(5D, df8, 5));
        units.add(new NumberTickUnit(50D, df8, 5));
        units.add(new NumberTickUnit(500D, df8, 5));
        units.add(new NumberTickUnit(5000D, df8, 5));
        units.add(new NumberTickUnit(50000D, df8, 5));
        units.add(new NumberTickUnit(500000D, df8, 5));
        units.add(new NumberTickUnit(5000000D, df9, 5));
        units.add(new NumberTickUnit(50000000D, df9, 5));
        units.add(new NumberTickUnit(500000000D, df9, 5));
        units.add(new NumberTickUnit(5000000000D, df10, 5));
        units.add(new NumberTickUnit(50000000000D, df10, 5));
        units.add(new NumberTickUnit(500000000000D, df10, 5));
        return units;
    }

    public static TickUnitSource createIntegerTickUnits()
    {
        TickUnits units = new TickUnits();
        DecimalFormat df0 = new DecimalFormat("0");
        DecimalFormat df1 = new DecimalFormat("#,##0");
        units.add(new NumberTickUnit(1.0D, df0, 2));
        units.add(new NumberTickUnit(2D, df0, 2));
        units.add(new NumberTickUnit(5D, df0, 5));
        units.add(new NumberTickUnit(10D, df0, 2));
        units.add(new NumberTickUnit(20D, df0, 2));
        units.add(new NumberTickUnit(50D, df0, 5));
        units.add(new NumberTickUnit(100D, df0, 2));
        units.add(new NumberTickUnit(200D, df0, 2));
        units.add(new NumberTickUnit(500D, df0, 5));
        units.add(new NumberTickUnit(1000D, df1, 2));
        units.add(new NumberTickUnit(2000D, df1, 2));
        units.add(new NumberTickUnit(5000D, df1, 5));
        units.add(new NumberTickUnit(10000D, df1, 2));
        units.add(new NumberTickUnit(20000D, df1, 2));
        units.add(new NumberTickUnit(50000D, df1, 5));
        units.add(new NumberTickUnit(100000D, df1, 2));
        units.add(new NumberTickUnit(200000D, df1, 2));
        units.add(new NumberTickUnit(500000D, df1, 5));
        units.add(new NumberTickUnit(1000000D, df1, 2));
        units.add(new NumberTickUnit(2000000D, df1, 2));
        units.add(new NumberTickUnit(5000000D, df1, 5));
        units.add(new NumberTickUnit(10000000D, df1, 2));
        units.add(new NumberTickUnit(20000000D, df1, 2));
        units.add(new NumberTickUnit(50000000D, df1, 5));
        units.add(new NumberTickUnit(100000000D, df1, 2));
        units.add(new NumberTickUnit(200000000D, df1, 2));
        units.add(new NumberTickUnit(500000000D, df1, 5));
        units.add(new NumberTickUnit(1000000000D, df1, 2));
        units.add(new NumberTickUnit(2000000000D, df1, 2));
        units.add(new NumberTickUnit(5000000000D, df1, 5));
        units.add(new NumberTickUnit(10000000000D, df1, 2));
        return units;
    }

    public static TickUnitSource createStandardTickUnits(Locale locale)
    {
        TickUnits units = new TickUnits();
        NumberFormat numberFormat = NumberFormat.getNumberInstance(locale);
        units.add(new NumberTickUnit(9.9999999999999995E-008D, numberFormat, 2));
        units.add(new NumberTickUnit(9.9999999999999995E-007D, numberFormat, 2));
        units.add(new NumberTickUnit(1.0000000000000001E-005D, numberFormat, 2));
        units.add(new NumberTickUnit(0.0001D, numberFormat, 2));
        units.add(new NumberTickUnit(0.001D, numberFormat, 2));
        units.add(new NumberTickUnit(0.01D, numberFormat, 2));
        units.add(new NumberTickUnit(0.10000000000000001D, numberFormat, 2));
        units.add(new NumberTickUnit(1.0D, numberFormat, 2));
        units.add(new NumberTickUnit(10D, numberFormat, 2));
        units.add(new NumberTickUnit(100D, numberFormat, 2));
        units.add(new NumberTickUnit(1000D, numberFormat, 2));
        units.add(new NumberTickUnit(10000D, numberFormat, 2));
        units.add(new NumberTickUnit(100000D, numberFormat, 2));
        units.add(new NumberTickUnit(1000000D, numberFormat, 2));
        units.add(new NumberTickUnit(10000000D, numberFormat, 2));
        units.add(new NumberTickUnit(100000000D, numberFormat, 2));
        units.add(new NumberTickUnit(1000000000D, numberFormat, 2));
        units.add(new NumberTickUnit(10000000000D, numberFormat, 2));
        units.add(new NumberTickUnit(2.4999999999999999E-007D, numberFormat, 5));
        units.add(new NumberTickUnit(2.5000000000000002E-006D, numberFormat, 5));
        units.add(new NumberTickUnit(2.5000000000000001E-005D, numberFormat, 5));
        units.add(new NumberTickUnit(0.00025000000000000001D, numberFormat, 5));
        units.add(new NumberTickUnit(0.0025000000000000001D, numberFormat, 5));
        units.add(new NumberTickUnit(0.025000000000000001D, numberFormat, 5));
        units.add(new NumberTickUnit(0.25D, numberFormat, 5));
        units.add(new NumberTickUnit(2.5D, numberFormat, 5));
        units.add(new NumberTickUnit(25D, numberFormat, 5));
        units.add(new NumberTickUnit(250D, numberFormat, 5));
        units.add(new NumberTickUnit(2500D, numberFormat, 5));
        units.add(new NumberTickUnit(25000D, numberFormat, 5));
        units.add(new NumberTickUnit(250000D, numberFormat, 5));
        units.add(new NumberTickUnit(2500000D, numberFormat, 5));
        units.add(new NumberTickUnit(25000000D, numberFormat, 5));
        units.add(new NumberTickUnit(250000000D, numberFormat, 5));
        units.add(new NumberTickUnit(2500000000D, numberFormat, 5));
        units.add(new NumberTickUnit(25000000000D, numberFormat, 5));
        units.add(new NumberTickUnit(4.9999999999999998E-007D, numberFormat, 5));
        units.add(new NumberTickUnit(5.0000000000000004E-006D, numberFormat, 5));
        units.add(new NumberTickUnit(5.0000000000000002E-005D, numberFormat, 5));
        units.add(new NumberTickUnit(0.00050000000000000001D, numberFormat, 5));
        units.add(new NumberTickUnit(0.0050000000000000001D, numberFormat, 5));
        units.add(new NumberTickUnit(0.050000000000000003D, numberFormat, 5));
        units.add(new NumberTickUnit(0.5D, numberFormat, 5));
        units.add(new NumberTickUnit(5D, numberFormat, 5));
        units.add(new NumberTickUnit(50D, numberFormat, 5));
        units.add(new NumberTickUnit(500D, numberFormat, 5));
        units.add(new NumberTickUnit(5000D, numberFormat, 5));
        units.add(new NumberTickUnit(50000D, numberFormat, 5));
        units.add(new NumberTickUnit(500000D, numberFormat, 5));
        units.add(new NumberTickUnit(5000000D, numberFormat, 5));
        units.add(new NumberTickUnit(50000000D, numberFormat, 5));
        units.add(new NumberTickUnit(500000000D, numberFormat, 5));
        units.add(new NumberTickUnit(5000000000D, numberFormat, 5));
        units.add(new NumberTickUnit(50000000000D, numberFormat, 5));
        return units;
    }

    public static TickUnitSource createIntegerTickUnits(Locale locale)
    {
        TickUnits units = new TickUnits();
        NumberFormat numberFormat = NumberFormat.getNumberInstance(locale);
        units.add(new NumberTickUnit(1.0D, numberFormat, 2));
        units.add(new NumberTickUnit(2D, numberFormat, 2));
        units.add(new NumberTickUnit(5D, numberFormat, 5));
        units.add(new NumberTickUnit(10D, numberFormat, 2));
        units.add(new NumberTickUnit(20D, numberFormat, 2));
        units.add(new NumberTickUnit(50D, numberFormat, 5));
        units.add(new NumberTickUnit(100D, numberFormat, 2));
        units.add(new NumberTickUnit(200D, numberFormat, 2));
        units.add(new NumberTickUnit(500D, numberFormat, 5));
        units.add(new NumberTickUnit(1000D, numberFormat, 2));
        units.add(new NumberTickUnit(2000D, numberFormat, 2));
        units.add(new NumberTickUnit(5000D, numberFormat, 5));
        units.add(new NumberTickUnit(10000D, numberFormat, 2));
        units.add(new NumberTickUnit(20000D, numberFormat, 2));
        units.add(new NumberTickUnit(50000D, numberFormat, 5));
        units.add(new NumberTickUnit(100000D, numberFormat, 2));
        units.add(new NumberTickUnit(200000D, numberFormat, 2));
        units.add(new NumberTickUnit(500000D, numberFormat, 5));
        units.add(new NumberTickUnit(1000000D, numberFormat, 2));
        units.add(new NumberTickUnit(2000000D, numberFormat, 2));
        units.add(new NumberTickUnit(5000000D, numberFormat, 5));
        units.add(new NumberTickUnit(10000000D, numberFormat, 2));
        units.add(new NumberTickUnit(20000000D, numberFormat, 2));
        units.add(new NumberTickUnit(50000000D, numberFormat, 5));
        units.add(new NumberTickUnit(100000000D, numberFormat, 2));
        units.add(new NumberTickUnit(200000000D, numberFormat, 2));
        units.add(new NumberTickUnit(500000000D, numberFormat, 5));
        units.add(new NumberTickUnit(1000000000D, numberFormat, 2));
        units.add(new NumberTickUnit(2000000000D, numberFormat, 2));
        units.add(new NumberTickUnit(5000000000D, numberFormat, 5));
        units.add(new NumberTickUnit(10000000000D, numberFormat, 2));
        return units;
    }

    protected double estimateMaximumTickLabelHeight(Graphics2D g2)
    {
        RectangleInsets tickLabelInsets = getTickLabelInsets();
        double result = tickLabelInsets.getTop() + tickLabelInsets.getBottom();
        Font tickLabelFont = getTickLabelFont();
        java.awt.font.FontRenderContext frc = g2.getFontRenderContext();
        result += tickLabelFont.getLineMetrics("123", frc).getHeight();
        return result;
    }

    protected double estimateMaximumTickLabelWidth(Graphics2D g2, TickUnit unit)
    {
        RectangleInsets tickLabelInsets = getTickLabelInsets();
        double result = tickLabelInsets.getLeft() + tickLabelInsets.getRight();
        if(isVerticalTickLabels())
        {
            java.awt.font.FontRenderContext frc = g2.getFontRenderContext();
            LineMetrics lm = getTickLabelFont().getLineMetrics("0", frc);
            result += lm.getHeight();
        } else
        {
            FontMetrics fm = g2.getFontMetrics(getTickLabelFont());
            Range range = getRange();
            double lower = range.getLowerBound();
            double upper = range.getUpperBound();
            String lowerStr = "";
            String upperStr = "";
            NumberFormat formatter = getNumberFormatOverride();
            if(formatter != null)
            {
                lowerStr = formatter.format(lower);
                upperStr = formatter.format(upper);
            } else
            {
                lowerStr = unit.valueToString(lower);
                upperStr = unit.valueToString(upper);
            }
            double w1 = fm.stringWidth(lowerStr);
            double w2 = fm.stringWidth(upperStr);
            result += Math.max(w1, w2);
        }
        return result;
    }

    protected void selectAutoTickUnit(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        if(RectangleEdge.isTopOrBottom(edge))
            selectHorizontalAutoTickUnit(g2, dataArea, edge);
        else
        if(RectangleEdge.isLeftOrRight(edge))
            selectVerticalAutoTickUnit(g2, dataArea, edge);
    }

    protected void selectHorizontalAutoTickUnit(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        double tickLabelWidth = estimateMaximumTickLabelWidth(g2, getTickUnit());
        TickUnitSource tickUnits = getStandardTickUnits();
        TickUnit unit1 = tickUnits.getCeilingTickUnit(getTickUnit());
        double unit1Width = lengthToJava2D(unit1.getSize(), dataArea, edge);
        double guess = (tickLabelWidth / unit1Width) * unit1.getSize();
        NumberTickUnit unit2 = (NumberTickUnit)tickUnits.getCeilingTickUnit(guess);
        double unit2Width = lengthToJava2D(unit2.getSize(), dataArea, edge);
        tickLabelWidth = estimateMaximumTickLabelWidth(g2, unit2);
        if(tickLabelWidth > unit2Width)
            unit2 = (NumberTickUnit)tickUnits.getLargerTickUnit(unit2);
        setTickUnit(unit2, false, false);
    }

    protected void selectVerticalAutoTickUnit(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        double tickLabelHeight = estimateMaximumTickLabelHeight(g2);
        TickUnitSource tickUnits = getStandardTickUnits();
        TickUnit unit1 = tickUnits.getCeilingTickUnit(getTickUnit());
        double unitHeight = lengthToJava2D(unit1.getSize(), dataArea, edge);
        double guess = (tickLabelHeight / unitHeight) * unit1.getSize();
        NumberTickUnit unit2 = (NumberTickUnit)tickUnits.getCeilingTickUnit(guess);
        double unit2Height = lengthToJava2D(unit2.getSize(), dataArea, edge);
        tickLabelHeight = estimateMaximumTickLabelHeight(g2);
        if(tickLabelHeight > unit2Height)
            unit2 = (NumberTickUnit)tickUnits.getLargerTickUnit(unit2);
        setTickUnit(unit2, false, false);
    }

    public java.util.List refreshTicks(Graphics2D g2, AxisState state, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List result = new ArrayList();
        if(RectangleEdge.isTopOrBottom(edge))
            result = refreshTicksHorizontal(g2, dataArea, edge);
        else
        if(RectangleEdge.isLeftOrRight(edge))
            result = refreshTicksVertical(g2, dataArea, edge);
        return result;
    }

    protected java.util.List refreshTicksHorizontal(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List result = new ArrayList();
        Font tickLabelFont = getTickLabelFont();
        g2.setFont(tickLabelFont);
        if(isAutoTickUnitSelection())
            selectAutoTickUnit(g2, dataArea, edge);
        TickUnit tu = getTickUnit();
        double size = tu.getSize();
        int count = calculateVisibleTickCount();
        double lowestTickValue = calculateLowestVisibleTickValue();
        if(count <= 500)
        {
            int minorTickSpaces = getMinorTickCount();
            if(minorTickSpaces <= 0)
                minorTickSpaces = tu.getMinorTickCount();
            for(int minorTick = 1; minorTick < minorTickSpaces; minorTick++)
            {
                double minorTickValue = lowestTickValue - (size * (double)minorTick) / (double)minorTickSpaces;
                if(getRange().contains(minorTickValue))
                    result.add(new NumberTick(TickType.MINOR, minorTickValue, "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
            }

            for(int i = 0; i < count; i++)
            {
                double currentTickValue = lowestTickValue + (double)i * size;
                NumberFormat formatter = getNumberFormatOverride();
                String tickLabel;
                if(formatter != null)
                    tickLabel = formatter.format(currentTickValue);
                else
                    tickLabel = getTickUnit().valueToString(currentTickValue);
                TextAnchor anchor = null;
                TextAnchor rotationAnchor = null;
                double angle = 0.0D;
                if(isVerticalTickLabels())
                {
                    anchor = TextAnchor.CENTER_RIGHT;
                    rotationAnchor = TextAnchor.CENTER_RIGHT;
                    if(edge == RectangleEdge.TOP)
                        angle = 1.5707963267948966D;
                    else
                        angle = -1.5707963267948966D;
                } else
                if(edge == RectangleEdge.TOP)
                {
                    anchor = TextAnchor.BOTTOM_CENTER;
                    rotationAnchor = TextAnchor.BOTTOM_CENTER;
                } else
                {
                    anchor = TextAnchor.TOP_CENTER;
                    rotationAnchor = TextAnchor.TOP_CENTER;
                }
                Tick tick = new NumberTick(new Double(currentTickValue), tickLabel, anchor, rotationAnchor, angle);
                result.add(tick);
                double nextTickValue = lowestTickValue + (double)(i + 1) * size;
                for(int minorTick = 1; minorTick < minorTickSpaces; minorTick++)
                {
                    double minorTickValue = currentTickValue + ((nextTickValue - currentTickValue) * (double)minorTick) / (double)minorTickSpaces;
                    if(getRange().contains(minorTickValue))
                        result.add(new NumberTick(TickType.MINOR, minorTickValue, "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
                }

            }

        }
        return result;
    }

    protected java.util.List refreshTicksVertical(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List result = new ArrayList();
        result.clear();
        Font tickLabelFont = getTickLabelFont();
        g2.setFont(tickLabelFont);
        if(isAutoTickUnitSelection())
            selectAutoTickUnit(g2, dataArea, edge);
        TickUnit tu = getTickUnit();
        double size = tu.getSize();
        int count = calculateVisibleTickCount();
        double lowestTickValue = calculateLowestVisibleTickValue();
        if(count <= 500)
        {
            int minorTickSpaces = getMinorTickCount();
            if(minorTickSpaces <= 0)
                minorTickSpaces = tu.getMinorTickCount();
            for(int minorTick = 1; minorTick < minorTickSpaces; minorTick++)
            {
                double minorTickValue = lowestTickValue - (size * (double)minorTick) / (double)minorTickSpaces;
                if(getRange().contains(minorTickValue))
                    result.add(new NumberTick(TickType.MINOR, minorTickValue, "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
            }

            for(int i = 0; i < count; i++)
            {
                double currentTickValue = lowestTickValue + (double)i * size;
                NumberFormat formatter = getNumberFormatOverride();
                String tickLabel;
                if(formatter != null)
                    tickLabel = formatter.format(currentTickValue);
                else
                    tickLabel = getTickUnit().valueToString(currentTickValue);
                TextAnchor anchor = null;
                TextAnchor rotationAnchor = null;
                double angle = 0.0D;
                if(isVerticalTickLabels())
                {
                    if(edge == RectangleEdge.LEFT)
                    {
                        anchor = TextAnchor.BOTTOM_CENTER;
                        rotationAnchor = TextAnchor.BOTTOM_CENTER;
                        angle = -1.5707963267948966D;
                    } else
                    {
                        anchor = TextAnchor.BOTTOM_CENTER;
                        rotationAnchor = TextAnchor.BOTTOM_CENTER;
                        angle = 1.5707963267948966D;
                    }
                } else
                if(edge == RectangleEdge.LEFT)
                {
                    anchor = TextAnchor.CENTER_RIGHT;
                    rotationAnchor = TextAnchor.CENTER_RIGHT;
                } else
                {
                    anchor = TextAnchor.CENTER_LEFT;
                    rotationAnchor = TextAnchor.CENTER_LEFT;
                }
                Tick tick = new NumberTick(new Double(currentTickValue), tickLabel, anchor, rotationAnchor, angle);
                result.add(tick);
                double nextTickValue = lowestTickValue + (double)(i + 1) * size;
                for(int minorTick = 1; minorTick < minorTickSpaces; minorTick++)
                {
                    double minorTickValue = currentTickValue + ((nextTickValue - currentTickValue) * (double)minorTick) / (double)minorTickSpaces;
                    if(getRange().contains(minorTickValue))
                        result.add(new NumberTick(TickType.MINOR, minorTickValue, "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
                }

            }

        }
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        NumberAxis clone = (NumberAxis)super.clone();
        if(numberFormatOverride != null)
            clone.numberFormatOverride = (NumberFormat)numberFormatOverride.clone();
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof NumberAxis))
            return false;
        NumberAxis that = (NumberAxis)obj;
        if(autoRangeIncludesZero != that.autoRangeIncludesZero)
            return false;
        if(autoRangeStickyZero != that.autoRangeStickyZero)
            return false;
        if(!ObjectUtilities.equal(tickUnit, that.tickUnit))
            return false;
        if(!ObjectUtilities.equal(numberFormatOverride, that.numberFormatOverride))
            return false;
        if(!rangeType.equals(that.rangeType))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        if(getLabel() != null)
            return getLabel().hashCode();
        else
            return 0;
    }

    private static final long serialVersionUID = 0x26f0ad470a2344bdL;
    public static final boolean DEFAULT_AUTO_RANGE_INCLUDES_ZERO = true;
    public static final boolean DEFAULT_AUTO_RANGE_STICKY_ZERO = true;
    public static final NumberTickUnit DEFAULT_TICK_UNIT = new NumberTickUnit(1.0D, new DecimalFormat("0"));
    public static final boolean DEFAULT_VERTICAL_TICK_LABELS = false;
    private RangeType rangeType;
    private boolean autoRangeIncludesZero;
    private boolean autoRangeStickyZero;
    private NumberTickUnit tickUnit;
    private NumberFormat numberFormatOverride;
    private MarkerAxisBand markerBand;

}
