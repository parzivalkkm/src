// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogarithmicAxis.java

package org.jfree.chart.axis;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import org.jfree.chart.plot.ValueAxisPlot;
import org.jfree.data.Range;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.TextAnchor;

// Referenced classes of package org.jfree.chart.axis:
//            NumberAxis, NumberTick, NumberTickUnit

public class LogarithmicAxis extends NumberAxis
{

    public LogarithmicAxis(String label)
    {
        super(label);
        allowNegativesFlag = false;
        strictValuesFlag = true;
        expTickLabelsFlag = false;
        log10TickLabelsFlag = false;
        autoRangeNextLogFlag = false;
        smallLogFlag = false;
        setupNumberFmtObj();
    }

    public void setAllowNegativesFlag(boolean flgVal)
    {
        allowNegativesFlag = flgVal;
    }

    public boolean getAllowNegativesFlag()
    {
        return allowNegativesFlag;
    }

    public void setStrictValuesFlag(boolean flgVal)
    {
        strictValuesFlag = flgVal;
    }

    public boolean getStrictValuesFlag()
    {
        return strictValuesFlag;
    }

    public void setExpTickLabelsFlag(boolean flgVal)
    {
        expTickLabelsFlag = flgVal;
        setupNumberFmtObj();
    }

    public boolean getExpTickLabelsFlag()
    {
        return expTickLabelsFlag;
    }

    public void setLog10TickLabelsFlag(boolean flag)
    {
        log10TickLabelsFlag = flag;
    }

    public boolean getLog10TickLabelsFlag()
    {
        return log10TickLabelsFlag;
    }

    public void setAutoRangeNextLogFlag(boolean flag)
    {
        autoRangeNextLogFlag = flag;
    }

    public boolean getAutoRangeNextLogFlag()
    {
        return autoRangeNextLogFlag;
    }

    public void setRange(Range range)
    {
        super.setRange(range);
        setupSmallLogFlag();
    }

    protected void setupSmallLogFlag()
    {
        double lowerVal = getRange().getLowerBound();
        smallLogFlag = !allowNegativesFlag && lowerVal < 10D && lowerVal > 0.0D;
    }

    protected void setupNumberFmtObj()
    {
        if(numberFormatterObj instanceof DecimalFormat)
            ((DecimalFormat)numberFormatterObj).applyPattern(expTickLabelsFlag ? "0E0" : "0.###");
    }

    protected double switchedLog10(double val)
    {
        return smallLogFlag ? Math.log(val) / LOG10_VALUE : adjustedLog10(val);
    }

    public double switchedPow10(double val)
    {
        return smallLogFlag ? Math.pow(10D, val) : adjustedPow10(val);
    }

    public double adjustedLog10(double val)
    {
        boolean negFlag = val < 0.0D;
        if(negFlag)
            val = -val;
        if(val < 10D)
            val += (10D - val) / 10D;
        double res = Math.log(val) / LOG10_VALUE;
        return negFlag ? -res : res;
    }

    public double adjustedPow10(double val)
    {
        boolean negFlag = val < 0.0D;
        if(negFlag)
            val = -val;
        double res;
        if(val < 1.0D)
            res = (Math.pow(10D, val + 1.0D) - 10D) / 9D;
        else
            res = Math.pow(10D, val);
        return negFlag ? -res : res;
    }

    protected double computeLogFloor(double lower)
    {
        double logFloor;
        if(allowNegativesFlag)
        {
            if(lower > 10D)
            {
                logFloor = Math.log(lower) / LOG10_VALUE;
                logFloor = Math.floor(logFloor);
                logFloor = Math.pow(10D, logFloor);
            } else
            if(lower < -10D)
            {
                logFloor = Math.log(-lower) / LOG10_VALUE;
                logFloor = Math.floor(-logFloor);
                logFloor = -Math.pow(10D, -logFloor);
            } else
            {
                logFloor = Math.floor(lower);
            }
        } else
        if(lower > 0.0D)
        {
            logFloor = Math.log(lower) / LOG10_VALUE;
            logFloor = Math.floor(logFloor);
            logFloor = Math.pow(10D, logFloor);
        } else
        {
            logFloor = Math.floor(lower);
        }
        return logFloor;
    }

