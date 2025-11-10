// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalizedFormats.java

package org.apache.commons.math3.exception.util;

import java.util.*;

// Referenced classes of package org.apache.commons.math3.exception.util:
//            Localizable

public final class LocalizedFormats extends Enum
    implements Localizable
{

    public static LocalizedFormats[] values()
    {
        return (LocalizedFormats[])$VALUES.clone();
    }

    public static LocalizedFormats valueOf(String name)
    {
        return (LocalizedFormats)Enum.valueOf(org/apache/commons/math3/exception/util/LocalizedFormats, name);
    }

    private LocalizedFormats(String s, int i, String sourceFormat)
    {
        super(s, i);
        this.sourceFormat = sourceFormat;
    }

    public String getSourceString()
    {
        return sourceFormat;
    }

    public String getLocalizedString(Locale locale)
    {
        try
        {
            String path = org/apache/commons/math3/exception/util/LocalizedFormats.getName().replaceAll("\\.", "/");
            ResourceBundle bundle = ResourceBundle.getBundle((new StringBuilder()).append("assets/").append(path).toString(), locale);
            if(bundle.getLocale().getLanguage().equals(locale.getLanguage()))
                return bundle.getString(toString());
        }
        catch(MissingResourceException mre) { }
        return sourceFormat;
    }

    public static final LocalizedFormats ARGUMENT_OUTSIDE_DOMAIN;
    public static final LocalizedFormats ARRAY_SIZE_EXCEEDS_MAX_VARIABLES;
    public static final LocalizedFormats ARRAY_SIZES_SHOULD_HAVE_DIFFERENCE_1;
    public static final LocalizedFormats ARRAY_SUMS_TO_ZERO;
    public static final LocalizedFormats ASSYMETRIC_EIGEN_NOT_SUPPORTED;
    public static final LocalizedFormats AT_LEAST_ONE_COLUMN;
    public static final LocalizedFormats AT_LEAST_ONE_ROW;
    public static final LocalizedFormats BANDWIDTH;
    public static final LocalizedFormats BESSEL_FUNCTION_BAD_ARGUMENT;
    public static final LocalizedFormats BESSEL_FUNCTION_FAILED_CONVERGENCE;
    public static final LocalizedFormats BINOMIAL_INVALID_PARAMETERS_ORDER;
    public static final LocalizedFormats BINOMIAL_NEGATIVE_PARAMETER;
    public static final LocalizedFormats CANNOT_CLEAR_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS;
    public static final LocalizedFormats CANNOT_COMPUTE_0TH_ROOT_OF_UNITY;
    public static final LocalizedFormats CANNOT_COMPUTE_BETA_DENSITY_AT_0_FOR_SOME_ALPHA;
    public static final LocalizedFormats CANNOT_COMPUTE_BETA_DENSITY_AT_1_FOR_SOME_BETA;
    public static final LocalizedFormats CANNOT_COMPUTE_NTH_ROOT_FOR_NEGATIVE_N;
    public static final LocalizedFormats CANNOT_DISCARD_NEGATIVE_NUMBER_OF_ELEMENTS;
    public static final LocalizedFormats CANNOT_FORMAT_INSTANCE_AS_3D_VECTOR;
    public static final LocalizedFormats CANNOT_FORMAT_INSTANCE_AS_COMPLEX;
    public static final LocalizedFormats CANNOT_FORMAT_INSTANCE_AS_REAL_VECTOR;
    public static final LocalizedFormats CANNOT_FORMAT_OBJECT_TO_FRACTION;
    public static final LocalizedFormats CANNOT_INCREMENT_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS;
    public static final LocalizedFormats CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR;
    public static final LocalizedFormats CANNOT_RETRIEVE_AT_NEGATIVE_INDEX;
    public static final LocalizedFormats CANNOT_SET_AT_NEGATIVE_INDEX;
    public static final LocalizedFormats CANNOT_SUBSTITUTE_ELEMENT_FROM_EMPTY_ARRAY;
    public static final LocalizedFormats CANNOT_TRANSFORM_TO_DOUBLE;
    public static final LocalizedFormats CARDAN_ANGLES_SINGULARITY;
    public static final LocalizedFormats CLASS_DOESNT_IMPLEMENT_COMPARABLE;
    public static final LocalizedFormats CLOSEST_ORTHOGONAL_MATRIX_HAS_NEGATIVE_DETERMINANT;
    public static final LocalizedFormats COLUMN_INDEX_OUT_OF_RANGE;
    public static final LocalizedFormats COLUMN_INDEX;
    public static final LocalizedFormats CONSTRAINT;
    public static final LocalizedFormats CONTINUED_FRACTION_INFINITY_DIVERGENCE;
    public static final LocalizedFormats CONTINUED_FRACTION_NAN_DIVERGENCE;
    public static final LocalizedFormats CONTRACTION_CRITERIA_SMALLER_THAN_EXPANSION_FACTOR;
    public static final LocalizedFormats CONTRACTION_CRITERIA_SMALLER_THAN_ONE;
    public static final LocalizedFormats CONVERGENCE_FAILED;
    public static final LocalizedFormats CROSSING_BOUNDARY_LOOPS;
    public static final LocalizedFormats CROSSOVER_RATE;
    public static final LocalizedFormats CUMULATIVE_PROBABILITY_RETURNED_NAN;
    public static final LocalizedFormats DIFFERENT_ROWS_LENGTHS;
    public static final LocalizedFormats DIFFERENT_ORIG_AND_PERMUTED_DATA;
    public static final LocalizedFormats DIGEST_NOT_INITIALIZED;
    public static final LocalizedFormats DIMENSIONS_MISMATCH_2x2;
    public static final LocalizedFormats DIMENSIONS_MISMATCH_SIMPLE;
    public static final LocalizedFormats DIMENSIONS_MISMATCH;
    public static final LocalizedFormats DISCRETE_CUMULATIVE_PROBABILITY_RETURNED_NAN;
    public static final LocalizedFormats DISTRIBUTION_NOT_LOADED;
    public static final LocalizedFormats DUPLICATED_ABSCISSA_DIVISION_BY_ZERO;
    public static final LocalizedFormats ELITISM_RATE;
    public static final LocalizedFormats EMPTY_CLUSTER_IN_K_MEANS;
    public static final LocalizedFormats EMPTY_INTERPOLATION_SAMPLE;
    public static final LocalizedFormats EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY;
    public static final LocalizedFormats EMPTY_SELECTED_COLUMN_INDEX_ARRAY;
    public static final LocalizedFormats EMPTY_SELECTED_ROW_INDEX_ARRAY;
    public static final LocalizedFormats EMPTY_STRING_FOR_IMAGINARY_CHARACTER;
    public static final LocalizedFormats ENDPOINTS_NOT_AN_INTERVAL;
    public static final LocalizedFormats EQUAL_VERTICES_IN_SIMPLEX;
    public static final LocalizedFormats EULER_ANGLES_SINGULARITY;
    public static final LocalizedFormats EVALUATION;
    public static final LocalizedFormats EXPANSION_FACTOR_SMALLER_THAN_ONE;
    public static final LocalizedFormats FACTORIAL_NEGATIVE_PARAMETER;
    public static final LocalizedFormats FAILED_BRACKETING;
    public static final LocalizedFormats FAILED_FRACTION_CONVERSION;
    public static final LocalizedFormats FIRST_COLUMNS_NOT_INITIALIZED_YET;
    public static final LocalizedFormats FIRST_ELEMENT_NOT_ZERO;
    public static final LocalizedFormats FIRST_ROWS_NOT_INITIALIZED_YET;
    public static final LocalizedFormats FRACTION_CONVERSION_OVERFLOW;
    public static final LocalizedFormats FUNCTION_NOT_DIFFERENTIABLE;
    public static final LocalizedFormats FUNCTION_NOT_POLYNOMIAL;
    public static final LocalizedFormats GCD_OVERFLOW_32_BITS;
    public static final LocalizedFormats GCD_OVERFLOW_64_BITS;
    public static final LocalizedFormats HOLE_BETWEEN_MODELS_TIME_RANGES;
    public static final LocalizedFormats ILL_CONDITIONED_OPERATOR;
    public static final LocalizedFormats INCONSISTENT_STATE_AT_2_PI_WRAPPING;
    public static final LocalizedFormats INDEX_LARGER_THAN_MAX;
    public static final LocalizedFormats INDEX_NOT_POSITIVE;
    public static final LocalizedFormats INDEX_OUT_OF_RANGE;
    public static final LocalizedFormats INDEX;
    public static final LocalizedFormats NOT_FINITE_NUMBER;
    public static final LocalizedFormats INFINITE_BOUND;
    public static final LocalizedFormats ARRAY_ELEMENT;
    public static final LocalizedFormats INFINITE_ARRAY_ELEMENT;
    public static final LocalizedFormats INFINITE_VALUE_CONVERSION;
    public static final LocalizedFormats INITIAL_CAPACITY_NOT_POSITIVE;
    public static final LocalizedFormats INITIAL_COLUMN_AFTER_FINAL_COLUMN;
    public static final LocalizedFormats INITIAL_ROW_AFTER_FINAL_ROW;
    /**
     * @deprecated Field INPUT_DATA_FROM_UNSUPPORTED_DATASOURCE is deprecated
     */
    public static final LocalizedFormats INPUT_DATA_FROM_UNSUPPORTED_DATASOURCE;
    public static final LocalizedFormats INSTANCES_NOT_COMPARABLE_TO_EXISTING_VALUES;
    public static final LocalizedFormats INSUFFICIENT_DATA;
    public static final LocalizedFormats INSUFFICIENT_DATA_FOR_T_STATISTIC;
    public static final LocalizedFormats INSUFFICIENT_DIMENSION;
    public static final LocalizedFormats DIMENSION;
    public static final LocalizedFormats INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE;
    public static final LocalizedFormats INSUFFICIENT_ROWS_AND_COLUMNS;
    public static final LocalizedFormats INTEGRATION_METHOD_NEEDS_AT_LEAST_TWO_PREVIOUS_POINTS;
    public static final LocalizedFormats INTERNAL_ERROR;
    public static final LocalizedFormats INVALID_BINARY_DIGIT;
    public static final LocalizedFormats INVALID_BINARY_CHROMOSOME;
    public static final LocalizedFormats INVALID_BRACKETING_PARAMETERS;
    public static final LocalizedFormats INVALID_FIXED_LENGTH_CHROMOSOME;
    public static final LocalizedFormats INVALID_IMPLEMENTATION;
    public static final LocalizedFormats INVALID_INTERVAL_INITIAL_VALUE_PARAMETERS;
    public static final LocalizedFormats INVALID_ITERATIONS_LIMITS;
    public static final LocalizedFormats INVALID_MAX_ITERATIONS;
    public static final LocalizedFormats NOT_ENOUGH_DATA_REGRESSION;
    public static final LocalizedFormats INVALID_REGRESSION_ARRAY;
    public static final LocalizedFormats INVALID_REGRESSION_OBSERVATION;
    public static final LocalizedFormats INVALID_ROUNDING_METHOD;
    public static final LocalizedFormats ITERATOR_EXHAUSTED;
    public static final LocalizedFormats ITERATIONS;
    public static final LocalizedFormats LCM_OVERFLOW_32_BITS;
    public static final LocalizedFormats LCM_OVERFLOW_64_BITS;
    public static final LocalizedFormats LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE;
    public static final LocalizedFormats LOESS_EXPECTS_AT_LEAST_ONE_POINT;
    public static final LocalizedFormats LOWER_BOUND_NOT_BELOW_UPPER_BOUND;
    public static final LocalizedFormats LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT;
    public static final LocalizedFormats MAP_MODIFIED_WHILE_ITERATING;
    public static final LocalizedFormats EVALUATIONS;
    public static final LocalizedFormats MAX_COUNT_EXCEEDED;
    public static final LocalizedFormats MAX_ITERATIONS_EXCEEDED;
    public static final LocalizedFormats MINIMAL_STEPSIZE_REACHED_DURING_INTEGRATION;
    public static final LocalizedFormats MISMATCHED_LOESS_ABSCISSA_ORDINATE_ARRAYS;
    public static final LocalizedFormats MUTATION_RATE;
    public static final LocalizedFormats NAN_ELEMENT_AT_INDEX;
    public static final LocalizedFormats NAN_VALUE_CONVERSION;
    public static final LocalizedFormats NEGATIVE_BRIGHTNESS_EXPONENT;
    public static final LocalizedFormats NEGATIVE_COMPLEX_MODULE;
    public static final LocalizedFormats NEGATIVE_ELEMENT_AT_2D_INDEX;
    public static final LocalizedFormats NEGATIVE_ELEMENT_AT_INDEX;
    public static final LocalizedFormats NEGATIVE_NUMBER_OF_SUCCESSES;
    public static final LocalizedFormats NUMBER_OF_SUCCESSES;
    public static final LocalizedFormats NEGATIVE_NUMBER_OF_TRIALS;
    public static final LocalizedFormats NUMBER_OF_INTERPOLATION_POINTS;
    public static final LocalizedFormats NUMBER_OF_TRIALS;
    public static final LocalizedFormats NOT_CONVEX;
    public static final LocalizedFormats ROBUSTNESS_ITERATIONS;
    public static final LocalizedFormats START_POSITION;
    public static final LocalizedFormats NON_CONVERGENT_CONTINUED_FRACTION;
    public static final LocalizedFormats NON_INVERTIBLE_TRANSFORM;
    public static final LocalizedFormats NON_POSITIVE_MICROSPHERE_ELEMENTS;
    public static final LocalizedFormats NON_POSITIVE_POLYNOMIAL_DEGREE;
    public static final LocalizedFormats NON_REAL_FINITE_ABSCISSA;
    public static final LocalizedFormats NON_REAL_FINITE_ORDINATE;
    public static final LocalizedFormats NON_REAL_FINITE_WEIGHT;
    public static final LocalizedFormats NON_SQUARE_MATRIX;
    public static final LocalizedFormats NORM;
    public static final LocalizedFormats NORMALIZE_INFINITE;
    public static final LocalizedFormats NORMALIZE_NAN;
    public static final LocalizedFormats NOT_ADDITION_COMPATIBLE_MATRICES;
    public static final LocalizedFormats NOT_DECREASING_NUMBER_OF_POINTS;
    public static final LocalizedFormats NOT_DECREASING_SEQUENCE;
    public static final LocalizedFormats NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS;
    public static final LocalizedFormats NOT_ENOUGH_POINTS_IN_SPLINE_PARTITION;
    public static final LocalizedFormats NOT_INCREASING_NUMBER_OF_POINTS;
    public static final LocalizedFormats NOT_INCREASING_SEQUENCE;
    public static final LocalizedFormats NOT_MULTIPLICATION_COMPATIBLE_MATRICES;
    public static final LocalizedFormats NOT_POSITIVE_DEFINITE_MATRIX;
    public static final LocalizedFormats NON_POSITIVE_DEFINITE_MATRIX;
    public static final LocalizedFormats NON_POSITIVE_DEFINITE_OPERATOR;
    public static final LocalizedFormats NON_SELF_ADJOINT_OPERATOR;
    public static final LocalizedFormats NON_SQUARE_OPERATOR;
    public static final LocalizedFormats DEGREES_OF_FREEDOM;
    public static final LocalizedFormats NOT_POSITIVE_DEGREES_OF_FREEDOM;
    public static final LocalizedFormats NOT_POSITIVE_ELEMENT_AT_INDEX;
    public static final LocalizedFormats NOT_POSITIVE_EXPONENT;
    public static final LocalizedFormats NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE;
    public static final LocalizedFormats BASE;
    public static final LocalizedFormats EXPONENT;
    public static final LocalizedFormats NOT_POSITIVE_LENGTH;
    public static final LocalizedFormats LENGTH;
    public static final LocalizedFormats NOT_POSITIVE_MEAN;
    public static final LocalizedFormats MEAN;
    public static final LocalizedFormats NOT_POSITIVE_NUMBER_OF_SAMPLES;
    public static final LocalizedFormats NUMBER_OF_SAMPLES;
    public static final LocalizedFormats NOT_POSITIVE_PERMUTATION;
    public static final LocalizedFormats PERMUTATION_SIZE;
    public static final LocalizedFormats NOT_POSITIVE_POISSON_MEAN;
    public static final LocalizedFormats NOT_POSITIVE_POPULATION_SIZE;
    public static final LocalizedFormats POPULATION_SIZE;
    public static final LocalizedFormats NOT_POSITIVE_ROW_DIMENSION;
    public static final LocalizedFormats NOT_POSITIVE_SAMPLE_SIZE;
    public static final LocalizedFormats NOT_POSITIVE_SCALE;
    public static final LocalizedFormats SCALE;
    public static final LocalizedFormats NOT_POSITIVE_SHAPE;
    public static final LocalizedFormats SHAPE;
    public static final LocalizedFormats NOT_POSITIVE_STANDARD_DEVIATION;
    public static final LocalizedFormats STANDARD_DEVIATION;
    public static final LocalizedFormats NOT_POSITIVE_UPPER_BOUND;
    public static final LocalizedFormats NOT_POSITIVE_WINDOW_SIZE;
    public static final LocalizedFormats NOT_POWER_OF_TWO;
    public static final LocalizedFormats NOT_POWER_OF_TWO_CONSIDER_PADDING;
    public static final LocalizedFormats NOT_POWER_OF_TWO_PLUS_ONE;
    public static final LocalizedFormats NOT_STRICTLY_DECREASING_NUMBER_OF_POINTS;
    public static final LocalizedFormats NOT_STRICTLY_DECREASING_SEQUENCE;
    public static final LocalizedFormats NOT_STRICTLY_INCREASING_KNOT_VALUES;
    public static final LocalizedFormats NOT_STRICTLY_INCREASING_NUMBER_OF_POINTS;
    public static final LocalizedFormats NOT_STRICTLY_INCREASING_SEQUENCE;
    public static final LocalizedFormats NOT_SUBTRACTION_COMPATIBLE_MATRICES;
    public static final LocalizedFormats NOT_SUPPORTED_IN_DIMENSION_N;
    public static final LocalizedFormats NOT_SYMMETRIC_MATRIX;
    public static final LocalizedFormats NON_SYMMETRIC_MATRIX;
    public static final LocalizedFormats NO_BIN_SELECTED;
    public static final LocalizedFormats NO_CONVERGENCE_WITH_ANY_START_POINT;
    public static final LocalizedFormats NO_DATA;
    public static final LocalizedFormats NO_DEGREES_OF_FREEDOM;
    public static final LocalizedFormats NO_DENSITY_FOR_THIS_DISTRIBUTION;
    public static final LocalizedFormats NO_FEASIBLE_SOLUTION;
    public static final LocalizedFormats NO_OPTIMUM_COMPUTED_YET;
    public static final LocalizedFormats NO_REGRESSORS;
    public static final LocalizedFormats NO_RESULT_AVAILABLE;
    public static final LocalizedFormats NO_SUCH_MATRIX_ENTRY;
    public static final LocalizedFormats NAN_NOT_ALLOWED;
    public static final LocalizedFormats NULL_NOT_ALLOWED;
    public static final LocalizedFormats ARRAY_ZERO_LENGTH_OR_NULL_NOT_ALLOWED;
    public static final LocalizedFormats COVARIANCE_MATRIX;
    public static final LocalizedFormats DENOMINATOR;
    public static final LocalizedFormats DENOMINATOR_FORMAT;
    public static final LocalizedFormats FRACTION;
    public static final LocalizedFormats FUNCTION;
    public static final LocalizedFormats IMAGINARY_FORMAT;
    public static final LocalizedFormats INPUT_ARRAY;
    public static final LocalizedFormats NUMERATOR;
    public static final LocalizedFormats NUMERATOR_FORMAT;
    public static final LocalizedFormats OBJECT_TRANSFORMATION;
    public static final LocalizedFormats REAL_FORMAT;
    public static final LocalizedFormats WHOLE_FORMAT;
    public static final LocalizedFormats NUMBER_TOO_LARGE;
    public static final LocalizedFormats NUMBER_TOO_SMALL;
    public static final LocalizedFormats NUMBER_TOO_LARGE_BOUND_EXCLUDED;
    public static final LocalizedFormats NUMBER_TOO_SMALL_BOUND_EXCLUDED;
    public static final LocalizedFormats NUMBER_OF_SUCCESS_LARGER_THAN_POPULATION_SIZE;
    public static final LocalizedFormats NUMERATOR_OVERFLOW_AFTER_MULTIPLY;
    public static final LocalizedFormats N_POINTS_GAUSS_LEGENDRE_INTEGRATOR_NOT_SUPPORTED;
    public static final LocalizedFormats OBSERVED_COUNTS_ALL_ZERO;
    public static final LocalizedFormats OBSERVED_COUNTS_BOTTH_ZERO_FOR_ENTRY;
    public static final LocalizedFormats BOBYQA_BOUND_DIFFERENCE_CONDITION;
    public static final LocalizedFormats OUT_OF_BOUNDS_QUANTILE_VALUE;
    public static final LocalizedFormats OUT_OF_BOUNDS_CONFIDENCE_LEVEL;
    public static final LocalizedFormats OUT_OF_BOUND_SIGNIFICANCE_LEVEL;
    public static final LocalizedFormats SIGNIFICANCE_LEVEL;
    public static final LocalizedFormats OUT_OF_ORDER_ABSCISSA_ARRAY;
    public static final LocalizedFormats OUT_OF_RANGE_ROOT_OF_UNITY_INDEX;
    public static final LocalizedFormats OUT_OF_RANGE;
    public static final LocalizedFormats OUT_OF_RANGE_SIMPLE;
    public static final LocalizedFormats OUT_OF_RANGE_LEFT;
    public static final LocalizedFormats OUT_OF_RANGE_RIGHT;
    public static final LocalizedFormats OUTLINE_BOUNDARY_LOOP_OPEN;
    public static final LocalizedFormats OVERFLOW;
    public static final LocalizedFormats OVERFLOW_IN_FRACTION;
    public static final LocalizedFormats OVERFLOW_IN_ADDITION;
    public static final LocalizedFormats OVERFLOW_IN_SUBTRACTION;
    public static final LocalizedFormats OVERFLOW_IN_MULTIPLICATION;
    public static final LocalizedFormats PERCENTILE_IMPLEMENTATION_CANNOT_ACCESS_METHOD;
    public static final LocalizedFormats PERCENTILE_IMPLEMENTATION_UNSUPPORTED_METHOD;
    public static final LocalizedFormats PERMUTATION_EXCEEDS_N;
    public static final LocalizedFormats POLYNOMIAL;
    public static final LocalizedFormats POLYNOMIAL_INTERPOLANTS_MISMATCH_SEGMENTS;
    public static final LocalizedFormats POPULATION_LIMIT_NOT_POSITIVE;
    public static final LocalizedFormats POWER_NEGATIVE_PARAMETERS;
    public static final LocalizedFormats PROPAGATION_DIRECTION_MISMATCH;
    public static final LocalizedFormats RANDOMKEY_MUTATION_WRONG_CLASS;
    public static final LocalizedFormats ROOTS_OF_UNITY_NOT_COMPUTED_YET;
    public static final LocalizedFormats ROTATION_MATRIX_DIMENSIONS;
    public static final LocalizedFormats ROW_INDEX_OUT_OF_RANGE;
    public static final LocalizedFormats ROW_INDEX;
    public static final LocalizedFormats SAME_SIGN_AT_ENDPOINTS;
    public static final LocalizedFormats SAMPLE_SIZE_EXCEEDS_COLLECTION_SIZE;
    public static final LocalizedFormats SAMPLE_SIZE_LARGER_THAN_POPULATION_SIZE;
    public static final LocalizedFormats SIMPLEX_NEED_ONE_POINT;
    public static final LocalizedFormats SIMPLE_MESSAGE;
    public static final LocalizedFormats SINGULAR_MATRIX;
    public static final LocalizedFormats SINGULAR_OPERATOR;
    public static final LocalizedFormats SUBARRAY_ENDS_AFTER_ARRAY_END;
    public static final LocalizedFormats TOO_LARGE_CUTOFF_SINGULAR_VALUE;
    public static final LocalizedFormats TOO_LARGE_TOURNAMENT_ARITY;
    public static final LocalizedFormats TOO_MANY_ELEMENTS_TO_DISCARD_FROM_ARRAY;
    public static final LocalizedFormats TOO_MANY_REGRESSORS;
    public static final LocalizedFormats TOO_SMALL_COST_RELATIVE_TOLERANCE;
    public static final LocalizedFormats TOO_SMALL_INTEGRATION_INTERVAL;
    public static final LocalizedFormats TOO_SMALL_ORTHOGONALITY_TOLERANCE;
    public static final LocalizedFormats TOO_SMALL_PARAMETERS_RELATIVE_TOLERANCE;
    public static final LocalizedFormats TRUST_REGION_STEP_FAILED;
    public static final LocalizedFormats TWO_OR_MORE_CATEGORIES_REQUIRED;
    public static final LocalizedFormats TWO_OR_MORE_VALUES_IN_CATEGORY_REQUIRED;
    public static final LocalizedFormats UNABLE_TO_BRACKET_OPTIMUM_IN_LINE_SEARCH;
    public static final LocalizedFormats UNABLE_TO_COMPUTE_COVARIANCE_SINGULAR_PROBLEM;
    public static final LocalizedFormats UNABLE_TO_FIRST_GUESS_HARMONIC_COEFFICIENTS;
    public static final LocalizedFormats UNABLE_TO_ORTHOGONOLIZE_MATRIX;
    public static final LocalizedFormats UNABLE_TO_PERFORM_QR_DECOMPOSITION_ON_JACOBIAN;
    public static final LocalizedFormats UNABLE_TO_SOLVE_SINGULAR_PROBLEM;
    public static final LocalizedFormats UNBOUNDED_SOLUTION;
    public static final LocalizedFormats UNKNOWN_MODE;
    public static final LocalizedFormats UNKNOWN_PARAMETER;
    public static final LocalizedFormats UNMATCHED_ODE_IN_EXPANDED_SET;
    public static final LocalizedFormats CANNOT_PARSE_AS_TYPE;
    public static final LocalizedFormats CANNOT_PARSE;
    public static final LocalizedFormats UNPARSEABLE_3D_VECTOR;
    public static final LocalizedFormats UNPARSEABLE_COMPLEX_NUMBER;
    public static final LocalizedFormats UNPARSEABLE_REAL_VECTOR;
    public static final LocalizedFormats UNSUPPORTED_EXPANSION_MODE;
    public static final LocalizedFormats UNSUPPORTED_OPERATION;
    public static final LocalizedFormats ARITHMETIC_EXCEPTION;
    public static final LocalizedFormats ILLEGAL_STATE;
    public static final LocalizedFormats USER_EXCEPTION;
    public static final LocalizedFormats URL_CONTAINS_NO_DATA;
    public static final LocalizedFormats VALUES_ADDED_BEFORE_CONFIGURING_STATISTIC;
    public static final LocalizedFormats VECTOR_LENGTH_MISMATCH;
    public static final LocalizedFormats VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT;
    public static final LocalizedFormats WEIGHT_AT_LEAST_ONE_NON_ZERO;
    public static final LocalizedFormats WRONG_BLOCK_LENGTH;
    public static final LocalizedFormats WRONG_NUMBER_OF_POINTS;
    public static final LocalizedFormats NUMBER_OF_POINTS;
    public static final LocalizedFormats ZERO_DENOMINATOR;
    public static final LocalizedFormats ZERO_DENOMINATOR_IN_FRACTION;
    public static final LocalizedFormats ZERO_FRACTION_TO_DIVIDE_BY;
    public static final LocalizedFormats ZERO_NORM;
    public static final LocalizedFormats ZERO_NORM_FOR_ROTATION_AXIS;
    public static final LocalizedFormats ZERO_NORM_FOR_ROTATION_DEFINING_VECTOR;
    public static final LocalizedFormats ZERO_NOT_ALLOWED;
    private final String sourceFormat;
    private static final LocalizedFormats $VALUES[];

    static 
    {
        ARGUMENT_OUTSIDE_DOMAIN = new LocalizedFormats("ARGUMENT_OUTSIDE_DOMAIN", 0, "Argument {0} outside domain [{1} ; {2}]");
        ARRAY_SIZE_EXCEEDS_MAX_VARIABLES = new LocalizedFormats("ARRAY_SIZE_EXCEEDS_MAX_VARIABLES", 1, "array size cannot be greater than {0}");
        ARRAY_SIZES_SHOULD_HAVE_DIFFERENCE_1 = new LocalizedFormats("ARRAY_SIZES_SHOULD_HAVE_DIFFERENCE_1", 2, "array sizes should have difference 1 ({0} != {1} + 1)");
        ARRAY_SUMS_TO_ZERO = new LocalizedFormats("ARRAY_SUMS_TO_ZERO", 3, "array sums to zero");
        ASSYMETRIC_EIGEN_NOT_SUPPORTED = new LocalizedFormats("ASSYMETRIC_EIGEN_NOT_SUPPORTED", 4, "eigen decomposition of assymetric matrices not supported yet");
        AT_LEAST_ONE_COLUMN = new LocalizedFormats("AT_LEAST_ONE_COLUMN", 5, "matrix must have at least one column");
        AT_LEAST_ONE_ROW = new LocalizedFormats("AT_LEAST_ONE_ROW", 6, "matrix must have at least one row");
        BANDWIDTH = new LocalizedFormats("BANDWIDTH", 7, "bandwidth ({0})");
        BESSEL_FUNCTION_BAD_ARGUMENT = new LocalizedFormats("BESSEL_FUNCTION_BAD_ARGUMENT", 8, "Bessel function of order {0} cannot be computed for x = {1}");
        BESSEL_FUNCTION_FAILED_CONVERGENCE = new LocalizedFormats("BESSEL_FUNCTION_FAILED_CONVERGENCE", 9, "Bessel function of order {0} failed to converge for x = {1}");
        BINOMIAL_INVALID_PARAMETERS_ORDER = new LocalizedFormats("BINOMIAL_INVALID_PARAMETERS_ORDER", 10, "must have n >= k for binomial coefficient (n, k), got k = {0}, n = {1}");
        BINOMIAL_NEGATIVE_PARAMETER = new LocalizedFormats("BINOMIAL_NEGATIVE_PARAMETER", 11, "must have n >= 0 for binomial coefficient (n, k), got n = {0}");
        CANNOT_CLEAR_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS = new LocalizedFormats("CANNOT_CLEAR_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS", 12, "statistics constructed from external moments cannot be cleared");
        CANNOT_COMPUTE_0TH_ROOT_OF_UNITY = new LocalizedFormats("CANNOT_COMPUTE_0TH_ROOT_OF_UNITY", 13, "cannot compute 0-th root of unity, indefinite result");
        CANNOT_COMPUTE_BETA_DENSITY_AT_0_FOR_SOME_ALPHA = new LocalizedFormats("CANNOT_COMPUTE_BETA_DENSITY_AT_0_FOR_SOME_ALPHA", 14, "cannot compute beta density at 0 when alpha = {0,number}");
        CANNOT_COMPUTE_BETA_DENSITY_AT_1_FOR_SOME_BETA = new LocalizedFormats("CANNOT_COMPUTE_BETA_DENSITY_AT_1_FOR_SOME_BETA", 15, "cannot compute beta density at 1 when beta = %.3g");
        CANNOT_COMPUTE_NTH_ROOT_FOR_NEGATIVE_N = new LocalizedFormats("CANNOT_COMPUTE_NTH_ROOT_FOR_NEGATIVE_N", 16, "cannot compute nth root for null or negative n: {0}");
        CANNOT_DISCARD_NEGATIVE_NUMBER_OF_ELEMENTS = new LocalizedFormats("CANNOT_DISCARD_NEGATIVE_NUMBER_OF_ELEMENTS", 17, "cannot discard a negative number of elements ({0})");
        CANNOT_FORMAT_INSTANCE_AS_3D_VECTOR = new LocalizedFormats("CANNOT_FORMAT_INSTANCE_AS_3D_VECTOR", 18, "cannot format a {0} instance as a 3D vector");
        CANNOT_FORMAT_INSTANCE_AS_COMPLEX = new LocalizedFormats("CANNOT_FORMAT_INSTANCE_AS_COMPLEX", 19, "cannot format a {0} instance as a complex number");
        CANNOT_FORMAT_INSTANCE_AS_REAL_VECTOR = new LocalizedFormats("CANNOT_FORMAT_INSTANCE_AS_REAL_VECTOR", 20, "cannot format a {0} instance as a real vector");
        CANNOT_FORMAT_OBJECT_TO_FRACTION = new LocalizedFormats("CANNOT_FORMAT_OBJECT_TO_FRACTION", 21, "cannot format given object as a fraction number");
        CANNOT_INCREMENT_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS = new LocalizedFormats("CANNOT_INCREMENT_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS", 22, "statistics constructed from external moments cannot be incremented");
        CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR = new LocalizedFormats("CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR", 23, "cannot normalize a zero norm vector");
        CANNOT_RETRIEVE_AT_NEGATIVE_INDEX = new LocalizedFormats("CANNOT_RETRIEVE_AT_NEGATIVE_INDEX", 24, "elements cannot be retrieved from a negative array index {0}");
        CANNOT_SET_AT_NEGATIVE_INDEX = new LocalizedFormats("CANNOT_SET_AT_NEGATIVE_INDEX", 25, "cannot set an element at a negative index {0}");
        CANNOT_SUBSTITUTE_ELEMENT_FROM_EMPTY_ARRAY = new LocalizedFormats("CANNOT_SUBSTITUTE_ELEMENT_FROM_EMPTY_ARRAY", 26, "cannot substitute an element from an empty array");
        CANNOT_TRANSFORM_TO_DOUBLE = new LocalizedFormats("CANNOT_TRANSFORM_TO_DOUBLE", 27, "Conversion Exception in Transformation: {0}");
        CARDAN_ANGLES_SINGULARITY = new LocalizedFormats("CARDAN_ANGLES_SINGULARITY", 28, "Cardan angles singularity");
        CLASS_DOESNT_IMPLEMENT_COMPARABLE = new LocalizedFormats("CLASS_DOESNT_IMPLEMENT_COMPARABLE", 29, "class ({0}) does not implement Comparable");
        CLOSEST_ORTHOGONAL_MATRIX_HAS_NEGATIVE_DETERMINANT = new LocalizedFormats("CLOSEST_ORTHOGONAL_MATRIX_HAS_NEGATIVE_DETERMINANT", 30, "the closest orthogonal matrix has a negative determinant {0}");
        COLUMN_INDEX_OUT_OF_RANGE = new LocalizedFormats("COLUMN_INDEX_OUT_OF_RANGE", 31, "column index {0} out of allowed range [{1}, {2}]");
        COLUMN_INDEX = new LocalizedFormats("COLUMN_INDEX", 32, "column index ({0})");
        CONSTRAINT = new LocalizedFormats("CONSTRAINT", 33, "constraint");
        CONTINUED_FRACTION_INFINITY_DIVERGENCE = new LocalizedFormats("CONTINUED_FRACTION_INFINITY_DIVERGENCE", 34, "Continued fraction convergents diverged to +/- infinity for value {0}");
        CONTINUED_FRACTION_NAN_DIVERGENCE = new LocalizedFormats("CONTINUED_FRACTION_NAN_DIVERGENCE", 35, "Continued fraction diverged to NaN for value {0}");
        CONTRACTION_CRITERIA_SMALLER_THAN_EXPANSION_FACTOR = new LocalizedFormats("CONTRACTION_CRITERIA_SMALLER_THAN_EXPANSION_FACTOR", 36, "contraction criteria ({0}) smaller than the expansion factor ({1}).  This would lead to a never ending loop of expansion and contraction as a newly expanded internal storage array would immediately satisfy the criteria for contraction.");
        CONTRACTION_CRITERIA_SMALLER_THAN_ONE = new LocalizedFormats("CONTRACTION_CRITERIA_SMALLER_THAN_ONE", 37, "contraction criteria smaller than one ({0}).  This would lead to a never ending loop of expansion and contraction as an internal storage array length equal to the number of elements would satisfy the contraction criteria.");
        CONVERGENCE_FAILED = new LocalizedFormats("CONVERGENCE_FAILED", 38, "convergence failed");
        CROSSING_BOUNDARY_LOOPS = new LocalizedFormats("CROSSING_BOUNDARY_LOOPS", 39, "some outline boundary loops cross each other");
        CROSSOVER_RATE = new LocalizedFormats("CROSSOVER_RATE", 40, "crossover rate ({0})");
        CUMULATIVE_PROBABILITY_RETURNED_NAN = new LocalizedFormats("CUMULATIVE_PROBABILITY_RETURNED_NAN", 41, "Cumulative probability function returned NaN for argument {0} p = {1}");
        DIFFERENT_ROWS_LENGTHS = new LocalizedFormats("DIFFERENT_ROWS_LENGTHS", 42, "some rows have length {0} while others have length {1}");
        DIFFERENT_ORIG_AND_PERMUTED_DATA = new LocalizedFormats("DIFFERENT_ORIG_AND_PERMUTED_DATA", 43, "original and permuted data must contain the same elements");
        DIGEST_NOT_INITIALIZED = new LocalizedFormats("DIGEST_NOT_INITIALIZED", 44, "digest not initialized");
        DIMENSIONS_MISMATCH_2x2 = new LocalizedFormats("DIMENSIONS_MISMATCH_2x2", 45, "got {0}x{1} but expected {2}x{3}");
        DIMENSIONS_MISMATCH_SIMPLE = new LocalizedFormats("DIMENSIONS_MISMATCH_SIMPLE", 46, "{0} != {1}");
        DIMENSIONS_MISMATCH = new LocalizedFormats("DIMENSIONS_MISMATCH", 47, "dimensions mismatch");
        DISCRETE_CUMULATIVE_PROBABILITY_RETURNED_NAN = new LocalizedFormats("DISCRETE_CUMULATIVE_PROBABILITY_RETURNED_NAN", 48, "Discrete cumulative probability function returned NaN for argument {0}");
        DISTRIBUTION_NOT_LOADED = new LocalizedFormats("DISTRIBUTION_NOT_LOADED", 49, "distribution not loaded");
        DUPLICATED_ABSCISSA_DIVISION_BY_ZERO = new LocalizedFormats("DUPLICATED_ABSCISSA_DIVISION_BY_ZERO", 50, "duplicated abscissa {0} causes division by zero");
        ELITISM_RATE = new LocalizedFormats("ELITISM_RATE", 51, "elitism rate ({0})");
        EMPTY_CLUSTER_IN_K_MEANS = new LocalizedFormats("EMPTY_CLUSTER_IN_K_MEANS", 52, "empty cluster in k-means");
        EMPTY_INTERPOLATION_SAMPLE = new LocalizedFormats("EMPTY_INTERPOLATION_SAMPLE", 53, "sample for interpolation is empty");
        EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY = new LocalizedFormats("EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY", 54, "empty polynomials coefficients array");
        EMPTY_SELECTED_COLUMN_INDEX_ARRAY = new LocalizedFormats("EMPTY_SELECTED_COLUMN_INDEX_ARRAY", 55, "empty selected column index array");
        EMPTY_SELECTED_ROW_INDEX_ARRAY = new LocalizedFormats("EMPTY_SELECTED_ROW_INDEX_ARRAY", 56, "empty selected row index array");
        EMPTY_STRING_FOR_IMAGINARY_CHARACTER = new LocalizedFormats("EMPTY_STRING_FOR_IMAGINARY_CHARACTER", 57, "empty string for imaginary character");
        ENDPOINTS_NOT_AN_INTERVAL = new LocalizedFormats("ENDPOINTS_NOT_AN_INTERVAL", 58, "endpoints do not specify an interval: [{0}, {1}]");
        EQUAL_VERTICES_IN_SIMPLEX = new LocalizedFormats("EQUAL_VERTICES_IN_SIMPLEX", 59, "equal vertices {0} and {1} in simplex configuration");
        EULER_ANGLES_SINGULARITY = new LocalizedFormats("EULER_ANGLES_SINGULARITY", 60, "Euler angles singularity");
        EVALUATION = new LocalizedFormats("EVALUATION", 61, "evaluation");
        EXPANSION_FACTOR_SMALLER_THAN_ONE = new LocalizedFormats("EXPANSION_FACTOR_SMALLER_THAN_ONE", 62, "expansion factor smaller than one ({0})");
        FACTORIAL_NEGATIVE_PARAMETER = new LocalizedFormats("FACTORIAL_NEGATIVE_PARAMETER", 63, "must have n >= 0 for n!, got n = {0}");
        FAILED_BRACKETING = new LocalizedFormats("FAILED_BRACKETING", 64, "number of iterations={4}, maximum iterations={5}, initial={6}, lower bound={7}, upper bound={8}, final a value={0}, final b value={1}, f(a)={2}, f(b)={3}");
        FAILED_FRACTION_CONVERSION = new LocalizedFormats("FAILED_FRACTION_CONVERSION", 65, "Unable to convert {0} to fraction after {1} iterations");
        FIRST_COLUMNS_NOT_INITIALIZED_YET = new LocalizedFormats("FIRST_COLUMNS_NOT_INITIALIZED_YET", 66, "first {0} columns are not initialized yet");
        FIRST_ELEMENT_NOT_ZERO = new LocalizedFormats("FIRST_ELEMENT_NOT_ZERO", 67, "first element is not 0: {0}");
        FIRST_ROWS_NOT_INITIALIZED_YET = new LocalizedFormats("FIRST_ROWS_NOT_INITIALIZED_YET", 68, "first {0} rows are not initialized yet");
        FRACTION_CONVERSION_OVERFLOW = new LocalizedFormats("FRACTION_CONVERSION_OVERFLOW", 69, "Overflow trying to convert {0} to fraction ({1}/{2})");
        FUNCTION_NOT_DIFFERENTIABLE = new LocalizedFormats("FUNCTION_NOT_DIFFERENTIABLE", 70, "function is not differentiable");
        FUNCTION_NOT_POLYNOMIAL = new LocalizedFormats("FUNCTION_NOT_POLYNOMIAL", 71, "function is not polynomial");
        GCD_OVERFLOW_32_BITS = new LocalizedFormats("GCD_OVERFLOW_32_BITS", 72, "overflow: gcd({0}, {1}) is 2^31");
        GCD_OVERFLOW_64_BITS = new LocalizedFormats("GCD_OVERFLOW_64_BITS", 73, "overflow: gcd({0}, {1}) is 2^63");
        HOLE_BETWEEN_MODELS_TIME_RANGES = new LocalizedFormats("HOLE_BETWEEN_MODELS_TIME_RANGES", 74, "{0} wide hole between models time ranges");
        ILL_CONDITIONED_OPERATOR = new LocalizedFormats("ILL_CONDITIONED_OPERATOR", 75, "condition number {1} is too high ");
        INCONSISTENT_STATE_AT_2_PI_WRAPPING = new LocalizedFormats("INCONSISTENT_STATE_AT_2_PI_WRAPPING", 76, "inconsistent state at 2\u03C0 wrapping");
        INDEX_LARGER_THAN_MAX = new LocalizedFormats("INDEX_LARGER_THAN_MAX", 77, "the index specified: {0} is larger than the current maximal index {1}");
        INDEX_NOT_POSITIVE = new LocalizedFormats("INDEX_NOT_POSITIVE", 78, "index ({0}) is not positive");
        INDEX_OUT_OF_RANGE = new LocalizedFormats("INDEX_OUT_OF_RANGE", 79, "index {0} out of allowed range [{1}, {2}]");
        INDEX = new LocalizedFormats("INDEX", 80, "index ({0})");
        NOT_FINITE_NUMBER = new LocalizedFormats("NOT_FINITE_NUMBER", 81, "{0} is not a finite number");
        INFINITE_BOUND = new LocalizedFormats("INFINITE_BOUND", 82, "interval bounds must be finite");
        ARRAY_ELEMENT = new LocalizedFormats("ARRAY_ELEMENT", 83, "value {0} at index {1}");
        INFINITE_ARRAY_ELEMENT = new LocalizedFormats("INFINITE_ARRAY_ELEMENT", 84, "Array contains an infinite element, {0} at index {1}");
        INFINITE_VALUE_CONVERSION = new LocalizedFormats("INFINITE_VALUE_CONVERSION", 85, "cannot convert infinite value");
        INITIAL_CAPACITY_NOT_POSITIVE = new LocalizedFormats("INITIAL_CAPACITY_NOT_POSITIVE", 86, "initial capacity ({0}) is not positive");
        INITIAL_COLUMN_AFTER_FINAL_COLUMN = new LocalizedFormats("INITIAL_COLUMN_AFTER_FINAL_COLUMN", 87, "initial column {1} after final column {0}");
        INITIAL_ROW_AFTER_FINAL_ROW = new LocalizedFormats("INITIAL_ROW_AFTER_FINAL_ROW", 88, "initial row {1} after final row {0}");
        INPUT_DATA_FROM_UNSUPPORTED_DATASOURCE = new LocalizedFormats("INPUT_DATA_FROM_UNSUPPORTED_DATASOURCE", 89, "input data comes from unsupported datasource: {0}, supported sources: {1}, {2}");
        INSTANCES_NOT_COMPARABLE_TO_EXISTING_VALUES = new LocalizedFormats("INSTANCES_NOT_COMPARABLE_TO_EXISTING_VALUES", 90, "instance of class {0} not comparable to existing values");
        INSUFFICIENT_DATA = new LocalizedFormats("INSUFFICIENT_DATA", 91, "insufficient data");
        INSUFFICIENT_DATA_FOR_T_STATISTIC = new LocalizedFormats("INSUFFICIENT_DATA_FOR_T_STATISTIC", 92, "insufficient data for t statistic, needs at least 2, got {0}");
        INSUFFICIENT_DIMENSION = new LocalizedFormats("INSUFFICIENT_DIMENSION", 93, "insufficient dimension {0}, must be at least {1}");
        DIMENSION = new LocalizedFormats("DIMENSION", 94, "dimension ({0})");
        INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE = new LocalizedFormats("INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE", 95, "sample contains {0} observed points, at least {1} are required");
        INSUFFICIENT_ROWS_AND_COLUMNS = new LocalizedFormats("INSUFFICIENT_ROWS_AND_COLUMNS", 96, "insufficient data: only {0} rows and {1} columns.");
        INTEGRATION_METHOD_NEEDS_AT_LEAST_TWO_PREVIOUS_POINTS = new LocalizedFormats("INTEGRATION_METHOD_NEEDS_AT_LEAST_TWO_PREVIOUS_POINTS", 97, "multistep method needs at least {0} previous steps, got {1}");
        INTERNAL_ERROR = new LocalizedFormats("INTERNAL_ERROR", 98, "internal error, please fill a bug report at {0}");
        INVALID_BINARY_DIGIT = new LocalizedFormats("INVALID_BINARY_DIGIT", 99, "invalid binary digit: {0}");
        INVALID_BINARY_CHROMOSOME = new LocalizedFormats("INVALID_BINARY_CHROMOSOME", 100, "binary mutation works on BinaryChromosome only");
        INVALID_BRACKETING_PARAMETERS = new LocalizedFormats("INVALID_BRACKETING_PARAMETERS", 101, "invalid bracketing parameters:  lower bound={0},  initial={1}, upper bound={2}");
        INVALID_FIXED_LENGTH_CHROMOSOME = new LocalizedFormats("INVALID_FIXED_LENGTH_CHROMOSOME", 102, "one-point crossover only works with fixed-length chromosomes");
        INVALID_IMPLEMENTATION = new LocalizedFormats("INVALID_IMPLEMENTATION", 103, "required functionality is missing in {0}");
        INVALID_INTERVAL_INITIAL_VALUE_PARAMETERS = new LocalizedFormats("INVALID_INTERVAL_INITIAL_VALUE_PARAMETERS", 104, "invalid interval, initial value parameters:  lower={0}, initial={1}, upper={2}");
        INVALID_ITERATIONS_LIMITS = new LocalizedFormats("INVALID_ITERATIONS_LIMITS", 105, "invalid iteration limits: min={0}, max={1}");
        INVALID_MAX_ITERATIONS = new LocalizedFormats("INVALID_MAX_ITERATIONS", 106, "bad value for maximum iterations number: {0}");
        NOT_ENOUGH_DATA_REGRESSION = new LocalizedFormats("NOT_ENOUGH_DATA_REGRESSION", 107, "the number of observations is not sufficient to conduct regression");
        INVALID_REGRESSION_ARRAY = new LocalizedFormats("INVALID_REGRESSION_ARRAY", 108, "input data array length = {0} does not match the number of observations = {1} and the number of regressors = {2}");
        INVALID_REGRESSION_OBSERVATION = new LocalizedFormats("INVALID_REGRESSION_OBSERVATION", 109, "length of regressor array = {0} does not match the number of variables = {1} in the model");
        INVALID_ROUNDING_METHOD = new LocalizedFormats("INVALID_ROUNDING_METHOD", 110, "invalid rounding method {0}, valid methods: {1} ({2}), {3} ({4}), {5} ({6}), {7} ({8}), {9} ({10}), {11} ({12}), {13} ({14}), {15} ({16})");
        ITERATOR_EXHAUSTED = new LocalizedFormats("ITERATOR_EXHAUSTED", 111, "iterator exhausted");
        ITERATIONS = new LocalizedFormats("ITERATIONS", 112, "iterations");
        LCM_OVERFLOW_32_BITS = new LocalizedFormats("LCM_OVERFLOW_32_BITS", 113, "overflow: lcm({0}, {1}) is 2^31");
        LCM_OVERFLOW_64_BITS = new LocalizedFormats("LCM_OVERFLOW_64_BITS", 114, "overflow: lcm({0}, {1}) is 2^63");
        LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE = new LocalizedFormats("LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE", 115, "list of chromosomes bigger than maxPopulationSize");
        LOESS_EXPECTS_AT_LEAST_ONE_POINT = new LocalizedFormats("LOESS_EXPECTS_AT_LEAST_ONE_POINT", 116, "Loess expects at least 1 point");
        LOWER_BOUND_NOT_BELOW_UPPER_BOUND = new LocalizedFormats("LOWER_BOUND_NOT_BELOW_UPPER_BOUND", 117, "lower bound ({0}) must be strictly less than upper bound ({1})");
        LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT = new LocalizedFormats("LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT", 118, "lower endpoint ({0}) must be less than or equal to upper endpoint ({1})");
        MAP_MODIFIED_WHILE_ITERATING = new LocalizedFormats("MAP_MODIFIED_WHILE_ITERATING", 119, "map has been modified while iterating");
        EVALUATIONS = new LocalizedFormats("EVALUATIONS", 120, "evaluations");
        MAX_COUNT_EXCEEDED = new LocalizedFormats("MAX_COUNT_EXCEEDED", 121, "maximal count ({0}) exceeded");
        MAX_ITERATIONS_EXCEEDED = new LocalizedFormats("MAX_ITERATIONS_EXCEEDED", 122, "maximal number of iterations ({0}) exceeded");
        MINIMAL_STEPSIZE_REACHED_DURING_INTEGRATION = new LocalizedFormats("MINIMAL_STEPSIZE_REACHED_DURING_INTEGRATION", 123, "minimal step size ({1,number,0.00E00}) reached, integration needs {0,number,0.00E00}");
        MISMATCHED_LOESS_ABSCISSA_ORDINATE_ARRAYS = new LocalizedFormats("MISMATCHED_LOESS_ABSCISSA_ORDINATE_ARRAYS", 124, "Loess expects the abscissa and ordinate arrays to be of the same size, but got {0} abscissae and {1} ordinatae");
        MUTATION_RATE = new LocalizedFormats("MUTATION_RATE", 125, "mutation rate ({0})");
        NAN_ELEMENT_AT_INDEX = new LocalizedFormats("NAN_ELEMENT_AT_INDEX", 126, "element {0} is NaN");
        NAN_VALUE_CONVERSION = new LocalizedFormats("NAN_VALUE_CONVERSION", 127, "cannot convert NaN value");
        NEGATIVE_BRIGHTNESS_EXPONENT = new LocalizedFormats("NEGATIVE_BRIGHTNESS_EXPONENT", 128, "brightness exponent should be positive or null, but got {0}");
        NEGATIVE_COMPLEX_MODULE = new LocalizedFormats("NEGATIVE_COMPLEX_MODULE", 129, "negative complex module {0}");
        NEGATIVE_ELEMENT_AT_2D_INDEX = new LocalizedFormats("NEGATIVE_ELEMENT_AT_2D_INDEX", 130, "element ({0}, {1}) is negative: {2}");
        NEGATIVE_ELEMENT_AT_INDEX = new LocalizedFormats("NEGATIVE_ELEMENT_AT_INDEX", 131, "element {0} is negative: {1}");
        NEGATIVE_NUMBER_OF_SUCCESSES = new LocalizedFormats("NEGATIVE_NUMBER_OF_SUCCESSES", 132, "number of successes must be non-negative ({0})");
        NUMBER_OF_SUCCESSES = new LocalizedFormats("NUMBER_OF_SUCCESSES", 133, "number of successes ({0})");
        NEGATIVE_NUMBER_OF_TRIALS = new LocalizedFormats("NEGATIVE_NUMBER_OF_TRIALS", 134, "number of trials must be non-negative ({0})");
        NUMBER_OF_INTERPOLATION_POINTS = new LocalizedFormats("NUMBER_OF_INTERPOLATION_POINTS", 135, "number of interpolation points ({0})");
        NUMBER_OF_TRIALS = new LocalizedFormats("NUMBER_OF_TRIALS", 136, "number of trials ({0})");
        NOT_CONVEX = new LocalizedFormats("NOT_CONVEX", 137, "vertices do not form a convex hull in CCW winding");
        ROBUSTNESS_ITERATIONS = new LocalizedFormats("ROBUSTNESS_ITERATIONS", 138, "number of robustness iterations ({0})");
        START_POSITION = new LocalizedFormats("START_POSITION", 139, "start position ({0})");
        NON_CONVERGENT_CONTINUED_FRACTION = new LocalizedFormats("NON_CONVERGENT_CONTINUED_FRACTION", 140, "Continued fraction convergents failed to converge (in less than {0} iterations) for value {1}");
        NON_INVERTIBLE_TRANSFORM = new LocalizedFormats("NON_INVERTIBLE_TRANSFORM", 141, "non-invertible affine transform collapses some lines into single points");
        NON_POSITIVE_MICROSPHERE_ELEMENTS = new LocalizedFormats("NON_POSITIVE_MICROSPHERE_ELEMENTS", 142, "number of microsphere elements must be positive, but got {0}");
        NON_POSITIVE_POLYNOMIAL_DEGREE = new LocalizedFormats("NON_POSITIVE_POLYNOMIAL_DEGREE", 143, "polynomial degree must be positive: degree={0}");
        NON_REAL_FINITE_ABSCISSA = new LocalizedFormats("NON_REAL_FINITE_ABSCISSA", 144, "all abscissae must be finite real numbers, but {0}-th is {1}");
        NON_REAL_FINITE_ORDINATE = new LocalizedFormats("NON_REAL_FINITE_ORDINATE", 145, "all ordinatae must be finite real numbers, but {0}-th is {1}");
        NON_REAL_FINITE_WEIGHT = new LocalizedFormats("NON_REAL_FINITE_WEIGHT", 146, "all weights must be finite real numbers, but {0}-th is {1}");
        NON_SQUARE_MATRIX = new LocalizedFormats("NON_SQUARE_MATRIX", 147, "non square ({0}x{1}) matrix");
        NORM = new LocalizedFormats("NORM", 148, "Norm ({0})");
        NORMALIZE_INFINITE = new LocalizedFormats("NORMALIZE_INFINITE", 149, "Cannot normalize to an infinite value");
        NORMALIZE_NAN = new LocalizedFormats("NORMALIZE_NAN", 150, "Cannot normalize to NaN");
        NOT_ADDITION_COMPATIBLE_MATRICES = new LocalizedFormats("NOT_ADDITION_COMPATIBLE_MATRICES", 151, "{0}x{1} and {2}x{3} matrices are not addition compatible");
        NOT_DECREASING_NUMBER_OF_POINTS = new LocalizedFormats("NOT_DECREASING_NUMBER_OF_POINTS", 152, "points {0} and {1} are not decreasing ({2} < {3})");
        NOT_DECREASING_SEQUENCE = new LocalizedFormats("NOT_DECREASING_SEQUENCE", 153, "points {3} and {2} are not decreasing ({1} < {0})");
        NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS = new LocalizedFormats("NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS", 154, "not enough data ({0} rows) for this many predictors ({1} predictors)");
        NOT_ENOUGH_POINTS_IN_SPLINE_PARTITION = new LocalizedFormats("NOT_ENOUGH_POINTS_IN_SPLINE_PARTITION", 155, "spline partition must have at least {0} points, got {1}");
        NOT_INCREASING_NUMBER_OF_POINTS = new LocalizedFormats("NOT_INCREASING_NUMBER_OF_POINTS", 156, "points {0} and {1} are not increasing ({2} > {3})");
        NOT_INCREASING_SEQUENCE = new LocalizedFormats("NOT_INCREASING_SEQUENCE", 157, "points {3} and {2} are not increasing ({1} > {0})");
        NOT_MULTIPLICATION_COMPATIBLE_MATRICES = new LocalizedFormats("NOT_MULTIPLICATION_COMPATIBLE_MATRICES", 158, "{0}x{1} and {2}x{3} matrices are not multiplication compatible");
        NOT_POSITIVE_DEFINITE_MATRIX = new LocalizedFormats("NOT_POSITIVE_DEFINITE_MATRIX", 159, "not positive definite matrix");
        NON_POSITIVE_DEFINITE_MATRIX = new LocalizedFormats("NON_POSITIVE_DEFINITE_MATRIX", 160, "not positive definite matrix: diagonal element at ({1},{1}) is smaller than {2} ({0})");
        NON_POSITIVE_DEFINITE_OPERATOR = new LocalizedFormats("NON_POSITIVE_DEFINITE_OPERATOR", 161, "non positive definite linear operator");
        NON_SELF_ADJOINT_OPERATOR = new LocalizedFormats("NON_SELF_ADJOINT_OPERATOR", 162, "non self-adjoint linear operator");
        NON_SQUARE_OPERATOR = new LocalizedFormats("NON_SQUARE_OPERATOR", 163, "non square ({0}x{1}) linear operator");
        DEGREES_OF_FREEDOM = new LocalizedFormats("DEGREES_OF_FREEDOM", 164, "degrees of freedom ({0})");
        NOT_POSITIVE_DEGREES_OF_FREEDOM = new LocalizedFormats("NOT_POSITIVE_DEGREES_OF_FREEDOM", 165, "degrees of freedom must be positive ({0})");
        NOT_POSITIVE_ELEMENT_AT_INDEX = new LocalizedFormats("NOT_POSITIVE_ELEMENT_AT_INDEX", 166, "element {0} is not positive: {1}");
        NOT_POSITIVE_EXPONENT = new LocalizedFormats("NOT_POSITIVE_EXPONENT", 167, "invalid exponent {0} (must be positive)");
        NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE = new LocalizedFormats("NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE", 168, "number of elements should be positive ({0})");
        BASE = new LocalizedFormats("BASE", 169, "base ({0})");
        EXPONENT = new LocalizedFormats("EXPONENT", 170, "exponent ({0})");
        NOT_POSITIVE_LENGTH = new LocalizedFormats("NOT_POSITIVE_LENGTH", 171, "length must be positive ({0})");
        LENGTH = new LocalizedFormats("LENGTH", 172, "length ({0})");
        NOT_POSITIVE_MEAN = new LocalizedFormats("NOT_POSITIVE_MEAN", 173, "mean must be positive ({0})");
        MEAN = new LocalizedFormats("MEAN", 174, "mean ({0})");
        NOT_POSITIVE_NUMBER_OF_SAMPLES = new LocalizedFormats("NOT_POSITIVE_NUMBER_OF_SAMPLES", 175, "number of sample is not positive: {0}");
        NUMBER_OF_SAMPLES = new LocalizedFormats("NUMBER_OF_SAMPLES", 176, "number of samples ({0})");
        NOT_POSITIVE_PERMUTATION = new LocalizedFormats("NOT_POSITIVE_PERMUTATION", 177, "permutation k ({0}) must be positive");
        PERMUTATION_SIZE = new LocalizedFormats("PERMUTATION_SIZE", 178, "permutation size ({0}");
        NOT_POSITIVE_POISSON_MEAN = new LocalizedFormats("NOT_POSITIVE_POISSON_MEAN", 179, "the Poisson mean must be positive ({0})");
        NOT_POSITIVE_POPULATION_SIZE = new LocalizedFormats("NOT_POSITIVE_POPULATION_SIZE", 180, "population size must be positive ({0})");
        POPULATION_SIZE = new LocalizedFormats("POPULATION_SIZE", 181, "population size ({0})");
        NOT_POSITIVE_ROW_DIMENSION = new LocalizedFormats("NOT_POSITIVE_ROW_DIMENSION", 182, "invalid row dimension: {0} (must be positive)");
        NOT_POSITIVE_SAMPLE_SIZE = new LocalizedFormats("NOT_POSITIVE_SAMPLE_SIZE", 183, "sample size must be positive ({0})");
        NOT_POSITIVE_SCALE = new LocalizedFormats("NOT_POSITIVE_SCALE", 184, "scale must be positive ({0})");
        SCALE = new LocalizedFormats("SCALE", 185, "scale ({0})");
        NOT_POSITIVE_SHAPE = new LocalizedFormats("NOT_POSITIVE_SHAPE", 186, "shape must be positive ({0})");
        SHAPE = new LocalizedFormats("SHAPE", 187, "shape ({0})");
        NOT_POSITIVE_STANDARD_DEVIATION = new LocalizedFormats("NOT_POSITIVE_STANDARD_DEVIATION", 188, "standard deviation must be positive ({0})");
        STANDARD_DEVIATION = new LocalizedFormats("STANDARD_DEVIATION", 189, "standard deviation ({0})");
        NOT_POSITIVE_UPPER_BOUND = new LocalizedFormats("NOT_POSITIVE_UPPER_BOUND", 190, "upper bound must be positive ({0})");
        NOT_POSITIVE_WINDOW_SIZE = new LocalizedFormats("NOT_POSITIVE_WINDOW_SIZE", 191, "window size must be positive ({0})");
        NOT_POWER_OF_TWO = new LocalizedFormats("NOT_POWER_OF_TWO", 192, "{0} is not a power of 2");
        NOT_POWER_OF_TWO_CONSIDER_PADDING = new LocalizedFormats("NOT_POWER_OF_TWO_CONSIDER_PADDING", 193, "{0} is not a power of 2, consider padding for fix");
        NOT_POWER_OF_TWO_PLUS_ONE = new LocalizedFormats("NOT_POWER_OF_TWO_PLUS_ONE", 194, "{0} is not a power of 2 plus one");
        NOT_STRICTLY_DECREASING_NUMBER_OF_POINTS = new LocalizedFormats("NOT_STRICTLY_DECREASING_NUMBER_OF_POINTS", 195, "points {0} and {1} are not strictly decreasing ({2} <= {3})");
        NOT_STRICTLY_DECREASING_SEQUENCE = new LocalizedFormats("NOT_STRICTLY_DECREASING_SEQUENCE", 196, "points {3} and {2} are not strictly decreasing ({1} <= {0})");
        NOT_STRICTLY_INCREASING_KNOT_VALUES = new LocalizedFormats("NOT_STRICTLY_INCREASING_KNOT_VALUES", 197, "knot values must be strictly increasing");
        NOT_STRICTLY_INCREASING_NUMBER_OF_POINTS = new LocalizedFormats("NOT_STRICTLY_INCREASING_NUMBER_OF_POINTS", 198, "points {0} and {1} are not strictly increasing ({2} >= {3})");
        NOT_STRICTLY_INCREASING_SEQUENCE = new LocalizedFormats("NOT_STRICTLY_INCREASING_SEQUENCE", 199, "points {3} and {2} are not strictly increasing ({1} >= {0})");
        NOT_SUBTRACTION_COMPATIBLE_MATRICES = new LocalizedFormats("NOT_SUBTRACTION_COMPATIBLE_MATRICES", 200, "{0}x{1} and {2}x{3} matrices are not subtraction compatible");
        NOT_SUPPORTED_IN_DIMENSION_N = new LocalizedFormats("NOT_SUPPORTED_IN_DIMENSION_N", 201, "method not supported in dimension {0}");
        NOT_SYMMETRIC_MATRIX = new LocalizedFormats("NOT_SYMMETRIC_MATRIX", 202, "not symmetric matrix");
        NON_SYMMETRIC_MATRIX = new LocalizedFormats("NON_SYMMETRIC_MATRIX", 203, "non symmetric matrix: the difference between entries at ({0},{1}) and ({1},{0}) is larger than {2}");
        NO_BIN_SELECTED = new LocalizedFormats("NO_BIN_SELECTED", 204, "no bin selected");
        NO_CONVERGENCE_WITH_ANY_START_POINT = new LocalizedFormats("NO_CONVERGENCE_WITH_ANY_START_POINT", 205, "none of the {0} start points lead to convergence");
        NO_DATA = new LocalizedFormats("NO_DATA", 206, "no data");
        NO_DEGREES_OF_FREEDOM = new LocalizedFormats("NO_DEGREES_OF_FREEDOM", 207, "no degrees of freedom ({0} measurements, {1} parameters)");
        NO_DENSITY_FOR_THIS_DISTRIBUTION = new LocalizedFormats("NO_DENSITY_FOR_THIS_DISTRIBUTION", 208, "This distribution does not have a density function implemented");
        NO_FEASIBLE_SOLUTION = new LocalizedFormats("NO_FEASIBLE_SOLUTION", 209, "no feasible solution");
        NO_OPTIMUM_COMPUTED_YET = new LocalizedFormats("NO_OPTIMUM_COMPUTED_YET", 210, "no optimum computed yet");
        NO_REGRESSORS = new LocalizedFormats("NO_REGRESSORS", 211, "Regression model must include at least one regressor");
        NO_RESULT_AVAILABLE = new LocalizedFormats("NO_RESULT_AVAILABLE", 212, "no result available");
        NO_SUCH_MATRIX_ENTRY = new LocalizedFormats("NO_SUCH_MATRIX_ENTRY", 213, "no entry at indices ({0}, {1}) in a {2}x{3} matrix");
        NAN_NOT_ALLOWED = new LocalizedFormats("NAN_NOT_ALLOWED", 214, "NaN is not allowed");
        NULL_NOT_ALLOWED = new LocalizedFormats("NULL_NOT_ALLOWED", 215, "null is not allowed");
        ARRAY_ZERO_LENGTH_OR_NULL_NOT_ALLOWED = new LocalizedFormats("ARRAY_ZERO_LENGTH_OR_NULL_NOT_ALLOWED", 216, "a null or zero length array not allowed");
        COVARIANCE_MATRIX = new LocalizedFormats("COVARIANCE_MATRIX", 217, "covariance matrix");
        DENOMINATOR = new LocalizedFormats("DENOMINATOR", 218, "denominator");
        DENOMINATOR_FORMAT = new LocalizedFormats("DENOMINATOR_FORMAT", 219, "denominator format");
        FRACTION = new LocalizedFormats("FRACTION", 220, "fraction");
        FUNCTION = new LocalizedFormats("FUNCTION", 221, "function");
        IMAGINARY_FORMAT = new LocalizedFormats("IMAGINARY_FORMAT", 222, "imaginary format");
        INPUT_ARRAY = new LocalizedFormats("INPUT_ARRAY", 223, "input array");
        NUMERATOR = new LocalizedFormats("NUMERATOR", 224, "numerator");
        NUMERATOR_FORMAT = new LocalizedFormats("NUMERATOR_FORMAT", 225, "numerator format");
        OBJECT_TRANSFORMATION = new LocalizedFormats("OBJECT_TRANSFORMATION", 226, "conversion exception in transformation");
        REAL_FORMAT = new LocalizedFormats("REAL_FORMAT", 227, "real format");
        WHOLE_FORMAT = new LocalizedFormats("WHOLE_FORMAT", 228, "whole format");
        NUMBER_TOO_LARGE = new LocalizedFormats("NUMBER_TOO_LARGE", 229, "{0} is larger than the maximum ({1})");
        NUMBER_TOO_SMALL = new LocalizedFormats("NUMBER_TOO_SMALL", 230, "{0} is smaller than the minimum ({1})");
        NUMBER_TOO_LARGE_BOUND_EXCLUDED = new LocalizedFormats("NUMBER_TOO_LARGE_BOUND_EXCLUDED", 231, "{0} is larger than, or equal to, the maximum ({1})");
        NUMBER_TOO_SMALL_BOUND_EXCLUDED = new LocalizedFormats("NUMBER_TOO_SMALL_BOUND_EXCLUDED", 232, "{0} is smaller than, or equal to, the minimum ({1})");
        NUMBER_OF_SUCCESS_LARGER_THAN_POPULATION_SIZE = new LocalizedFormats("NUMBER_OF_SUCCESS_LARGER_THAN_POPULATION_SIZE", 233, "number of successes ({0}) must be less than or equal to population size ({1})");
        NUMERATOR_OVERFLOW_AFTER_MULTIPLY = new LocalizedFormats("NUMERATOR_OVERFLOW_AFTER_MULTIPLY", 234, "overflow, numerator too large after multiply: {0}");
        N_POINTS_GAUSS_LEGENDRE_INTEGRATOR_NOT_SUPPORTED = new LocalizedFormats("N_POINTS_GAUSS_LEGENDRE_INTEGRATOR_NOT_SUPPORTED", 235, "{0} points Legendre-Gauss integrator not supported, number of points must be in the {1}-{2} range");
        OBSERVED_COUNTS_ALL_ZERO = new LocalizedFormats("OBSERVED_COUNTS_ALL_ZERO", 236, "observed counts are all 0 in observed array {0}");
        OBSERVED_COUNTS_BOTTH_ZERO_FOR_ENTRY = new LocalizedFormats("OBSERVED_COUNTS_BOTTH_ZERO_FOR_ENTRY", 237, "observed counts are both zero for entry {0}");
        BOBYQA_BOUND_DIFFERENCE_CONDITION = new LocalizedFormats("BOBYQA_BOUND_DIFFERENCE_CONDITION", 238, "the difference between the upper and lower bound must be larger than twice the initial trust region radius ({0})");
        OUT_OF_BOUNDS_QUANTILE_VALUE = new LocalizedFormats("OUT_OF_BOUNDS_QUANTILE_VALUE", 239, "out of bounds quantile value: {0}, must be in (0, 100]");
        OUT_OF_BOUNDS_CONFIDENCE_LEVEL = new LocalizedFormats("OUT_OF_BOUNDS_CONFIDENCE_LEVEL", 240, "out of bounds confidence level {0}, must be between {1} and {2}");
        OUT_OF_BOUND_SIGNIFICANCE_LEVEL = new LocalizedFormats("OUT_OF_BOUND_SIGNIFICANCE_LEVEL", 241, "out of bounds significance level {0}, must be between {1} and {2}");
        SIGNIFICANCE_LEVEL = new LocalizedFormats("SIGNIFICANCE_LEVEL", 242, "significance level ({0})");
        OUT_OF_ORDER_ABSCISSA_ARRAY = new LocalizedFormats("OUT_OF_ORDER_ABSCISSA_ARRAY", 243, "the abscissae array must be sorted in a strictly increasing order, but the {0}-th element is {1} whereas {2}-th is {3}");
        OUT_OF_RANGE_ROOT_OF_UNITY_INDEX = new LocalizedFormats("OUT_OF_RANGE_ROOT_OF_UNITY_INDEX", 244, "out of range root of unity index {0} (must be in [{1};{2}])");
        OUT_OF_RANGE = new LocalizedFormats("OUT_OF_RANGE", 245, "out of range");
        OUT_OF_RANGE_SIMPLE = new LocalizedFormats("OUT_OF_RANGE_SIMPLE", 246, "{0} out of [{1}, {2}] range");
        OUT_OF_RANGE_LEFT = new LocalizedFormats("OUT_OF_RANGE_LEFT", 247, "{0} out of ({1}, {2}] range");
        OUT_OF_RANGE_RIGHT = new LocalizedFormats("OUT_OF_RANGE_RIGHT", 248, "{0} out of [{1}, {2}) range");
        OUTLINE_BOUNDARY_LOOP_OPEN = new LocalizedFormats("OUTLINE_BOUNDARY_LOOP_OPEN", 249, "an outline boundary loop is open");
        OVERFLOW = new LocalizedFormats("OVERFLOW", 250, "overflow");
        OVERFLOW_IN_FRACTION = new LocalizedFormats("OVERFLOW_IN_FRACTION", 251, "overflow in fraction {0}/{1}, cannot negate");
        OVERFLOW_IN_ADDITION = new LocalizedFormats("OVERFLOW_IN_ADDITION", 252, "overflow in addition: {0} + {1}");
        OVERFLOW_IN_SUBTRACTION = new LocalizedFormats("OVERFLOW_IN_SUBTRACTION", 253, "overflow in subtraction: {0} - {1}");
        OVERFLOW_IN_MULTIPLICATION = new LocalizedFormats("OVERFLOW_IN_MULTIPLICATION", 254, "overflow in multiplication: {0} * {1}");
        PERCENTILE_IMPLEMENTATION_CANNOT_ACCESS_METHOD = new LocalizedFormats("PERCENTILE_IMPLEMENTATION_CANNOT_ACCESS_METHOD", 255, "cannot access {0} method in percentile implementation {1}");
        PERCENTILE_IMPLEMENTATION_UNSUPPORTED_METHOD = new LocalizedFormats("PERCENTILE_IMPLEMENTATION_UNSUPPORTED_METHOD", 256, "percentile implementation {0} does not support {1}");
        PERMUTATION_EXCEEDS_N = new LocalizedFormats("PERMUTATION_EXCEEDS_N", 257, "permutation size ({0}) exceeds permuation domain ({1})");
        POLYNOMIAL = new LocalizedFormats("POLYNOMIAL", 258, "polynomial");
        POLYNOMIAL_INTERPOLANTS_MISMATCH_SEGMENTS = new LocalizedFormats("POLYNOMIAL_INTERPOLANTS_MISMATCH_SEGMENTS", 259, "number of polynomial interpolants must match the number of segments ({0} != {1} - 1)");
        POPULATION_LIMIT_NOT_POSITIVE = new LocalizedFormats("POPULATION_LIMIT_NOT_POSITIVE", 260, "population limit has to be positive");
        POWER_NEGATIVE_PARAMETERS = new LocalizedFormats("POWER_NEGATIVE_PARAMETERS", 261, "cannot raise an integral value to a negative power ({0}^{1})");
        PROPAGATION_DIRECTION_MISMATCH = new LocalizedFormats("PROPAGATION_DIRECTION_MISMATCH", 262, "propagation direction mismatch");
        RANDOMKEY_MUTATION_WRONG_CLASS = new LocalizedFormats("RANDOMKEY_MUTATION_WRONG_CLASS", 263, "RandomKeyMutation works only with RandomKeys, not {0}");
        ROOTS_OF_UNITY_NOT_COMPUTED_YET = new LocalizedFormats("ROOTS_OF_UNITY_NOT_COMPUTED_YET", 264, "roots of unity have not been computed yet");
        ROTATION_MATRIX_DIMENSIONS = new LocalizedFormats("ROTATION_MATRIX_DIMENSIONS", 265, "a {0}x{1} matrix cannot be a rotation matrix");
        ROW_INDEX_OUT_OF_RANGE = new LocalizedFormats("ROW_INDEX_OUT_OF_RANGE", 266, "row index {0} out of allowed range [{1}, {2}]");
        ROW_INDEX = new LocalizedFormats("ROW_INDEX", 267, "row index ({0})");
        SAME_SIGN_AT_ENDPOINTS = new LocalizedFormats("SAME_SIGN_AT_ENDPOINTS", 268, "function values at endpoints do not have different signs, endpoints: [{0}, {1}], values: [{2}, {3}]");
        SAMPLE_SIZE_EXCEEDS_COLLECTION_SIZE = new LocalizedFormats("SAMPLE_SIZE_EXCEEDS_COLLECTION_SIZE", 269, "sample size ({0}) exceeds collection size ({1})");
        SAMPLE_SIZE_LARGER_THAN_POPULATION_SIZE = new LocalizedFormats("SAMPLE_SIZE_LARGER_THAN_POPULATION_SIZE", 270, "sample size ({0}) must be less than or equal to population size ({1})");
        SIMPLEX_NEED_ONE_POINT = new LocalizedFormats("SIMPLEX_NEED_ONE_POINT", 271, "simplex must contain at least one point");
        SIMPLE_MESSAGE = new LocalizedFormats("SIMPLE_MESSAGE", 272, "{0}");
        SINGULAR_MATRIX = new LocalizedFormats("SINGULAR_MATRIX", 273, "matrix is singular");
        SINGULAR_OPERATOR = new LocalizedFormats("SINGULAR_OPERATOR", 274, "operator is singular");
        SUBARRAY_ENDS_AFTER_ARRAY_END = new LocalizedFormats("SUBARRAY_ENDS_AFTER_ARRAY_END", 275, "subarray ends after array end");
        TOO_LARGE_CUTOFF_SINGULAR_VALUE = new LocalizedFormats("TOO_LARGE_CUTOFF_SINGULAR_VALUE", 276, "cutoff singular value is {0}, should be at most {1}");
        TOO_LARGE_TOURNAMENT_ARITY = new LocalizedFormats("TOO_LARGE_TOURNAMENT_ARITY", 277, "tournament arity ({0}) cannot be bigger than population size ({1})");
        TOO_MANY_ELEMENTS_TO_DISCARD_FROM_ARRAY = new LocalizedFormats("TOO_MANY_ELEMENTS_TO_DISCARD_FROM_ARRAY", 278, "cannot discard {0} elements from a {1} elements array");
        TOO_MANY_REGRESSORS = new LocalizedFormats("TOO_MANY_REGRESSORS", 279, "too many regressors ({0}) specified, only {1} in the model");
        TOO_SMALL_COST_RELATIVE_TOLERANCE = new LocalizedFormats("TOO_SMALL_COST_RELATIVE_TOLERANCE", 280, "cost relative tolerance is too small ({0}), no further reduction in the sum of squares is possible");
        TOO_SMALL_INTEGRATION_INTERVAL = new LocalizedFormats("TOO_SMALL_INTEGRATION_INTERVAL", 281, "too small integration interval: length = {0}");
        TOO_SMALL_ORTHOGONALITY_TOLERANCE = new LocalizedFormats("TOO_SMALL_ORTHOGONALITY_TOLERANCE", 282, "orthogonality tolerance is too small ({0}), solution is orthogonal to the jacobian");
        TOO_SMALL_PARAMETERS_RELATIVE_TOLERANCE = new LocalizedFormats("TOO_SMALL_PARAMETERS_RELATIVE_TOLERANCE", 283, "parameters relative tolerance is too small ({0}), no further improvement in the approximate solution is possible");
        TRUST_REGION_STEP_FAILED = new LocalizedFormats("TRUST_REGION_STEP_FAILED", 284, "trust region step has failed to reduce Q");
        TWO_OR_MORE_CATEGORIES_REQUIRED = new LocalizedFormats("TWO_OR_MORE_CATEGORIES_REQUIRED", 285, "two or more categories required, got {0}");
        TWO_OR_MORE_VALUES_IN_CATEGORY_REQUIRED = new LocalizedFormats("TWO_OR_MORE_VALUES_IN_CATEGORY_REQUIRED", 286, "two or more values required in each category, one has {0}");
        UNABLE_TO_BRACKET_OPTIMUM_IN_LINE_SEARCH = new LocalizedFormats("UNABLE_TO_BRACKET_OPTIMUM_IN_LINE_SEARCH", 287, "unable to bracket optimum in line search");
        UNABLE_TO_COMPUTE_COVARIANCE_SINGULAR_PROBLEM = new LocalizedFormats("UNABLE_TO_COMPUTE_COVARIANCE_SINGULAR_PROBLEM", 288, "unable to compute covariances: singular problem");
        UNABLE_TO_FIRST_GUESS_HARMONIC_COEFFICIENTS = new LocalizedFormats("UNABLE_TO_FIRST_GUESS_HARMONIC_COEFFICIENTS", 289, "unable to first guess the harmonic coefficients");
        UNABLE_TO_ORTHOGONOLIZE_MATRIX = new LocalizedFormats("UNABLE_TO_ORTHOGONOLIZE_MATRIX", 290, "unable to orthogonalize matrix in {0} iterations");
        UNABLE_TO_PERFORM_QR_DECOMPOSITION_ON_JACOBIAN = new LocalizedFormats("UNABLE_TO_PERFORM_QR_DECOMPOSITION_ON_JACOBIAN", 291, "unable to perform Q.R decomposition on the {0}x{1} jacobian matrix");
        UNABLE_TO_SOLVE_SINGULAR_PROBLEM = new LocalizedFormats("UNABLE_TO_SOLVE_SINGULAR_PROBLEM", 292, "unable to solve: singular problem");
        UNBOUNDED_SOLUTION = new LocalizedFormats("UNBOUNDED_SOLUTION", 293, "unbounded solution");
        UNKNOWN_MODE = new LocalizedFormats("UNKNOWN_MODE", 294, "unknown mode {0}, known modes: {1} ({2}), {3} ({4}), {5} ({6}), {7} ({8}), {9} ({10}) and {11} ({12})");
        UNKNOWN_PARAMETER = new LocalizedFormats("UNKNOWN_PARAMETER", 295, "unknown parameter {0}");
        UNMATCHED_ODE_IN_EXPANDED_SET = new LocalizedFormats("UNMATCHED_ODE_IN_EXPANDED_SET", 296, "ode does not match the main ode set in the extended set");
        CANNOT_PARSE_AS_TYPE = new LocalizedFormats("CANNOT_PARSE_AS_TYPE", 297, "string \"{0}\" unparseable (from position {1}) as an object of type {2}");
        CANNOT_PARSE = new LocalizedFormats("CANNOT_PARSE", 298, "string \"{0}\" unparseable (from position {1})");
        UNPARSEABLE_3D_VECTOR = new LocalizedFormats("UNPARSEABLE_3D_VECTOR", 299, "unparseable 3D vector: \"{0}\"");
        UNPARSEABLE_COMPLEX_NUMBER = new LocalizedFormats("UNPARSEABLE_COMPLEX_NUMBER", 300, "unparseable complex number: \"{0}\"");
        UNPARSEABLE_REAL_VECTOR = new LocalizedFormats("UNPARSEABLE_REAL_VECTOR", 301, "unparseable real vector: \"{0}\"");
        UNSUPPORTED_EXPANSION_MODE = new LocalizedFormats("UNSUPPORTED_EXPANSION_MODE", 302, "unsupported expansion mode {0}, supported modes are {1} ({2}) and {3} ({4})");
        UNSUPPORTED_OPERATION = new LocalizedFormats("UNSUPPORTED_OPERATION", 303, "unsupported operation");
        ARITHMETIC_EXCEPTION = new LocalizedFormats("ARITHMETIC_EXCEPTION", 304, "arithmetic exception");
        ILLEGAL_STATE = new LocalizedFormats("ILLEGAL_STATE", 305, "illegal state");
        USER_EXCEPTION = new LocalizedFormats("USER_EXCEPTION", 306, "exception generated in user code");
        URL_CONTAINS_NO_DATA = new LocalizedFormats("URL_CONTAINS_NO_DATA", 307, "URL {0} contains no data");
        VALUES_ADDED_BEFORE_CONFIGURING_STATISTIC = new LocalizedFormats("VALUES_ADDED_BEFORE_CONFIGURING_STATISTIC", 308, "{0} values have been added before statistic is configured");
        VECTOR_LENGTH_MISMATCH = new LocalizedFormats("VECTOR_LENGTH_MISMATCH", 309, "vector length mismatch: got {0} but expected {1}");
        VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT = new LocalizedFormats("VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT", 310, "vector must have at least one element");
        WEIGHT_AT_LEAST_ONE_NON_ZERO = new LocalizedFormats("WEIGHT_AT_LEAST_ONE_NON_ZERO", 311, "weigth array must contain at least one non-zero value");
        WRONG_BLOCK_LENGTH = new LocalizedFormats("WRONG_BLOCK_LENGTH", 312, "wrong array shape (block length = {0}, expected {1})");
        WRONG_NUMBER_OF_POINTS = new LocalizedFormats("WRONG_NUMBER_OF_POINTS", 313, "{0} points are required, got only {1}");
        NUMBER_OF_POINTS = new LocalizedFormats("NUMBER_OF_POINTS", 314, "number of points ({0})");
        ZERO_DENOMINATOR = new LocalizedFormats("ZERO_DENOMINATOR", 315, "denominator must be different from 0");
        ZERO_DENOMINATOR_IN_FRACTION = new LocalizedFormats("ZERO_DENOMINATOR_IN_FRACTION", 316, "zero denominator in fraction {0}/{1}");
        ZERO_FRACTION_TO_DIVIDE_BY = new LocalizedFormats("ZERO_FRACTION_TO_DIVIDE_BY", 317, "the fraction to divide by must not be zero: {0}/{1}");
        ZERO_NORM = new LocalizedFormats("ZERO_NORM", 318, "zero norm");
        ZERO_NORM_FOR_ROTATION_AXIS = new LocalizedFormats("ZERO_NORM_FOR_ROTATION_AXIS", 319, "zero norm for rotation axis");
        ZERO_NORM_FOR_ROTATION_DEFINING_VECTOR = new LocalizedFormats("ZERO_NORM_FOR_ROTATION_DEFINING_VECTOR", 320, "zero norm for rotation defining vector");
        ZERO_NOT_ALLOWED = new LocalizedFormats("ZERO_NOT_ALLOWED", 321, "zero not allowed here");
        $VALUES = (new LocalizedFormats[] {
            ARGUMENT_OUTSIDE_DOMAIN, ARRAY_SIZE_EXCEEDS_MAX_VARIABLES, ARRAY_SIZES_SHOULD_HAVE_DIFFERENCE_1, ARRAY_SUMS_TO_ZERO, ASSYMETRIC_EIGEN_NOT_SUPPORTED, AT_LEAST_ONE_COLUMN, AT_LEAST_ONE_ROW, BANDWIDTH, BESSEL_FUNCTION_BAD_ARGUMENT, BESSEL_FUNCTION_FAILED_CONVERGENCE, 
            BINOMIAL_INVALID_PARAMETERS_ORDER, BINOMIAL_NEGATIVE_PARAMETER, CANNOT_CLEAR_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS, CANNOT_COMPUTE_0TH_ROOT_OF_UNITY, CANNOT_COMPUTE_BETA_DENSITY_AT_0_FOR_SOME_ALPHA, CANNOT_COMPUTE_BETA_DENSITY_AT_1_FOR_SOME_BETA, CANNOT_COMPUTE_NTH_ROOT_FOR_NEGATIVE_N, CANNOT_DISCARD_NEGATIVE_NUMBER_OF_ELEMENTS, CANNOT_FORMAT_INSTANCE_AS_3D_VECTOR, CANNOT_FORMAT_INSTANCE_AS_COMPLEX, 
            CANNOT_FORMAT_INSTANCE_AS_REAL_VECTOR, CANNOT_FORMAT_OBJECT_TO_FRACTION, CANNOT_INCREMENT_STATISTIC_CONSTRUCTED_FROM_EXTERNAL_MOMENTS, CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR, CANNOT_RETRIEVE_AT_NEGATIVE_INDEX, CANNOT_SET_AT_NEGATIVE_INDEX, CANNOT_SUBSTITUTE_ELEMENT_FROM_EMPTY_ARRAY, CANNOT_TRANSFORM_TO_DOUBLE, CARDAN_ANGLES_SINGULARITY, CLASS_DOESNT_IMPLEMENT_COMPARABLE, 
            CLOSEST_ORTHOGONAL_MATRIX_HAS_NEGATIVE_DETERMINANT, COLUMN_INDEX_OUT_OF_RANGE, COLUMN_INDEX, CONSTRAINT, CONTINUED_FRACTION_INFINITY_DIVERGENCE, CONTINUED_FRACTION_NAN_DIVERGENCE, CONTRACTION_CRITERIA_SMALLER_THAN_EXPANSION_FACTOR, CONTRACTION_CRITERIA_SMALLER_THAN_ONE, CONVERGENCE_FAILED, CROSSING_BOUNDARY_LOOPS, 
            CROSSOVER_RATE, CUMULATIVE_PROBABILITY_RETURNED_NAN, DIFFERENT_ROWS_LENGTHS, DIFFERENT_ORIG_AND_PERMUTED_DATA, DIGEST_NOT_INITIALIZED, DIMENSIONS_MISMATCH_2x2, DIMENSIONS_MISMATCH_SIMPLE, DIMENSIONS_MISMATCH, DISCRETE_CUMULATIVE_PROBABILITY_RETURNED_NAN, DISTRIBUTION_NOT_LOADED, 
            DUPLICATED_ABSCISSA_DIVISION_BY_ZERO, ELITISM_RATE, EMPTY_CLUSTER_IN_K_MEANS, EMPTY_INTERPOLATION_SAMPLE, EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY, EMPTY_SELECTED_COLUMN_INDEX_ARRAY, EMPTY_SELECTED_ROW_INDEX_ARRAY, EMPTY_STRING_FOR_IMAGINARY_CHARACTER, ENDPOINTS_NOT_AN_INTERVAL, EQUAL_VERTICES_IN_SIMPLEX, 
            EULER_ANGLES_SINGULARITY, EVALUATION, EXPANSION_FACTOR_SMALLER_THAN_ONE, FACTORIAL_NEGATIVE_PARAMETER, FAILED_BRACKETING, FAILED_FRACTION_CONVERSION, FIRST_COLUMNS_NOT_INITIALIZED_YET, FIRST_ELEMENT_NOT_ZERO, FIRST_ROWS_NOT_INITIALIZED_YET, FRACTION_CONVERSION_OVERFLOW, 
            FUNCTION_NOT_DIFFERENTIABLE, FUNCTION_NOT_POLYNOMIAL, GCD_OVERFLOW_32_BITS, GCD_OVERFLOW_64_BITS, HOLE_BETWEEN_MODELS_TIME_RANGES, ILL_CONDITIONED_OPERATOR, INCONSISTENT_STATE_AT_2_PI_WRAPPING, INDEX_LARGER_THAN_MAX, INDEX_NOT_POSITIVE, INDEX_OUT_OF_RANGE, 
            INDEX, NOT_FINITE_NUMBER, INFINITE_BOUND, ARRAY_ELEMENT, INFINITE_ARRAY_ELEMENT, INFINITE_VALUE_CONVERSION, INITIAL_CAPACITY_NOT_POSITIVE, INITIAL_COLUMN_AFTER_FINAL_COLUMN, INITIAL_ROW_AFTER_FINAL_ROW, INPUT_DATA_FROM_UNSUPPORTED_DATASOURCE, 
            INSTANCES_NOT_COMPARABLE_TO_EXISTING_VALUES, INSUFFICIENT_DATA, INSUFFICIENT_DATA_FOR_T_STATISTIC, INSUFFICIENT_DIMENSION, DIMENSION, INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE, INSUFFICIENT_ROWS_AND_COLUMNS, INTEGRATION_METHOD_NEEDS_AT_LEAST_TWO_PREVIOUS_POINTS, INTERNAL_ERROR, INVALID_BINARY_DIGIT, 
            INVALID_BINARY_CHROMOSOME, INVALID_BRACKETING_PARAMETERS, INVALID_FIXED_LENGTH_CHROMOSOME, INVALID_IMPLEMENTATION, INVALID_INTERVAL_INITIAL_VALUE_PARAMETERS, INVALID_ITERATIONS_LIMITS, INVALID_MAX_ITERATIONS, NOT_ENOUGH_DATA_REGRESSION, INVALID_REGRESSION_ARRAY, INVALID_REGRESSION_OBSERVATION, 
            INVALID_ROUNDING_METHOD, ITERATOR_EXHAUSTED, ITERATIONS, LCM_OVERFLOW_32_BITS, LCM_OVERFLOW_64_BITS, LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE, LOESS_EXPECTS_AT_LEAST_ONE_POINT, LOWER_BOUND_NOT_BELOW_UPPER_BOUND, LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, MAP_MODIFIED_WHILE_ITERATING, 
            EVALUATIONS, MAX_COUNT_EXCEEDED, MAX_ITERATIONS_EXCEEDED, MINIMAL_STEPSIZE_REACHED_DURING_INTEGRATION, MISMATCHED_LOESS_ABSCISSA_ORDINATE_ARRAYS, MUTATION_RATE, NAN_ELEMENT_AT_INDEX, NAN_VALUE_CONVERSION, NEGATIVE_BRIGHTNESS_EXPONENT, NEGATIVE_COMPLEX_MODULE, 
            NEGATIVE_ELEMENT_AT_2D_INDEX, NEGATIVE_ELEMENT_AT_INDEX, NEGATIVE_NUMBER_OF_SUCCESSES, NUMBER_OF_SUCCESSES, NEGATIVE_NUMBER_OF_TRIALS, NUMBER_OF_INTERPOLATION_POINTS, NUMBER_OF_TRIALS, NOT_CONVEX, ROBUSTNESS_ITERATIONS, START_POSITION, 
            NON_CONVERGENT_CONTINUED_FRACTION, NON_INVERTIBLE_TRANSFORM, NON_POSITIVE_MICROSPHERE_ELEMENTS, NON_POSITIVE_POLYNOMIAL_DEGREE, NON_REAL_FINITE_ABSCISSA, NON_REAL_FINITE_ORDINATE, NON_REAL_FINITE_WEIGHT, NON_SQUARE_MATRIX, NORM, NORMALIZE_INFINITE, 
            NORMALIZE_NAN, NOT_ADDITION_COMPATIBLE_MATRICES, NOT_DECREASING_NUMBER_OF_POINTS, NOT_DECREASING_SEQUENCE, NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS, NOT_ENOUGH_POINTS_IN_SPLINE_PARTITION, NOT_INCREASING_NUMBER_OF_POINTS, NOT_INCREASING_SEQUENCE, NOT_MULTIPLICATION_COMPATIBLE_MATRICES, NOT_POSITIVE_DEFINITE_MATRIX, 
            NON_POSITIVE_DEFINITE_MATRIX, NON_POSITIVE_DEFINITE_OPERATOR, NON_SELF_ADJOINT_OPERATOR, NON_SQUARE_OPERATOR, DEGREES_OF_FREEDOM, NOT_POSITIVE_DEGREES_OF_FREEDOM, NOT_POSITIVE_ELEMENT_AT_INDEX, NOT_POSITIVE_EXPONENT, NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE, BASE, 
            EXPONENT, NOT_POSITIVE_LENGTH, LENGTH, NOT_POSITIVE_MEAN, MEAN, NOT_POSITIVE_NUMBER_OF_SAMPLES, NUMBER_OF_SAMPLES, NOT_POSITIVE_PERMUTATION, PERMUTATION_SIZE, NOT_POSITIVE_POISSON_MEAN, 
            NOT_POSITIVE_POPULATION_SIZE, POPULATION_SIZE, NOT_POSITIVE_ROW_DIMENSION, NOT_POSITIVE_SAMPLE_SIZE, NOT_POSITIVE_SCALE, SCALE, NOT_POSITIVE_SHAPE, SHAPE, NOT_POSITIVE_STANDARD_DEVIATION, STANDARD_DEVIATION, 
            NOT_POSITIVE_UPPER_BOUND, NOT_POSITIVE_WINDOW_SIZE, NOT_POWER_OF_TWO, NOT_POWER_OF_TWO_CONSIDER_PADDING, NOT_POWER_OF_TWO_PLUS_ONE, NOT_STRICTLY_DECREASING_NUMBER_OF_POINTS, NOT_STRICTLY_DECREASING_SEQUENCE, NOT_STRICTLY_INCREASING_KNOT_VALUES, NOT_STRICTLY_INCREASING_NUMBER_OF_POINTS, NOT_STRICTLY_INCREASING_SEQUENCE, 
            NOT_SUBTRACTION_COMPATIBLE_MATRICES, NOT_SUPPORTED_IN_DIMENSION_N, NOT_SYMMETRIC_MATRIX, NON_SYMMETRIC_MATRIX, NO_BIN_SELECTED, NO_CONVERGENCE_WITH_ANY_START_POINT, NO_DATA, NO_DEGREES_OF_FREEDOM, NO_DENSITY_FOR_THIS_DISTRIBUTION, NO_FEASIBLE_SOLUTION, 
            NO_OPTIMUM_COMPUTED_YET, NO_REGRESSORS, NO_RESULT_AVAILABLE, NO_SUCH_MATRIX_ENTRY, NAN_NOT_ALLOWED, NULL_NOT_ALLOWED, ARRAY_ZERO_LENGTH_OR_NULL_NOT_ALLOWED, COVARIANCE_MATRIX, DENOMINATOR, DENOMINATOR_FORMAT, 
            FRACTION, FUNCTION, IMAGINARY_FORMAT, INPUT_ARRAY, NUMERATOR, NUMERATOR_FORMAT, OBJECT_TRANSFORMATION, REAL_FORMAT, WHOLE_FORMAT, NUMBER_TOO_LARGE, 
            NUMBER_TOO_SMALL, NUMBER_TOO_LARGE_BOUND_EXCLUDED, NUMBER_TOO_SMALL_BOUND_EXCLUDED, NUMBER_OF_SUCCESS_LARGER_THAN_POPULATION_SIZE, NUMERATOR_OVERFLOW_AFTER_MULTIPLY, N_POINTS_GAUSS_LEGENDRE_INTEGRATOR_NOT_SUPPORTED, OBSERVED_COUNTS_ALL_ZERO, OBSERVED_COUNTS_BOTTH_ZERO_FOR_ENTRY, BOBYQA_BOUND_DIFFERENCE_CONDITION, OUT_OF_BOUNDS_QUANTILE_VALUE, 
            OUT_OF_BOUNDS_CONFIDENCE_LEVEL, OUT_OF_BOUND_SIGNIFICANCE_LEVEL, SIGNIFICANCE_LEVEL, OUT_OF_ORDER_ABSCISSA_ARRAY, OUT_OF_RANGE_ROOT_OF_UNITY_INDEX, OUT_OF_RANGE, OUT_OF_RANGE_SIMPLE, OUT_OF_RANGE_LEFT, OUT_OF_RANGE_RIGHT, OUTLINE_BOUNDARY_LOOP_OPEN, 
            OVERFLOW, OVERFLOW_IN_FRACTION, OVERFLOW_IN_ADDITION, OVERFLOW_IN_SUBTRACTION, OVERFLOW_IN_MULTIPLICATION, PERCENTILE_IMPLEMENTATION_CANNOT_ACCESS_METHOD, PERCENTILE_IMPLEMENTATION_UNSUPPORTED_METHOD, PERMUTATION_EXCEEDS_N, POLYNOMIAL, POLYNOMIAL_INTERPOLANTS_MISMATCH_SEGMENTS, 
            POPULATION_LIMIT_NOT_POSITIVE, POWER_NEGATIVE_PARAMETERS, PROPAGATION_DIRECTION_MISMATCH, RANDOMKEY_MUTATION_WRONG_CLASS, ROOTS_OF_UNITY_NOT_COMPUTED_YET, ROTATION_MATRIX_DIMENSIONS, ROW_INDEX_OUT_OF_RANGE, ROW_INDEX, SAME_SIGN_AT_ENDPOINTS, SAMPLE_SIZE_EXCEEDS_COLLECTION_SIZE, 
            SAMPLE_SIZE_LARGER_THAN_POPULATION_SIZE, SIMPLEX_NEED_ONE_POINT, SIMPLE_MESSAGE, SINGULAR_MATRIX, SINGULAR_OPERATOR, SUBARRAY_ENDS_AFTER_ARRAY_END, TOO_LARGE_CUTOFF_SINGULAR_VALUE, TOO_LARGE_TOURNAMENT_ARITY, TOO_MANY_ELEMENTS_TO_DISCARD_FROM_ARRAY, TOO_MANY_REGRESSORS, 
            TOO_SMALL_COST_RELATIVE_TOLERANCE, TOO_SMALL_INTEGRATION_INTERVAL, TOO_SMALL_ORTHOGONALITY_TOLERANCE, TOO_SMALL_PARAMETERS_RELATIVE_TOLERANCE, TRUST_REGION_STEP_FAILED, TWO_OR_MORE_CATEGORIES_REQUIRED, TWO_OR_MORE_VALUES_IN_CATEGORY_REQUIRED, UNABLE_TO_BRACKET_OPTIMUM_IN_LINE_SEARCH, UNABLE_TO_COMPUTE_COVARIANCE_SINGULAR_PROBLEM, UNABLE_TO_FIRST_GUESS_HARMONIC_COEFFICIENTS, 
            UNABLE_TO_ORTHOGONOLIZE_MATRIX, UNABLE_TO_PERFORM_QR_DECOMPOSITION_ON_JACOBIAN, UNABLE_TO_SOLVE_SINGULAR_PROBLEM, UNBOUNDED_SOLUTION, UNKNOWN_MODE, UNKNOWN_PARAMETER, UNMATCHED_ODE_IN_EXPANDED_SET, CANNOT_PARSE_AS_TYPE, CANNOT_PARSE, UNPARSEABLE_3D_VECTOR, 
            UNPARSEABLE_COMPLEX_NUMBER, UNPARSEABLE_REAL_VECTOR, UNSUPPORTED_EXPANSION_MODE, UNSUPPORTED_OPERATION, ARITHMETIC_EXCEPTION, ILLEGAL_STATE, USER_EXCEPTION, URL_CONTAINS_NO_DATA, VALUES_ADDED_BEFORE_CONFIGURING_STATISTIC, VECTOR_LENGTH_MISMATCH, 
            VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT, WEIGHT_AT_LEAST_ONE_NON_ZERO, WRONG_BLOCK_LENGTH, WRONG_NUMBER_OF_POINTS, NUMBER_OF_POINTS, ZERO_DENOMINATOR, ZERO_DENOMINATOR_IN_FRACTION, ZERO_FRACTION_TO_DIVIDE_BY, ZERO_NORM, ZERO_NORM_FOR_ROTATION_AXIS, 
            ZERO_NORM_FOR_ROTATION_DEFINING_VECTOR, ZERO_NOT_ALLOWED
        });
    }
}
