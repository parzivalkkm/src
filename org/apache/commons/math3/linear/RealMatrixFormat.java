// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealMatrixFormat.java

package org.apache.commons.math3.linear;

import java.text.*;
import java.util.*;
import org.apache.commons.math3.exception.MathParseException;
import org.apache.commons.math3.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math3.linear:
//            Array2DRowRealMatrix, RealMatrix, MatrixUtils

public class RealMatrixFormat
{

    public RealMatrixFormat()
    {
        this("{", "}", "{", "}", ",", ",", CompositeFormat.getDefaultNumberFormat());
    }

    public RealMatrixFormat(NumberFormat format)
    {
        this("{", "}", "{", "}", ",", ",", format);
    }

    public RealMatrixFormat(String prefix, String suffix, String rowPrefix, String rowSuffix, String rowSeparator, String columnSeparator)
    {
        this(prefix, suffix, rowPrefix, rowSuffix, rowSeparator, columnSeparator, CompositeFormat.getDefaultNumberFormat());
    }

    public RealMatrixFormat(String prefix, String suffix, String rowPrefix, String rowSuffix, String rowSeparator, String columnSeparator, NumberFormat format)
    {
        this.prefix = prefix;
        this.suffix = suffix;
        this.rowPrefix = rowPrefix;
        this.rowSuffix = rowSuffix;
        this.rowSeparator = rowSeparator;
        this.columnSeparator = columnSeparator;
        this.format = format;
        this.format.setGroupingUsed(false);
    }

    public static Locale[] getAvailableLocales()
    {
        return NumberFormat.getAvailableLocales();
    }

    public String getPrefix()
    {
        return prefix;
    }

    public String getSuffix()
    {
        return suffix;
    }

    public String getRowPrefix()
    {
        return rowPrefix;
    }

    public String getRowSuffix()
    {
        return rowSuffix;
    }

    public String getRowSeparator()
    {
        return rowSeparator;
    }

    public String getColumnSeparator()
    {
        return columnSeparator;
    }

    public NumberFormat getFormat()
    {
        return format;
    }

    public static RealMatrixFormat getInstance()
    {
        return getInstance(Locale.getDefault());
    }

    public static RealMatrixFormat getInstance(Locale locale)
    {
        return new RealMatrixFormat(CompositeFormat.getDefaultNumberFormat(locale));
    }

    public String format(RealMatrix m)
    {
        return format(m, new StringBuffer(), new FieldPosition(0)).toString();
    }

    public StringBuffer format(RealMatrix matrix, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        toAppendTo.append(prefix);
        int rows = matrix.getRowDimension();
        for(int i = 0; i < rows; i++)
        {
            toAppendTo.append(rowPrefix);
            for(int j = 0; j < matrix.getColumnDimension(); j++)
            {
                if(j > 0)
                    toAppendTo.append(columnSeparator);
                CompositeFormat.formatDouble(matrix.getEntry(i, j), format, toAppendTo, pos);
            }

            toAppendTo.append(rowSuffix);
            if(i < rows - 1)
                toAppendTo.append(rowSeparator);
        }

        toAppendTo.append(suffix);
        return toAppendTo;
    }

    public RealMatrix parse(String source)
    {
        ParsePosition parsePosition = new ParsePosition(0);
        RealMatrix result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw new MathParseException(source, parsePosition.getErrorIndex(), org/apache/commons/math3/linear/Array2DRowRealMatrix);
        else
            return result;
    }

    public RealMatrix parse(String source, ParsePosition pos)
    {
        int initialIndex = pos.getIndex();
        String trimmedPrefix = prefix.trim();
        String trimmedSuffix = suffix.trim();
        String trimmedRowPrefix = rowPrefix.trim();
        String trimmedRowSuffix = rowSuffix.trim();
        String trimmedColumnSeparator = columnSeparator.trim();
        String trimmedRowSeparator = rowSeparator.trim();
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if(!CompositeFormat.parseFixedstring(source, trimmedPrefix, pos))
            return null;
        List matrix = new ArrayList();
        List rowComponents = new ArrayList();
        boolean loop = true;
        do
        {
            if(!loop)
                break;
            if(!rowComponents.isEmpty())
            {
                CompositeFormat.parseAndIgnoreWhitespace(source, pos);
                if(!CompositeFormat.parseFixedstring(source, trimmedColumnSeparator, pos))
                {
                    if(trimmedRowSuffix.length() != 0 && !CompositeFormat.parseFixedstring(source, trimmedRowSuffix, pos))
                        return null;
                    CompositeFormat.parseAndIgnoreWhitespace(source, pos);
                    if(CompositeFormat.parseFixedstring(source, trimmedRowSeparator, pos))
                    {
                        matrix.add(rowComponents);
                        rowComponents = new ArrayList();
                        continue;
                    }
                    loop = false;
                }
            } else
            {
                CompositeFormat.parseAndIgnoreWhitespace(source, pos);
                if(trimmedRowPrefix.length() != 0 && !CompositeFormat.parseFixedstring(source, trimmedRowPrefix, pos))
                    return null;
            }
            if(loop)
            {
                CompositeFormat.parseAndIgnoreWhitespace(source, pos);
                Number component = CompositeFormat.parseNumber(source, format, pos);
                if(component != null)
                    rowComponents.add(component);
                else
                if(rowComponents.isEmpty())
                {
                    loop = false;
                } else
                {
                    pos.setIndex(initialIndex);
                    return null;
                }
            }
        } while(true);
        if(!rowComponents.isEmpty())
            matrix.add(rowComponents);
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if(!CompositeFormat.parseFixedstring(source, trimmedSuffix, pos))
            return null;
        if(matrix.isEmpty())
        {
            pos.setIndex(initialIndex);
            return null;
        }
        double data[][] = new double[matrix.size()][];
        int row = 0;
        for(Iterator i$ = matrix.iterator(); i$.hasNext();)
        {
            List rowList = (List)i$.next();
            data[row] = new double[rowList.size()];
            for(int i = 0; i < rowList.size(); i++)
                data[row][i] = ((Number)rowList.get(i)).doubleValue();

            row++;
        }

        return MatrixUtils.createRealMatrix(data);
    }

    private static final String DEFAULT_PREFIX = "{";
    private static final String DEFAULT_SUFFIX = "}";
    private static final String DEFAULT_ROW_PREFIX = "{";
    private static final String DEFAULT_ROW_SUFFIX = "}";
    private static final String DEFAULT_ROW_SEPARATOR = ",";
    private static final String DEFAULT_COLUMN_SEPARATOR = ",";
    private final String prefix;
    private final String suffix;
    private final String rowPrefix;
    private final String rowSuffix;
    private final String rowSeparator;
    private final String columnSeparator;
    private final NumberFormat format;
}