    protected double computeLogCeil(double upper)
    {
        double logCeil;
        if(allowNegativesFlag)
        {
            if(upper > 10D)
            {
                logCeil = Math.log(upper) / LOG10_VALUE;
                logCeil = Math.ceil(logCeil);
                logCeil = Math.pow(10D, logCeil);
            } else
            if(upper < -10D)
            {
                logCeil = Math.log(-upper) / LOG10_VALUE;
                logCeil = Math.ceil(-logCeil);
                logCeil = -Math.pow(10D, -logCeil);
            } else
            {
                logCeil = Math.ceil(upper);
            }
        } else
        if(upper > 0.0D)
        {
            logCeil = Math.log(upper) / LOG10_VALUE;
            logCeil = Math.ceil(logCeil);
            logCeil = Math.pow(10D, logCeil);
        } else
        {
            logCeil = Math.ceil(upper);
        }
        return logCeil;
    }

    public void autoAdjustRange()
    {
        org.jfree.chart.plot.Plot plot = getPlot();
        if(plot == null)
            return;
        if(plot instanceof ValueAxisPlot)
        {
            ValueAxisPlot vap = (ValueAxisPlot)plot;
            Range r = vap.getDataRange(this);
            double lower;
            if(r == null)
            {
                r = getDefaultAutoRange();
                lower = r.getLowerBound();
            } else
            {
                lower = r.getLowerBound();
                if(strictValuesFlag && !allowNegativesFlag && lower <= 0.0D)
                    throw new RuntimeException("Values less than or equal to zero not allowed with logarithmic axis");
            }
            double lowerMargin;
            if(lower > 0.0D && (lowerMargin = getLowerMargin()) > 0.0D)
            {
                double logLower = Math.log(lower) / LOG10_VALUE;
                double logAbs;
                if((logAbs = Math.abs(logLower)) < 1.0D)
                    logAbs = 1.0D;
                lower = Math.pow(10D, logLower - logAbs * lowerMargin);
            }
            if(autoRangeNextLogFlag)
                lower = computeLogFloor(lower);
            if(!allowNegativesFlag && lower >= 0.0D && lower < 1E-100D)
                lower = r.getLowerBound();
            double upper = r.getUpperBound();
            double upperMargin;
            if(upper > 0.0D && (upperMargin = getUpperMargin()) > 0.0D)
            {
                double logUpper = Math.log(upper) / LOG10_VALUE;
                double logAbs;
                if((logAbs = Math.abs(logUpper)) < 1.0D)
                    logAbs = 1.0D;
                upper = Math.pow(10D, logUpper + logAbs * upperMargin);
            }
            if(!allowNegativesFlag && upper < 1.0D && upper > 0.0D && lower > 0.0D)
            {
                double expVal = Math.log(upper) / LOG10_VALUE;
                expVal = Math.ceil(-expVal + 0.001D);
                expVal = Math.pow(10D, expVal);
                upper = expVal <= 0.0D ? Math.ceil(upper) : Math.ceil(upper * expVal) / expVal;
            } else
            {
                upper = autoRangeNextLogFlag ? computeLogCeil(upper) : Math.ceil(upper);
            }
            double minRange = getAutoRangeMinimumSize();
            if(upper - lower < minRange)
            {
                upper = (upper + lower + minRange) / 2D;
                lower = ((upper + lower) - minRange) / 2D;
                if(upper - lower < minRange)
                {
                    double absUpper = Math.abs(upper);
                    double adjVal = absUpper <= 1E-100D ? 0.01D : absUpper / 100D;
                    upper = (upper + lower + adjVal) / 2D;
                    lower = ((upper + lower) - adjVal) / 2D;
                }
            }
            setRange(new Range(lower, upper), false, false);
            setupSmallLogFlag();
        }
    }

    public double valueToJava2D(double value, Rectangle2D plotArea, RectangleEdge edge)
    {
        Range range = getRange();
        double axisMin = switchedLog10(range.getLowerBound());
        double axisMax = switchedLog10(range.getUpperBound());
        double min = 0.0D;
        double max = 0.0D;
        if(RectangleEdge.isTopOrBottom(edge))
        {
            min = plotArea.getMinX();
            max = plotArea.getMaxX();
        } else
        if(RectangleEdge.isLeftOrRight(edge))
        {
            min = plotArea.getMaxY();
            max = plotArea.getMinY();
        }
        value = switchedLog10(value);
        if(isInverted())
            return max - ((value - axisMin) / (axisMax - axisMin)) * (max - min);
        else
            return min + ((value - axisMin) / (axisMax - axisMin)) * (max - min);
    }

