// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateAxis.java

package org.jfree.chart.axis;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.font.LineMetrics;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.jfree.chart.event.AxisChangeEvent;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.ValueAxisPlot;
import org.jfree.data.Range;
import org.jfree.data.time.DateRange;
import org.jfree.data.time.Month;
import org.jfree.data.time.RegularTimePeriod;
import org.jfree.data.time.Year;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.RectangleInsets;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.axis:
//            ValueAxis, TickUnits, DateTickUnit, SegmentedTimeline, 
//            DateTick, AxisState, DateTickMarkPosition, Timeline, 
//            DateTickUnitType, TickUnitSource, TickUnit, TickType

public class DateAxis extends ValueAxis
    implements Cloneable, Serializable
{
    private static class DefaultTimeline
        implements Timeline, Serializable
    {

        public long toTimelineValue(long millisecond)
        {
            return millisecond;
        }

        public long toTimelineValue(Date date)
        {
            return date.getTime();
        }

        public long toMillisecond(long value)
        {
            return value;
        }

        public boolean containsDomainValue(long millisecond)
        {
            return true;
        }

        public boolean containsDomainValue(Date date)
        {
            return true;
        }

        public boolean containsDomainRange(long from, long to)
        {
            return true;
        }

        public boolean containsDomainRange(Date from, Date to)
        {
            return true;
        }

        public boolean equals(Object object)
        {
            if(object == null)
                return false;
            if(object == this)
                return true;
            return object instanceof DefaultTimeline;
        }

        private DefaultTimeline()
        {
        }

    }


    public DateAxis()
    {
        this(null);
    }

    public DateAxis(String label)
    {
        this(label, TimeZone.getDefault());
    }

    /**
     * @deprecated Method DateAxis is deprecated
     */

    public DateAxis(String label, TimeZone zone)
    {
        this(label, zone, Locale.getDefault());
    }

    public DateAxis(String label, TimeZone zone, Locale locale)
    {
        super(label, createStandardDateTickUnits(zone, locale));
        tickMarkPosition = DateTickMarkPosition.START;
        setTickUnit(DEFAULT_DATE_TICK_UNIT, false, false);
        setAutoRangeMinimumSize(2D);
        setRange(DEFAULT_DATE_RANGE, false, false);
        dateFormatOverride = null;
        timeZone = zone;
        this.locale = locale;
        timeline = DEFAULT_TIMELINE;
    }

    public TimeZone getTimeZone()
    {
        return timeZone;
    }

    public void setTimeZone(TimeZone zone)
    {
        if(zone == null)
            throw new IllegalArgumentException("Null 'zone' argument.");
        if(!timeZone.equals(zone))
        {
            timeZone = zone;
            setStandardTickUnits(createStandardDateTickUnits(zone, locale));
            notifyListeners(new AxisChangeEvent(this));
        }
    }

    public Timeline getTimeline()
    {
        return timeline;
    }

    public void setTimeline(Timeline timeline)
    {
        if(this.timeline != timeline)
        {
            this.timeline = timeline;
            notifyListeners(new AxisChangeEvent(this));
        }
    }

    public DateTickUnit getTickUnit()
    {
        return tickUnit;
    }

    public void setTickUnit(DateTickUnit unit)
    {
        setTickUnit(unit, true, true);
    }

    public void setTickUnit(DateTickUnit unit, boolean notify, boolean turnOffAutoSelection)
    {
        tickUnit = unit;
        if(turnOffAutoSelection)
            setAutoTickUnitSelection(false, false);
        if(notify)
            notifyListeners(new AxisChangeEvent(this));
    }

    public DateFormat getDateFormatOverride()
    {
        return dateFormatOverride;
    }

    public void setDateFormatOverride(DateFormat formatter)
    {
        dateFormatOverride = formatter;
        notifyListeners(new AxisChangeEvent(this));
    }

    public void setRange(Range range)
    {
        setRange(range, true, true);
    }

    public void setRange(Range range, boolean turnOffAutoRange, boolean notify)
    {
        if(range == null)
            throw new IllegalArgumentException("Null 'range' argument.");
        if(!(range instanceof DateRange))
            range = new DateRange(range);
        super.setRange(range, turnOffAutoRange, notify);
    }

    public void setRange(Date lower, Date upper)
    {
        if(lower.getTime() >= upper.getTime())
        {
            throw new IllegalArgumentException("Requires 'lower' < 'upper'.");
        } else
        {
            setRange(((Range) (new DateRange(lower, upper))));
            return;
        }
    }

    public void setRange(double lower, double upper)
    {
        if(lower >= upper)
        {
            throw new IllegalArgumentException("Requires 'lower' < 'upper'.");
        } else
        {
            setRange(((Range) (new DateRange(lower, upper))));
            return;
        }
    }

    public Date getMinimumDate()
    {
        Date result = null;
        Range range = getRange();
        if(range instanceof DateRange)
        {
            DateRange r = (DateRange)range;
            result = r.getLowerDate();
        } else
        {
            result = new Date((long)range.getLowerBound());
        }
        return result;
    }

    public void setMinimumDate(Date date)
    {
        if(date == null)
            throw new IllegalArgumentException("Null 'date' argument.");
        Date maxDate = getMaximumDate();
        long maxMillis = maxDate.getTime();
        long newMinMillis = date.getTime();
        if(maxMillis <= newMinMillis)
        {
            Date oldMin = getMinimumDate();
            long length = maxMillis - oldMin.getTime();
            maxDate = new Date(newMinMillis + length);
        }
        setRange(new DateRange(date, maxDate), true, false);
        notifyListeners(new AxisChangeEvent(this));
    }

    public Date getMaximumDate()
    {
        Date result = null;
        Range range = getRange();
        if(range instanceof DateRange)
        {
            DateRange r = (DateRange)range;
            result = r.getUpperDate();
        } else
        {
            result = new Date((long)range.getUpperBound());
        }
        return result;
    }

    public void setMaximumDate(Date maximumDate)
    {
        if(maximumDate == null)
            throw new IllegalArgumentException("Null 'maximumDate' argument.");
        Date minDate = getMinimumDate();
        long minMillis = minDate.getTime();
        long newMaxMillis = maximumDate.getTime();
        if(minMillis >= newMaxMillis)
        {
            Date oldMax = getMaximumDate();
            long length = oldMax.getTime() - minMillis;
            minDate = new Date(newMaxMillis - length);
        }
        setRange(new DateRange(minDate, maximumDate), true, false);
        notifyListeners(new AxisChangeEvent(this));
    }

    public DateTickMarkPosition getTickMarkPosition()
    {
        return tickMarkPosition;
    }

    public void setTickMarkPosition(DateTickMarkPosition position)
    {
        if(position == null)
        {
            throw new IllegalArgumentException("Null 'position' argument.");
        } else
        {
            tickMarkPosition = position;
            notifyListeners(new AxisChangeEvent(this));
            return;
        }
    }

    public void configure()
    {
        if(isAutoRange())
            autoAdjustRange();
    }

    public boolean isHiddenValue(long millis)
    {
        return !timeline.containsDomainValue(new Date(millis));
    }

    public double valueToJava2D(double value, Rectangle2D area, RectangleEdge edge)
    {
        value = timeline.toTimelineValue((long)value);
        DateRange range = (DateRange)getRange();
        double axisMin = timeline.toTimelineValue(range.getLowerMillis());
        double axisMax = timeline.toTimelineValue(range.getUpperMillis());
        double result = 0.0D;
        if(RectangleEdge.isTopOrBottom(edge))
        {
            double minX = area.getX();
            double maxX = area.getMaxX();
            if(isInverted())
                result = maxX + ((value - axisMin) / (axisMax - axisMin)) * (minX - maxX);
            else
                result = minX + ((value - axisMin) / (axisMax - axisMin)) * (maxX - minX);
        } else
        if(RectangleEdge.isLeftOrRight(edge))
        {
            double minY = area.getMinY();
            double maxY = area.getMaxY();
            if(isInverted())
                result = minY + ((value - axisMin) / (axisMax - axisMin)) * (maxY - minY);
            else
                result = maxY - ((value - axisMin) / (axisMax - axisMin)) * (maxY - minY);
        }
        return result;
    }

    public double dateToJava2D(Date date, Rectangle2D area, RectangleEdge edge)
    {
        double value = date.getTime();
        return valueToJava2D(value, area, edge);
    }

    public double java2DToValue(double java2DValue, Rectangle2D area, RectangleEdge edge)
    {
        DateRange range = (DateRange)getRange();
        double axisMin = timeline.toTimelineValue(range.getLowerMillis());
        double axisMax = timeline.toTimelineValue(range.getUpperMillis());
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
        double result;
        if(isInverted())
            result = axisMax - ((java2DValue - min) / (max - min)) * (axisMax - axisMin);
        else
            result = axisMin + ((java2DValue - min) / (max - min)) * (axisMax - axisMin);
        return (double)timeline.toMillisecond((long)result);
    }

    public Date calculateLowestVisibleTickValue(DateTickUnit unit)
    {
        return nextStandardDate(getMinimumDate(), unit);
    }

    public Date calculateHighestVisibleTickValue(DateTickUnit unit)
    {
        return previousStandardDate(getMaximumDate(), unit);
    }

    protected Date previousStandardDate(Date date, DateTickUnit unit)
    {
        Calendar calendar = Calendar.getInstance(timeZone, locale);
        calendar.setTime(date);
        int count = unit.getCount();
        int current = calendar.get(unit.getCalendarField());
        int value = count * (current / count);
        switch(unit.getUnit())
        {
        case 6: // '\006'
        {
            int years = calendar.get(1);
            int months = calendar.get(2);
            int days = calendar.get(5);
            int hours = calendar.get(11);
            int minutes = calendar.get(12);
            int seconds = calendar.get(13);
            calendar.set(years, months, days, hours, minutes, seconds);
            calendar.set(14, value);
            Date mm = calendar.getTime();
            if(mm.getTime() >= date.getTime())
            {
                calendar.set(14, value - 1);
                mm = calendar.getTime();
            }
            return mm;
        }

        case 5: // '\005'
        {
            int years = calendar.get(1);
            int months = calendar.get(2);
            int days = calendar.get(5);
            int hours = calendar.get(11);
            int minutes = calendar.get(12);
            int milliseconds;
            if(tickMarkPosition == DateTickMarkPosition.START)
                milliseconds = 0;
            else
            if(tickMarkPosition == DateTickMarkPosition.MIDDLE)
                milliseconds = 500;
            else
                milliseconds = 999;
            calendar.set(14, milliseconds);
            calendar.set(years, months, days, hours, minutes, value);
            Date dd = calendar.getTime();
            if(dd.getTime() >= date.getTime())
            {
                calendar.set(13, value - 1);
                dd = calendar.getTime();
            }
            return dd;
        }

        case 4: // '\004'
        {
            int years = calendar.get(1);
            int months = calendar.get(2);
            int days = calendar.get(5);
            int hours = calendar.get(11);
            int seconds;
            if(tickMarkPosition == DateTickMarkPosition.START)
                seconds = 0;
            else
            if(tickMarkPosition == DateTickMarkPosition.MIDDLE)
                seconds = 30;
            else
                seconds = 59;
            calendar.clear(14);
            calendar.set(years, months, days, hours, value, seconds);
            Date d0 = calendar.getTime();
            if(d0.getTime() >= date.getTime())
            {
                calendar.set(12, value - 1);
                d0 = calendar.getTime();
            }
            return d0;
        }

        case 3: // '\003'
        {
            int years = calendar.get(1);
            int months = calendar.get(2);
            int days = calendar.get(5);
            int seconds;
            int minutes;
            if(tickMarkPosition == DateTickMarkPosition.START)
            {
                minutes = 0;
                seconds = 0;
            } else
            if(tickMarkPosition == DateTickMarkPosition.MIDDLE)
            {
                minutes = 30;
                seconds = 0;
            } else
            {
                minutes = 59;
                seconds = 59;
            }
            calendar.clear(14);
            calendar.set(years, months, days, value, minutes, seconds);
            Date d1 = calendar.getTime();
            if(d1.getTime() >= date.getTime())
            {
                calendar.set(11, value - 1);
                d1 = calendar.getTime();
            }
            return d1;
        }

        case 2: // '\002'
        {
            int years = calendar.get(1);
            int months = calendar.get(2);
            int hours;
            if(tickMarkPosition == DateTickMarkPosition.START)
            {
                hours = 0;
                int minutes = 0;
                int seconds = 0;
            } else
            if(tickMarkPosition == DateTickMarkPosition.MIDDLE)
            {
                hours = 12;
                int minutes = 0;
                int seconds = 0;
            } else
            {
                hours = 23;
                int minutes = 59;
                int seconds = 59;
            }
            calendar.clear(14);
            calendar.set(years, months, value, hours, 0, 0);
            Date d2 = calendar.getTime();
            if(d2.getTime() >= date.getTime())
            {
                calendar.set(5, value - 1);
                d2 = calendar.getTime();
            }
            return d2;
        }

        case 1: // '\001'
        {
            int years = calendar.get(1);
            calendar.clear(14);
            calendar.set(years, value, 1, 0, 0, 0);
            Month month = new Month(calendar.getTime(), timeZone, locale);
            Date standardDate = calculateDateForPosition(month, tickMarkPosition);
            long millis = standardDate.getTime();
            if(millis >= date.getTime())
            {
                month = (Month)month.previous();
                month.peg(Calendar.getInstance(timeZone));
                standardDate = calculateDateForPosition(month, tickMarkPosition);
            }
            return standardDate;
        }

        case 0: // '\0'
        {
            int days;
            int months;
            if(tickMarkPosition == DateTickMarkPosition.START)
            {
                months = 0;
                days = 1;
            } else
            if(tickMarkPosition == DateTickMarkPosition.MIDDLE)
            {
                months = 6;
                days = 1;
            } else
            {
                months = 11;
                days = 31;
            }
            calendar.clear(14);
            calendar.set(value, months, days, 0, 0, 0);
            Date d3 = calendar.getTime();
            if(d3.getTime() >= date.getTime())
            {
                calendar.set(1, value - 1);
                d3 = calendar.getTime();
            }
            return d3;
        }
        }
        return null;
    }

    private Date calculateDateForPosition(RegularTimePeriod period, DateTickMarkPosition position)
    {
        if(position == null)
            throw new IllegalArgumentException("Null 'position' argument.");
        Date result = null;
        if(position == DateTickMarkPosition.START)
            result = new Date(period.getFirstMillisecond());
        else
        if(position == DateTickMarkPosition.MIDDLE)
            result = new Date(period.getMiddleMillisecond());
        else
        if(position == DateTickMarkPosition.END)
            result = new Date(period.getLastMillisecond());
        return result;
    }

    protected Date nextStandardDate(Date date, DateTickUnit unit)
    {
        Date previous = previousStandardDate(date, unit);
        Calendar calendar = Calendar.getInstance(timeZone, locale);
        calendar.setTime(previous);
        calendar.add(unit.getCalendarField(), unit.getMultiple());
        return calendar.getTime();
    }

    public static TickUnitSource createStandardDateTickUnits()
    {
        return createStandardDateTickUnits(TimeZone.getDefault(), Locale.getDefault());
    }

    /**
     * @deprecated Method createStandardDateTickUnits is deprecated
     */

    public static TickUnitSource createStandardDateTickUnits(TimeZone zone)
    {
        return createStandardDateTickUnits(zone, Locale.getDefault());
    }

    public static TickUnitSource createStandardDateTickUnits(TimeZone zone, Locale locale)
    {
        if(zone == null)
            throw new IllegalArgumentException("Null 'zone' argument.");
        if(locale == null)
        {
            throw new IllegalArgumentException("Null 'locale' argument.");
        } else
        {
            TickUnits units = new TickUnits();
            DateFormat f1 = new SimpleDateFormat("HH:mm:ss.SSS", locale);
            DateFormat f2 = new SimpleDateFormat("HH:mm:ss", locale);
            DateFormat f3 = new SimpleDateFormat("HH:mm", locale);
            DateFormat f4 = new SimpleDateFormat("d-MMM, HH:mm", locale);
            DateFormat f5 = new SimpleDateFormat("d-MMM", locale);
            DateFormat f6 = new SimpleDateFormat("MMM-yyyy", locale);
            DateFormat f7 = new SimpleDateFormat("yyyy", locale);
            f1.setTimeZone(zone);
            f2.setTimeZone(zone);
            f3.setTimeZone(zone);
            f4.setTimeZone(zone);
            f5.setTimeZone(zone);
            f6.setTimeZone(zone);
            f7.setTimeZone(zone);
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 1, f1));
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 5, DateTickUnitType.MILLISECOND, 1, f1));
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 10, DateTickUnitType.MILLISECOND, 1, f1));
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 25, DateTickUnitType.MILLISECOND, 5, f1));
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 50, DateTickUnitType.MILLISECOND, 10, f1));
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 100, DateTickUnitType.MILLISECOND, 10, f1));
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 250, DateTickUnitType.MILLISECOND, 10, f1));
            units.add(new DateTickUnit(DateTickUnitType.MILLISECOND, 500, DateTickUnitType.MILLISECOND, 50, f1));
            units.add(new DateTickUnit(DateTickUnitType.SECOND, 1, DateTickUnitType.MILLISECOND, 50, f2));
            units.add(new DateTickUnit(DateTickUnitType.SECOND, 5, DateTickUnitType.SECOND, 1, f2));
            units.add(new DateTickUnit(DateTickUnitType.SECOND, 10, DateTickUnitType.SECOND, 1, f2));
            units.add(new DateTickUnit(DateTickUnitType.SECOND, 30, DateTickUnitType.SECOND, 5, f2));
            units.add(new DateTickUnit(DateTickUnitType.MINUTE, 1, DateTickUnitType.SECOND, 5, f3));
            units.add(new DateTickUnit(DateTickUnitType.MINUTE, 2, DateTickUnitType.SECOND, 10, f3));
            units.add(new DateTickUnit(DateTickUnitType.MINUTE, 5, DateTickUnitType.MINUTE, 1, f3));
            units.add(new DateTickUnit(DateTickUnitType.MINUTE, 10, DateTickUnitType.MINUTE, 1, f3));
            units.add(new DateTickUnit(DateTickUnitType.MINUTE, 15, DateTickUnitType.MINUTE, 5, f3));
            units.add(new DateTickUnit(DateTickUnitType.MINUTE, 20, DateTickUnitType.MINUTE, 5, f3));
            units.add(new DateTickUnit(DateTickUnitType.MINUTE, 30, DateTickUnitType.MINUTE, 5, f3));
            units.add(new DateTickUnit(DateTickUnitType.HOUR, 1, DateTickUnitType.MINUTE, 5, f3));
            units.add(new DateTickUnit(DateTickUnitType.HOUR, 2, DateTickUnitType.MINUTE, 10, f3));
            units.add(new DateTickUnit(DateTickUnitType.HOUR, 4, DateTickUnitType.MINUTE, 30, f3));
            units.add(new DateTickUnit(DateTickUnitType.HOUR, 6, DateTickUnitType.HOUR, 1, f3));
            units.add(new DateTickUnit(DateTickUnitType.HOUR, 12, DateTickUnitType.HOUR, 1, f4));
            units.add(new DateTickUnit(DateTickUnitType.DAY, 1, DateTickUnitType.HOUR, 1, f5));
            units.add(new DateTickUnit(DateTickUnitType.DAY, 2, DateTickUnitType.HOUR, 1, f5));
            units.add(new DateTickUnit(DateTickUnitType.DAY, 7, DateTickUnitType.DAY, 1, f5));
            units.add(new DateTickUnit(DateTickUnitType.DAY, 15, DateTickUnitType.DAY, 1, f5));
            units.add(new DateTickUnit(DateTickUnitType.MONTH, 1, DateTickUnitType.DAY, 1, f6));
            units.add(new DateTickUnit(DateTickUnitType.MONTH, 2, DateTickUnitType.DAY, 1, f6));
            units.add(new DateTickUnit(DateTickUnitType.MONTH, 3, DateTickUnitType.MONTH, 1, f6));
            units.add(new DateTickUnit(DateTickUnitType.MONTH, 4, DateTickUnitType.MONTH, 1, f6));
            units.add(new DateTickUnit(DateTickUnitType.MONTH, 6, DateTickUnitType.MONTH, 1, f6));
            units.add(new DateTickUnit(DateTickUnitType.YEAR, 1, DateTickUnitType.MONTH, 1, f7));
            units.add(new DateTickUnit(DateTickUnitType.YEAR, 2, DateTickUnitType.MONTH, 3, f7));
            units.add(new DateTickUnit(DateTickUnitType.YEAR, 5, DateTickUnitType.YEAR, 1, f7));
            units.add(new DateTickUnit(DateTickUnitType.YEAR, 10, DateTickUnitType.YEAR, 1, f7));
            units.add(new DateTickUnit(DateTickUnitType.YEAR, 25, DateTickUnitType.YEAR, 5, f7));
            units.add(new DateTickUnit(DateTickUnitType.YEAR, 50, DateTickUnitType.YEAR, 10, f7));
            units.add(new DateTickUnit(DateTickUnitType.YEAR, 100, DateTickUnitType.YEAR, 20, f7));
            return units;
        }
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
                if(timeline instanceof SegmentedTimeline)
                    r = new DateRange(((SegmentedTimeline)timeline).getStartTime(), ((SegmentedTimeline)timeline).getStartTime() + 1L);
                else
                    r = new DateRange();
            long upper = timeline.toTimelineValue((long)r.getUpperBound());
            long fixedAutoRange = (long)getFixedAutoRange();
            long lower;
            if((double)fixedAutoRange > 0.0D)
            {
                lower = upper - fixedAutoRange;
            } else
            {
                lower = timeline.toTimelineValue((long)r.getLowerBound());
                double range = upper - lower;
                long minRange = (long)getAutoRangeMinimumSize();
                if(range < (double)minRange)
                {
                    long expand = (long)((double)minRange - range) / 2L;
                    upper += expand;
                    lower -= expand;
                }
                upper += (long)(range * getUpperMargin());
                lower -= (long)(range * getLowerMargin());
            }
            upper = timeline.toMillisecond(upper);
            lower = timeline.toMillisecond(lower);
            DateRange dr = new DateRange(new Date(lower), new Date(upper));
            setRange(dr, false, false);
        }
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
        long shift = 0L;
        if(timeline instanceof SegmentedTimeline)
            shift = ((SegmentedTimeline)timeline).getStartTime();
        double zero = valueToJava2D((double)shift + 0.0D, dataArea, edge);
        double tickLabelWidth = estimateMaximumTickLabelWidth(g2, getTickUnit());
        TickUnitSource tickUnits = getStandardTickUnits();
        TickUnit unit1 = tickUnits.getCeilingTickUnit(getTickUnit());
        double x1 = valueToJava2D((double)shift + unit1.getSize(), dataArea, edge);
        double unit1Width = Math.abs(x1 - zero);
        double guess = (tickLabelWidth / unit1Width) * unit1.getSize();
        DateTickUnit unit2 = (DateTickUnit)tickUnits.getCeilingTickUnit(guess);
        double x2 = valueToJava2D((double)shift + unit2.getSize(), dataArea, edge);
        double unit2Width = Math.abs(x2 - zero);
        tickLabelWidth = estimateMaximumTickLabelWidth(g2, unit2);
        if(tickLabelWidth > unit2Width)
            unit2 = (DateTickUnit)tickUnits.getLargerTickUnit(unit2);
        setTickUnit(unit2, false, false);
    }

    protected void selectVerticalAutoTickUnit(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        TickUnitSource tickUnits = getStandardTickUnits();
        double zero = valueToJava2D(0.0D, dataArea, edge);
        double estimate1 = getRange().getLength() / 10D;
        DateTickUnit candidate1 = (DateTickUnit)tickUnits.getCeilingTickUnit(estimate1);
        double labelHeight1 = estimateMaximumTickLabelHeight(g2, candidate1);
        double y1 = valueToJava2D(candidate1.getSize(), dataArea, edge);
        double candidate1UnitHeight = Math.abs(y1 - zero);
        double estimate2 = (labelHeight1 / candidate1UnitHeight) * candidate1.getSize();
        DateTickUnit candidate2 = (DateTickUnit)tickUnits.getCeilingTickUnit(estimate2);
        double labelHeight2 = estimateMaximumTickLabelHeight(g2, candidate2);
        double y2 = valueToJava2D(candidate2.getSize(), dataArea, edge);
        double unit2Height = Math.abs(y2 - zero);
        DateTickUnit finalUnit;
        if(labelHeight2 < unit2Height)
            finalUnit = candidate2;
        else
            finalUnit = (DateTickUnit)tickUnits.getLargerTickUnit(candidate2);
        setTickUnit(finalUnit, false, false);
    }

    private double estimateMaximumTickLabelWidth(Graphics2D g2, DateTickUnit unit)
    {
        RectangleInsets tickLabelInsets = getTickLabelInsets();
        double result = tickLabelInsets.getLeft() + tickLabelInsets.getRight();
        Font tickLabelFont = getTickLabelFont();
        java.awt.font.FontRenderContext frc = g2.getFontRenderContext();
        LineMetrics lm = tickLabelFont.getLineMetrics("ABCxyz", frc);
        if(isVerticalTickLabels())
        {
            result += lm.getHeight();
        } else
        {
            DateRange range = (DateRange)getRange();
            Date lower = range.getLowerDate();
            Date upper = range.getUpperDate();
            String lowerStr = null;
            String upperStr = null;
            DateFormat formatter = getDateFormatOverride();
            if(formatter != null)
            {
                lowerStr = formatter.format(lower);
                upperStr = formatter.format(upper);
            } else
            {
                lowerStr = unit.dateToString(lower);
                upperStr = unit.dateToString(upper);
            }
            FontMetrics fm = g2.getFontMetrics(tickLabelFont);
            double w1 = fm.stringWidth(lowerStr);
            double w2 = fm.stringWidth(upperStr);
            result += Math.max(w1, w2);
        }
        return result;
    }

    private double estimateMaximumTickLabelHeight(Graphics2D g2, DateTickUnit unit)
    {
        RectangleInsets tickLabelInsets = getTickLabelInsets();
        double result = tickLabelInsets.getTop() + tickLabelInsets.getBottom();
        Font tickLabelFont = getTickLabelFont();
        java.awt.font.FontRenderContext frc = g2.getFontRenderContext();
        LineMetrics lm = tickLabelFont.getLineMetrics("ABCxyz", frc);
        if(!isVerticalTickLabels())
        {
            result += lm.getHeight();
        } else
        {
            DateRange range = (DateRange)getRange();
            Date lower = range.getLowerDate();
            Date upper = range.getUpperDate();
            String lowerStr = null;
            String upperStr = null;
            DateFormat formatter = getDateFormatOverride();
            if(formatter != null)
            {
                lowerStr = formatter.format(lower);
                upperStr = formatter.format(upper);
            } else
            {
                lowerStr = unit.dateToString(lower);
                upperStr = unit.dateToString(upper);
            }
            FontMetrics fm = g2.getFontMetrics(tickLabelFont);
            double w1 = fm.stringWidth(lowerStr);
            double w2 = fm.stringWidth(upperStr);
            result += Math.max(w1, w2);
        }
        return result;
    }

    public java.util.List refreshTicks(Graphics2D g2, AxisState state, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List result = null;
        if(RectangleEdge.isTopOrBottom(edge))
            result = refreshTicksHorizontal(g2, dataArea, edge);
        else
        if(RectangleEdge.isLeftOrRight(edge))
            result = refreshTicksVertical(g2, dataArea, edge);
        return result;
    }

    private Date correctTickDateForPosition(Date time, DateTickUnit unit, DateTickMarkPosition position)
    {
        Date result = time;
        switch(unit.getUnit())
        {
        case 1: // '\001'
            result = calculateDateForPosition(new Month(time, timeZone, locale), position);
            break;

        case 0: // '\0'
            result = calculateDateForPosition(new Year(time, timeZone, locale), position);
            break;
        }
        return result;
    }

    protected java.util.List refreshTicksHorizontal(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List result = new ArrayList();
        Font tickLabelFont = getTickLabelFont();
        g2.setFont(tickLabelFont);
        if(isAutoTickUnitSelection())
            selectAutoTickUnit(g2, dataArea, edge);
        DateTickUnit unit = getTickUnit();
        Date tickDate = calculateLowestVisibleTickValue(unit);
        for(Date upperDate = getMaximumDate(); tickDate.before(upperDate);)
        {
            tickDate = correctTickDateForPosition(tickDate, unit, tickMarkPosition);
            long lowestTickTime = tickDate.getTime();
            long distance = unit.addToDate(tickDate, timeZone).getTime() - lowestTickTime;
            int minorTickSpaces = getMinorTickCount();
            if(minorTickSpaces <= 0)
                minorTickSpaces = unit.getMinorTickCount();
            for(int minorTick = 1; minorTick < minorTickSpaces; minorTick++)
            {
                long minorTickTime = lowestTickTime - (distance * (long)minorTick) / (long)minorTickSpaces;
                if(minorTickTime > 0L && getRange().contains(minorTickTime) && !isHiddenValue(minorTickTime))
                    result.add(new DateTick(TickType.MINOR, new Date(minorTickTime), "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
            }

            if(!isHiddenValue(tickDate.getTime()))
            {
                DateFormat formatter = getDateFormatOverride();
                String tickLabel;
                if(formatter != null)
                    tickLabel = formatter.format(tickDate);
                else
                    tickLabel = tickUnit.dateToString(tickDate);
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
                Tick tick = new DateTick(tickDate, tickLabel, anchor, rotationAnchor, angle);
                result.add(tick);
                long currentTickTime = tickDate.getTime();
                tickDate = unit.addToDate(tickDate, timeZone);
                long nextTickTime = tickDate.getTime();
                int minorTick = 1;
                while(minorTick < minorTickSpaces) 
                {
                    long minorTickTime = currentTickTime + ((nextTickTime - currentTickTime) * (long)minorTick) / (long)minorTickSpaces;
                    if(getRange().contains(minorTickTime) && !isHiddenValue(minorTickTime))
                        result.add(new DateTick(TickType.MINOR, new Date(minorTickTime), "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
                    minorTick++;
                }
            } else
            {
                tickDate = unit.rollDate(tickDate, timeZone);
            }
        }

        return result;
    }

    protected java.util.List refreshTicksVertical(Graphics2D g2, Rectangle2D dataArea, RectangleEdge edge)
    {
        java.util.List result = new ArrayList();
        Font tickLabelFont = getTickLabelFont();
        g2.setFont(tickLabelFont);
        if(isAutoTickUnitSelection())
            selectAutoTickUnit(g2, dataArea, edge);
        DateTickUnit unit = getTickUnit();
        Date tickDate = calculateLowestVisibleTickValue(unit);
        for(Date upperDate = getMaximumDate(); tickDate.before(upperDate);)
        {
            tickDate = correctTickDateForPosition(tickDate, unit, tickMarkPosition);
            long lowestTickTime = tickDate.getTime();
            long distance = unit.addToDate(tickDate, timeZone).getTime() - lowestTickTime;
            int minorTickSpaces = getMinorTickCount();
            if(minorTickSpaces <= 0)
                minorTickSpaces = unit.getMinorTickCount();
            for(int minorTick = 1; minorTick < minorTickSpaces; minorTick++)
            {
                long minorTickTime = lowestTickTime - (distance * (long)minorTick) / (long)minorTickSpaces;
                if(minorTickTime > 0L && getRange().contains(minorTickTime) && !isHiddenValue(minorTickTime))
                    result.add(new DateTick(TickType.MINOR, new Date(minorTickTime), "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
            }

            if(!isHiddenValue(tickDate.getTime()))
            {
                DateFormat formatter = getDateFormatOverride();
                String tickLabel;
                if(formatter != null)
                    tickLabel = formatter.format(tickDate);
                else
                    tickLabel = tickUnit.dateToString(tickDate);
                TextAnchor anchor = null;
                TextAnchor rotationAnchor = null;
                double angle = 0.0D;
                if(isVerticalTickLabels())
                {
                    anchor = TextAnchor.BOTTOM_CENTER;
                    rotationAnchor = TextAnchor.BOTTOM_CENTER;
                    if(edge == RectangleEdge.LEFT)
                        angle = -1.5707963267948966D;
                    else
                        angle = 1.5707963267948966D;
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
                Tick tick = new DateTick(tickDate, tickLabel, anchor, rotationAnchor, angle);
                result.add(tick);
                long currentTickTime = tickDate.getTime();
                tickDate = unit.addToDate(tickDate, timeZone);
                long nextTickTime = tickDate.getTime();
                int minorTick = 1;
                while(minorTick < minorTickSpaces) 
                {
                    long minorTickTime = currentTickTime + ((nextTickTime - currentTickTime) * (long)minorTick) / (long)minorTickSpaces;
                    if(getRange().contains(minorTickTime) && !isHiddenValue(minorTickTime))
                        result.add(new DateTick(TickType.MINOR, new Date(minorTickTime), "", TextAnchor.TOP_CENTER, TextAnchor.CENTER, 0.0D));
                    minorTick++;
                }
            } else
            {
                tickDate = unit.rollDate(tickDate, timeZone);
            }
        }

        return result;
    }

    public AxisState draw(Graphics2D g2, double cursor, Rectangle2D plotArea, Rectangle2D dataArea, RectangleEdge edge, PlotRenderingInfo plotState)
    {
        if(!isVisible())
        {
            AxisState state = new AxisState(cursor);
            java.util.List ticks = refreshTicks(g2, state, dataArea, edge);
            state.setTicks(ticks);
            return state;
        } else
        {
            AxisState state = drawTickMarksAndLabels(g2, cursor, plotArea, dataArea, edge);
            state = drawLabel(getLabel(), g2, plotArea, dataArea, edge, state);
            createAndAddEntity(cursor, state, dataArea, edge, plotState);
            return state;
        }
    }

    public void zoomRange(double lowerPercent, double upperPercent)
    {
        double start = timeline.toTimelineValue((long)getRange().getLowerBound());
        double length = timeline.toTimelineValue((long)getRange().getUpperBound()) - timeline.toTimelineValue((long)getRange().getLowerBound());
        Range adjusted = null;
        if(isInverted())
            adjusted = new DateRange(timeline.toMillisecond((long)(start + length * (1.0D - upperPercent))), timeline.toMillisecond((long)(start + length * (1.0D - lowerPercent))));
        else
            adjusted = new DateRange(timeline.toMillisecond((long)(start + length * lowerPercent)), timeline.toMillisecond((long)(start + length * upperPercent)));
        setRange(adjusted);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DateAxis))
            return false;
        DateAxis that = (DateAxis)obj;
        if(!ObjectUtilities.equal(tickUnit, that.tickUnit))
            return false;
        if(!ObjectUtilities.equal(dateFormatOverride, that.dateFormatOverride))
            return false;
        if(!ObjectUtilities.equal(tickMarkPosition, that.tickMarkPosition))
            return false;
        if(!ObjectUtilities.equal(timeline, that.timeline))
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

    public Object clone()
        throws CloneNotSupportedException
    {
        DateAxis clone = (DateAxis)super.clone();
        if(dateFormatOverride != null)
            clone.dateFormatOverride = (DateFormat)dateFormatOverride.clone();
        return clone;
    }

    private static final long serialVersionUID = 0xf1ef76972235680cL;
    public static final DateRange DEFAULT_DATE_RANGE = new DateRange();
    public static final double DEFAULT_AUTO_RANGE_MINIMUM_SIZE_IN_MILLISECONDS = 2D;
    public static final DateTickUnit DEFAULT_DATE_TICK_UNIT;
    public static final Date DEFAULT_ANCHOR_DATE = new Date();
    private DateTickUnit tickUnit;
    private DateFormat dateFormatOverride;
    private DateTickMarkPosition tickMarkPosition;
    private static final Timeline DEFAULT_TIMELINE = new DefaultTimeline();
    private TimeZone timeZone;
    private Locale locale;
    private Timeline timeline;

    static 
    {
        DEFAULT_DATE_TICK_UNIT = new DateTickUnit(DateTickUnitType.DAY, 1, new SimpleDateFormat());
    }
}