    public double java2DToValue(double java2DValue, Rectangle2D plotArea, RectangleEdge edge)
    {
        Range range = getRange();
        double axisMin = switchedLog10(range.getLowerBound());
        double axisMax = switchedLog10(range.getUpperBound());
        double plotMin = 0.0D;
        double plotMax = 0.0D;
        if(RectangleEdge.isTopOrBottom(edge))
        {
            plotMin = plotArea.getX();
            plotMax = plotArea.getMaxX();
        } else
        if(RectangleEdge.isLeftOrRight(edge))
        {
            plotMin = plotArea.getMaxY();
            plotMax = plotArea.getMinY();
        }
        if(isInverted())
            return switchedPow10(axisMax - ((java2DValue - plotMin) / (plotMax - plotMin)) * (axisMax - axisMin));
        else
            return switchedPow10(axisMin + ((java2DValue - plotMin) / (plotMax - plotMin)) * (axisMax - axisMin));
    }

    public void zoomRange(double lowerPercent, double upperPercent)
    {
        double startLog = switchedLog10(getRange().getLowerBound());
        double lengthLog = switchedLog10(getRange().getUpperBound()) - startLog;
        Range adjusted;
        if(isInverted())
            adjusted = new Range(switchedPow10(startLog + lengthLog * (1.0D - upperPercent)), switchedPow10(startLog + lengthLog * (1.0D - lowerPercent)));
        else
            adjusted = new Range(switchedPow10(startLog + lengthLog * lowerPercent), switchedPow10(startLog + lengthLog * upperPercent));
        setRange(adjusted);
    }

    protected java.util.List refreshTicksHorizontal(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List ticks = new ArrayList();
        Range range = getRange();
        double lowerBoundVal = range.getLowerBound();
        if(smallLogFlag && lowerBoundVal < 1E-100D)
            lowerBoundVal = 1E-100D;
        double upperBoundVal = range.getUpperBound();
        int iBegCount = (int)Math.rint(switchedLog10(lowerBoundVal));
        int iEndCount = (int)Math.rint(switchedLog10(upperBoundVal));
        if(iBegCount == iEndCount && iBegCount > 0 && Math.pow(10D, iBegCount) > lowerBoundVal)
            iBegCount--;
        boolean zeroTickFlag = false;
        for(int i = iBegCount; i <= iEndCount; i++)
        {
            for(int j = 0; j < 10; j++)
            {
                double currentTickValue;
                String tickLabel;
                if(smallLogFlag)
                {
                    currentTickValue = Math.pow(10D, i) + Math.pow(10D, i) * (double)j;
                    if(expTickLabelsFlag || i < 0 && currentTickValue > 0.0D && currentTickValue < 1.0D)
                    {
                        if(j == 0 || i > -4 && j < 2 || currentTickValue >= upperBoundVal)
                        {
                            numberFormatterObj.setMaximumFractionDigits(-i);
                            tickLabel = makeTickLabel(currentTickValue, true);
                        } else
                        {
                            tickLabel = "";
                        }
                    } else
                    {
                        tickLabel = j >= 1 && (i >= 1 || j >= 5) && j >= 4 - i && currentTickValue < upperBoundVal ? "" : makeTickLabel(currentTickValue);
                    }
                } else
                {
                    if(zeroTickFlag)
                        j--;
                    currentTickValue = i < 0 ? -(Math.pow(10D, -i) - Math.pow(10D, -i - 1) * (double)j) : Math.pow(10D, i) + Math.pow(10D, i) * (double)j;
                    if(!zeroTickFlag)
                    {
                        if(Math.abs(currentTickValue - 1.0D) < 0.0001D && lowerBoundVal <= 0.0D && upperBoundVal >= 0.0D)
                        {
                            currentTickValue = 0.0D;
                            zeroTickFlag = true;
                        }
                    } else
                    {
                        zeroTickFlag = false;
                    }
                    tickLabel = (!expTickLabelsFlag || j >= 2) && j >= 1 && (i >= 1 || j >= 5) && j >= 4 - i && currentTickValue < upperBoundVal ? "" : makeTickLabel(currentTickValue);
                }
                if(currentTickValue > upperBoundVal)
                    return ticks;
                if(currentTickValue < lowerBoundVal - 1E-100D)
                    continue;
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
                ticks.add(tick);
            }

        }

        return ticks;
    }

    protected java.util.List refreshTicksVertical(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List ticks = new ArrayList();
        double lowerBoundVal = getRange().getLowerBound();
        if(smallLogFlag && lowerBoundVal < 1E-100D)
            lowerBoundVal = 1E-100D;
        double upperBoundVal = getRange().getUpperBound();
        int iBegCount = (int)Math.rint(switchedLog10(lowerBoundVal));
        int iEndCount = (int)Math.rint(switchedLog10(upperBoundVal));
        if(iBegCount == iEndCount && iBegCount > 0 && Math.pow(10D, iBegCount) > lowerBoundVal)
            iBegCount--;
        boolean zeroTickFlag = false;
        for(int i = iBegCount; i <= iEndCount; i++)
        {
            int jEndCount = 10;
            if(i == iEndCount)
                jEndCount = 1;
            for(int j = 0; j < jEndCount; j++)
            {
                double tickVal;
                String tickLabel;
                if(smallLogFlag)
                {
                    tickVal = Math.pow(10D, i) + Math.pow(10D, i) * (double)j;
                    if(j == 0)
                    {
                        if(log10TickLabelsFlag)
                            tickLabel = "10^" + i;
                        else
                        if(expTickLabelsFlag)
                            tickLabel = "1e" + i;
                        else
                        if(i >= 0)
                        {
                            NumberFormat format = getNumberFormatOverride();
                            if(format != null)
                                tickLabel = format.format(tickVal);
                            else
                                tickLabel = Long.toString((long)Math.rint(tickVal));
                        } else
                        {
                            numberFormatterObj.setMaximumFractionDigits(-i);
                            tickLabel = numberFormatterObj.format(tickVal);
                        }
                    } else
                    {
                        tickLabel = "";
                    }
                } else
                {
                    if(zeroTickFlag)
                        j--;
                    tickVal = i < 0 ? -(Math.pow(10D, -i) - Math.pow(10D, -i - 1) * (double)j) : Math.pow(10D, i) + Math.pow(10D, i) * (double)j;
                    if(j == 0)
                    {
                        if(!zeroTickFlag)
                        {
                            if(i > iBegCount && i < iEndCount && Math.abs(tickVal - 1.0D) < 0.0001D)
                            {
                                tickVal = 0.0D;
                                zeroTickFlag = true;
                                tickLabel = "0";
                            } else
                            if(log10TickLabelsFlag)
                                tickLabel = (i >= 0 ? "" : "-") + "10^" + Math.abs(i);
                            else
                            if(expTickLabelsFlag)
                            {
                                tickLabel = (i >= 0 ? "" : "-") + "1e" + Math.abs(i);
                            } else
                            {
                                NumberFormat format = getNumberFormatOverride();
                                if(format != null)
                                    tickLabel = format.format(tickVal);
                                else
                                    tickLabel = Long.toString((long)Math.rint(tickVal));
                            }
                        } else
                        {
                            tickLabel = "";
                            zeroTickFlag = false;
                        }
                    } else
                    {
                        tickLabel = "";
                        zeroTickFlag = false;
                    }
                }
                if(tickVal > upperBoundVal)
                    return ticks;
                if(tickVal < lowerBoundVal - 1E-100D)
                    continue;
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
                ticks.add(new NumberTick(new Double(tickVal), tickLabel, anchor, rotationAnchor, angle));
            }

        }

        return ticks;
    }

    protected String makeTickLabel(double val, boolean forceFmtFlag)
    {
        if(expTickLabelsFlag || forceFmtFlag)
            return numberFormatterObj.format(val).toLowerCase();
        else
            return getTickUnit().valueToString(val);
    }

    protected String makeTickLabel(double val)
    {
        return makeTickLabel(val, false);
    }

    private static final long serialVersionUID = 0x22bc27346b5ba18eL;
    public static final double LOG10_VALUE = Math.log(10D);
    public static final double SMALL_LOG_VALUE = 1E-100D;
    protected boolean allowNegativesFlag;
    protected boolean strictValuesFlag;
    protected final NumberFormat numberFormatterObj = NumberFormat.getInstance();
    protected boolean expTickLabelsFlag;
    protected boolean log10TickLabelsFlag;
    protected boolean autoRangeNextLogFlag;
    protected boolean smallLogFlag;

}
