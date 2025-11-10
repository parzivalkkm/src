// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessagesResources_fr.java

package org.apache.commons.math;

import java.util.ListResourceBundle;

public class MessagesResources_fr extends ListResourceBundle
{

    public MessagesResources_fr()
    {
    }

    public Object[][] getContents()
    {
        return (Object[][])((Object [][]) (CONTENTS)).clone();
    }

    private static final Object CONTENTS[][] = {
        {
            "must have n >= k for binomial coefficient (n,k), got n = {0}, k = {1}", "n doit \352tre sup\351rieur ou \351gal \340 k pour le coefficient du bin\364me (n,k), or n = {0}, k = {1}"
        }, {
            "must have n >= 0 for binomial coefficient (n,k), got n = {0}", "n doit \352tre positif pour le coefficient du bin\364me (n,k), or n = {0}"
        }, {
            "must have n >= 0 for n!, got n = {0}", "n doit \352tre positif pour le calcul de n!, or n = {0}"
        }, {
            "overflow: gcd({0}, {1}) is 2^31", "d\351passement de capacit\351 : le PGCD de {0} et {1} vaut 2^31"
        }, {
            "overflow: gcd({0}, {1}) is 2^63", "d\351passement de capacit\351 : le PGCD de {0} et {1} vaut 2^63"
        }, {
            "overflow: lcm({0}, {1}) is 2^31", "d\351passement de capacit\351 : le MCM de {0} et {1} vaut 2^31"
        }, {
            "overflow: lcm({0}, {1}) is 2^63", "d\351passement de capacit\351 : le MCM de {0} et {1} vaut 2^63"
        }, {
            "cannot raise an integral value to a negative power ({0}^{1})", "impossible d''\351lever une valeur enti\350re \340 une puissance n\351gative ({0}^{1})"
        }, {
            "invalid rounding method {0}, valid methods: {1} ({2}), {3} ({4}), {5} ({6}), {7} ({8}), {9} ({10}), {11} ({12}), {13} ({14}), {15} ({16})", "m\351thode d''arondi {0} invalide, m\351thodes valides : {1} ({2}), {3} ({4}), {5} ({6}), {7} ({8}), {9} ({10}), {11} ({12}), {13} ({14}), {15} ({16})"
        }, {
            "Cannot normalize to an infinite value", "impossible de normaliser vers une valeur infinie"
        }, {
            "Cannot normalize to NaN", "impossible de normaliser vers NaN"
        }, {
            "Array contains an infinite element, {0} at index {1}", "le tableau contient l''\351l\351ment infini {0} \340 l''index {1}"
        }, {
            "evaluation failed for argument = {0}", "erreur d''\351valuation pour l''argument {0}"
        }, {
            "Abscissa {0} is duplicated at both indices {1} and {2}", "Abscisse {0} dupliqu\351e aux indices {1} et {2}"
        }, {
            "Convergence failed", "\311chec de convergence"
        }, {
            "Argument {0} outside domain [{1} ; {2}]", "Argument {0} hors du domaine [{1} ; {2}]"
        }, {
            "Maximal number of iterations ({0}) exceeded", "Nombre maximal d''it\351rations ({0}) d\351pass\351"
        }, {
            "Maximal number of evaluations ({0}) exceeded", "Nombre maximal d''\351valuations ({0}) d\351pass\351"
        }, {
            "dimension mismatch {0} != {1}", "dimensions incompatibles {0} != {1}"
        }, {
            "no data", "aucune donn\351e"
        }, {
            "brightness exponent should be positive or null, but got {0}", "l''exposant de brillance devrait \352tre positif ou null, or e = {0}"
        }, {
            "number of microsphere elements must be positive, but got {0}", "le nombre d''\351l\351ments de la microsph\350re devrait \352tre positif, or n = {0}"
        }, {
            "not positive definite matrix", "matrice non d\351finie positive"
        }, {
            "not symmetric matrix", "matrice non symm\351trique"
        }, {
            "Unable to convert {0} to fraction after {1} iterations", "Impossible de convertir {0} en fraction apr\350s {1} it\351rations"
        }, {
            "Overflow trying to convert {0} to fraction ({1}/{2})", "D\351passement de capacit\351 lors de la conversion de {0} en fraction ({1}/{2})"
        }, {
            "numerator is null", "le num\351rateur est null"
        }, {
            "denimonator is null", "le d\351nominateur est null"
        }, {
            "denominator must be different from 0", "le d\351nominateur doit \352tre diff\351rent de 0"
        }, {
            "cannot convert NaN value", "les valeurs NaN ne peuvent \352tre converties"
        }, {
            "cannot convert infinite value", "les valeurs infinies ne peuvent \352tre converties"
        }, {
            "denominator format can not be null", "le format du d\351nominateur ne doit pas \352tre nul"
        }, {
            "numerator format can not be null", "le format du num\351rateur ne doit pas \352tre nul"
        }, {
            "cannot convert given object to a fraction number: {0}", "impossible de convertir l''objet sous forme d''un nombre rationnel : {0}"
        }, {
            "unparseable fraction number: \"{0}\"", "\351chec d''analyse du nombre rationnel \"{0}\""
        }, {
            "cannot format given object as a fraction number", "impossible de formater l''objet sous forme d''un nombre rationnel"
        }, {
            "whole format can not be null", "le format complet ne doit pas \352tre nul"
        }, {
            "function is null", "la fonction est nulle"
        }, {
            "bad value for maximum iterations number: {0}", "valeur invalide pour le nombre maximal d''it\351rations : {0}"
        }, {
            "invalid bracketing parameters:  lower bound={0},  initial={1}, upper bound={2}", "param\350tres d''encadrement invalides : borne inf\351rieure = {0}, valeur initiale = {1}, borne sup\351rieure = {2}"
        }, {
            "number of iterations={0}, maximum iterations={1}, initial={2}, lower bound={3}, upper bound={4}, final a value={5}, final b value={6}, f(a)={7}, f(b)={8}", "nombre d''it\351rations = {0}, it\351rations maximum = {1}, valeur initiale = {2}, borne inf\351rieure = {3}, borne sup\351rieure = {4}, valeur a finale = {5}, valeur b finale = {6}, f(a) = {7}, f(b) = {8}"
        }, {
            "polynomial degree must be positive: degree={0}", "le polyn\364me doit \352tre de degr\351 positif : degr\351 = {0}"
        }, {
            "function values at endpoints do not have different signs, endpoints: [{0}, {1}], values: [{2}, {3}]", "les valeurs de la fonctions aux bornes sont de m\352me signe, bornes : [{0}, {1}], valeurs : [{2}, {3}]"
        }, {
            "{0} points are required, got only {1}", "{0} sont n\351cessaires, seuls {1} ont \351t\351 fournis"
        }, {
            "points {0} and {1} are not strictly increasing ({2} >= {3})", "les points {0} et {1} ne sont pas strictement croissants ({2} >= {3})"
        }, {
            "points {0} and {1} are not strictly decreasing ({2} <= {3})", "les points {0} et {1} ne sont pas strictement d\351croissants ({2} <= {3})"
        }, {
            "points {0} and {1} are not increasing ({2} > {3})", "les points {0} et {1} ne sont pas croissants ({2} > {3})"
        }, {
            "points {0} and {1} are not decreasing ({2} < {3})", "les points {0} et {1} ne sont pas d\351croissants ({2} < {3})"
        }, {
            "bandwidth must be in the interval [0,1], but got {0}", "la largeur de bande doit \352tre dans l''intervalle [0, 1], alors qu'elle vaut {0}"
        }, {
            "the number of robustness iterations must be non-negative, but got {0}", "le nombre d''it\351rations robuste ne peut \352tre n\351gatif, alors qu''il est de {0}"
        }, {
            "Loess expects the abscissa and ordinate arrays to be of the same size, but got {0} abscissae and {1} ordinatae", "la r\351gression Loess n\351cessite autant d''abscisses que d''ordonn\351es, mais {0} abscisses et {1} ordonn\351es ont \351t\351 fournies"
        }, {
            "Loess expects at least 1 point", "la r\351gression Loess n\351cessite au moins un point"
        }, {
            "the bandwidth must be large enough to accomodate at least 2 points. There are {0}  data points, and bandwidth must be at least {1}  but it is only {2}", "la largeur de bande doit \352tre assez grande pour supporter au moins 2 points. Il y a {0}donn\351es et la largeur de bande doit \352tre au moins de {1}, or elle est seulement de {2}"
        }, {
            "all abscissae must be finite real numbers, but {0}-th is {1}", "toutes les abscisses doivent \352tre des nombres r\351els finis, mais l''abscisse {0} vaut {1}"
        }, {
            "all ordinatae must be finite real numbers, but {0}-th is {1}", "toutes les ordonn\351es doivent \352tre des nombres r\351els finis, mais l''ordonn\351e {0} vaut {1}"
        }, {
            "all weights must be finite real numbers, but {0}-th is {1}", "tous les poids doivent \352tre des nombres r\351els finis, mais le poids {0} vaut {1}"
        }, {
            "the abscissae array must be sorted in a strictly increasing order, but the {0}-th element is {1} whereas {2}-th is {3}", "les abscisses doivent \352tre en ordre strictement croissant, mais l''\351l\351ment {0} vaut {1} alors que l''\351l\351ment {2} vaut {3}"
        }, {
            "Continued fraction convergents diverged to +/- infinity for value {0}", "Divergence de fraction continue \340 l''infini pour la valeur {0}"
        }, {
            "Continued fraction convergents failed to converge for value {0}", "\311chec de convergence de fraction continue pour la valeur {0}"
        }, {
            "Continued fraction diverged to NaN for value {0}", "Divergence de fraction continue \340 NaN pour la valeur {0}"
        }, {
            "Conversion Exception in Transformation, Object is null", "Exception de conversion dans une transformation, l''objet est nul"
        }, {
            "Conversion Exception in Transformation: {0}", "Exception de conversion dans une transformation : {0}"
        }, {
            "no optimum computed yet", "aucun optimum n''a encore \351t\351 calcul\351"
        }, {
            "simplex must contain at least one point", "le simplex doit contenir au moins un point"
        }, {
            "equal vertices {0} and {1} in simplex configuration", "sommets {0} et {1} \351gaux dans la configuration du simplex"
        }, {
            "maximal number of evaluations exceeded ({0})", "nombre maximal d''\351valuations d\351pass\351 ({0})"
        }, {
            "unable to compute covariances: singular problem", "impossible de calculer les covariances : probl\350me singulier"
        }, {
            "no degrees of freedom ({0} measurements, {1} parameters)", "aucun degr\351 de libert\351 ({0} mesures, {1} param\350tres)"
        }, {
            "unable to solve: singular problem", "r\351solution impossible : probl\350me singulier"
        }, {
            "cost relative tolerance is too small ({0}), no further reduction in the sum of squares is possible", "trop petite tol\351rance relative sur le co\373t ({0}), aucune r\351duction de la somme des carr\351s n''est possible"
        }, {
            "parameters relative tolerance is too small ({0}), no further improvement in the approximate solution is possible", "trop petite tol\351rance relative sur les param\350tres ({0}), aucune am\351lioration de la solution approximative n''est possible"
        }, {
            "orthogonality tolerance is too small ({0}), solution is orthogonal to the jacobian", "trop petite tol\351rance sur l''orthogonalit\351 ({0}), la solution est orthogonale \340 la jacobienne"
        }, {
            "unable to perform Q.R decomposition on the {0}x{1} jacobian matrix", "impossible de calculer la factorisation Q.R de la matrice jacobienne {0}x{1}"
        }, {
            "unable to bracket optimum in line search", "impossible d''encadrer l''optimum lors de la recherche lin\351aire"
        }, {
            "unable to first guess the harmonic coefficients", "impossible de faire une premi\350re estimation des coefficients harmoniques"
        }, {
            "sample contains {0} observed points, at least {1} are required", "l''\351chantillon ne contient que {0} points alors qu''au moins {1} sont n\351cessaires"
        }, {
            "no feasible solution", "aucune solution r\351alisable"
        }, {
            "unbounded solution", "solution non born\351e"
        }, {
            "Cardan angles singularity", "singularit\351 d''angles de Cardan"
        }, {
            "Euler angles singularity", "singularit\351 d''angles d''Euler"
        }, {
            "a {0}x{1} matrix cannot be a rotation matrix", "une matrice {0}x{1} ne peut pas \352tre une matrice de rotation"
        }, {
            "the closest orthogonal matrix has a negative determinant {0}", "la matrice orthogonale la plus proche a un d\351terminant n\351gatif {0}"
        }, {
            "unable to orthogonalize matrix in {0} iterations", "impossible de rendre la matrice orthogonale en {0} it\351rations"
        }, {
            "minimal step size ({0,number,0.00E00}) reached, integration needs {1,number,0.00E00}", "pas minimal ({0,number,0.00E00}) atteint, l''int\351gration n\351cessite {1,number,0.00E00}"
        }, {
            "dimensions mismatch: state vector has dimension {0}, absolute tolerance vector has dimension {1}", "incompatibilit\351 de dimensions entre le vecteur d''\351tat ({0}), et le vecteur de tol\351rance absolue ({1})"
        }, {
            "dimensions mismatch: state vector has dimension {0}, relative tolerance vector has dimension {1}", "incompatibilit\351 de dimensions entre le vecteur d''\351tat ({0}), et le vecteur de tol\351rance relative ({1})"
        }, {
            "dimensions mismatch: ODE problem has dimension {0}, initial state vector has dimension {1}", "incompatibilit\351 de dimensions entre le probl\350me ODE ({0}), et le vecteur d''\351tat initial ({1})"
        }, {
            "dimensions mismatch: ODE problem has dimension {0}, final state vector has dimension {1}", "incompatibilit\351 de dimensions entre le probl\350me ODE ({0}), et le vecteur d''\351tat final ({1})"
        }, {
            "too small integration interval: length = {0}", "intervalle d''int\351gration trop petit : {0}"
        }, {
            "{0} method needs at least one previous point", "la m\351thode {0} n\351cessite au moins un point pr\351c\351dent"
        }, {
            "unexpected exception caught", "exception inattendue lev\351e"
        }, {
            "propagation direction mismatch", "directions de propagation incoh\351rentes"
        }, {
            "{0} wide hole between models time ranges", "trou de longueur {0} entre les domaines temporels des mod\350les"
        }, {
            "none of the {0} start points lead to convergence", "aucun des {0} points de d\351part n''aboutit \340 une convergence"
        }, {
            "unknown mode {0}, known modes: {1} ({2}), {3} ({4}), {5} ({6}), {7} ({8}), {9} ({10}) and {11} ({12})", "mode {0} inconnu, modes connus : {1} ({2}), {3} ({4}), {5} ({6}), {7} ({8}), {9} ({10}) et {11} ({12})"
        }, {
            "digest not initialized", "mod\350le empirique non initialis\351"
        }, {
            "distribution not loaded", "aucune distribution n''a \351t\351 charg\351e"
        }, {
            "no bin selected", "aucun compartiment s\351lectionn\351"
        }, {
            "input data comes from unsupported datasource: {0}, supported sources: {1}, {2}", "les donn\351es d''entr\351e proviennent d''une source non support\351e : {0}, sources support\351es : {1}, {2}"
        }, {
            "URL {0} contains no data", "l''adresse {0} ne contient aucune donn\351e"
        }, {
            "upper bound must be positive ({0})", "la borne sup\351rieure doit \352tre positive ({0})"
        }, {
            "length must be positive ({0})", "la longueur doit \352tre positive ({0})"
        }, {
            "upper bound ({0}) must be greater than lower bound ({1})", "la borne sup\351rieure ({0}) doit \352tre sup\351rieure \340 la borne inf\351rieure ({1})"
        }, {
            "permutation k ({0}) exceeds n ({1})", "la permutation k ({0}) d\351passe n ({1})"
        }, {
            "permutation k ({0}) must be positive", "la permutation k ({0}) doit \352tre positive"
        }, {
            "sample size ({0}) exceeds collection size ({1})", "la taille de l''\351chantillon ({0}) d\351passe la taille de la collection ({1})"
        }, {
            "cannot solve degree {0} equation", "impossible de r\351soudre une \351quation de degr\351 {0}"
        }, {
            "eigen decomposition of assymetric matrices not supported yet", "la d\351composition en valeurs/vecteurs propres de matrices non sym\351triques n''est pas encore disponible"
        }, {
            "a {0}x{1} matrix was provided instead of a square matrix", "une matrice {0}x{1} a \351t\351 fournie \340 la place d''une matrice carr\351e"
        }, {
            "matrix is singular", "matrice singuli\350re"
        }, {
            "cutoff singular value is {0}, should be at most {1}", "la valeur singuli\350re de coupure vaut {0}, elle ne devrait pas d\351passer {1}"
        }, {
            "dimensions mismatch: got {0}x{1} but expected {2}x{3}", "dimensions incoh\351rentes : {0}x{1} \340 la place de {2}x{3}"
        }, {
            "vector length mismatch: got {0} but expected {1}", "taille de vecteur invalide : {0} au lieu de {1} attendue"
        }, {
            "index {0} out of allowed range [{1}, {2}]", "index {0} hors de la plage autoris\351e [{1}, {2}]"
        }, {
            "vector must have at least one element", "un vecteur doit comporter au moins un \351l\351ment"
        }, {
            "position {0} and size {1} don't fit to the size of the input array {2}", "la position {0} et la taille {1} sont incompatibles avec la taille du tableau d''entr\351e {2}"
        }, {
            "invalid row dimension: {0} (must be positive)", "nombre de lignes invalide : {0} (doit \352tre positif)"
        }, {
            "invalid column dimension: {0} (must be positive)", "nombre de colonnes invalide : {0} (doit \352tre positif)"
        }, {
            "matrix must have at least one row", "une matrice doit comporter au moins une ligne"
        }, {
            "matrix must have at least one column", "une matrice doit comporter au moins une colonne"
        }, {
            "some rows have length {0} while others have length {1}", "certaines lignes ont une longueur de {0} alors que d''autres ont une longueur de {1}"
        }, {
            "row index {0} out of allowed range [{1}, {2}]", "index de ligne {0} hors de la plage autoris\351e [{1}, {2}]"
        }, {
            "column index {0} out of allowed range [{1}, {2}]", "index de colonne {0} hors de la plage autoris\351e [{1}, {2}]"
        }, {
            "initial row {0} after final row {1}", "ligne initiale {0} apr\350s la ligne finale {1}"
        }, {
            "initial column {0} after final column {1}", "colonne initiale {0} apr\350s la colonne finale {1}"
        }, {
            "empty selected row index array", "tableau des indices de lignes s\351lectionn\351es vide"
        }, {
            "empty selected column index array", "tableau des indices de colonnes s\351lectionn\351es vide"
        }, {
            "{0}x{1} and {2}x{3} matrices are not addition compatible", "les dimensions {0}x{1} et {2}x{3} sont incompatibles pour l'addition matricielle"
        }, {
            "{0}x{1} and {2}x{3} matrices are not subtraction compatible", "les dimensions {0}x{1} et {2}x{3} sont incompatibles pour la soustraction matricielle"
        }, {
            "{0}x{1} and {2}x{3} matrices are not multiplication compatible", "les dimensions {0}x{1} et {2}x{3} sont incompatibles pour la multiplication matricielle"
        }, {
            "wrong array shape (block length = {0}, expected {1})", "forme de tableau erron\351e (bloc de longueur {0} au lieu des {1} attendus)"
        }, {
            "cannot compute nth root for null or negative n: {0}", "impossible de calculer la racine ni\350me pour n n\351gatif ou nul : {0}"
        }, {
            "unparseable complex number: \"{0}\"", "\351chec d''analyse du nombre complexe \"{0}\""
        }, {
            "cannot format a {0} instance as a complex number", "impossible de formater une instance de {0} comme un nombre complexe"
        }, {
            "empty string for imaginary character", "cha\356ne vide pour le caract\350 imaginaire"
        }, {
            "null imaginary format", "format imaginaire nul"
        }, {
            "null real format", "format r\351el nul"
        }, {
            "negative complex module {0}", "module n\351gatif ({0}) pour un nombre complexe"
        }, {
            "unparseable 3D vector: \"{0}\"", "\351chec d''analyse du vecteur de dimension 3 \"{0}\""
        }, {
            "cannot format a {0} instance as a 3D vector", "impossible de formater une instance de {0} comme un vecteur de dimension 3"
        }, {
            "unparseable real vector: \"{0}\"", "\351chec d''analyse du vecteur r\351el \"{0}\""
        }, {
            "cannot format a {0} instance as a real vector", "impossible de formater une instance de {0} comme un vecteur r\351el"
        }, {
            "the index specified: {0} is larger than the current maximal index {1}", "l''index sp\351cifi\351 ({0}) d\351passe l''index maximal courant ({1})"
        }, {
            "elements cannot be retrieved from a negative array index {0}", "impossible d''extraire un \351l\351ment \340 un index n\351gatif ({0})"
        }, {
            "cannot set an element at a negative index {0}", "impossible de mettre un \351l\351ment \340 un index n\351gatif ({0})"
        }, {
            "cannot substitute an element from an empty array", "impossible de substituer un \351l\351ment dans un tableau vide"
        }, {
            "contraction criteria ({0}) smaller than the expansion factor ({1}).  This would lead to a never ending loop of expansion and contraction as a newly expanded internal storage array would immediately satisfy the criteria for contraction.", "crit\350re de contraction ({0}) inf\351rieur au facteur d''extension. Ceci induit une boucle infinie d''extensions/contractions car tout tableau de stockage fra\356chement \351tendu respecte imm\351diatement le crit\350re de contraction."
        }, {
            "contraction criteria smaller than one ({0}).  This would lead to a never ending loop of expansion and contraction as an internal storage array length equal to the number of elements would satisfy the contraction criteria.", "crit\350re de contraction inf\351rieur \340 un ({0}). Ceci induit une boucle infinie d''extensions/contractions car tout tableau de stockage de longueur \351gale au nombre d''\351l\351ments respecte le crit\350re de contraction."
        }, {
            "expansion factor smaller than one ({0})", "facteur d''extension inf\351rieur \340 un ({0})"
        }, {
            "cannot discard {0} elements from a {1} elements array", "impossible d''enlever {0} \351l\351ments d''un tableau en contenant {1}"
        }, {
            "cannot discard a negative number of elements ({0})", "impossible d''enlever un nombre d''\351l\351ments{0} n\351gatif"
        }, {
            "unsupported expansion mode {0}, supported modes are {1} ({2}) and {3} ({4})", "mode d''extension {0} no support\351, les modes support\351s sont {1} ({2}) et {3} ({4})"
        }, {
            "initial capacity ({0}) is not positive", "la capacit\351 initiale ({0}) n''est pas positive"
        }, {
            "index ({0}) is not positive", "l''indice ({0}) n''est pas positif"
        }, {
            "empty polynomials coefficients array", "tableau de coefficients polyn\364miaux vide"
        }, {
            "array sizes should have difference 1 ({0} != {1} + 1)", "les tableaux devraient avoir une diff\351rence de taille de 1 ({0} != {1} + 1)"
        }, {
            "identical abscissas x[{0}] == x[{1}] == {2} cause division by zero", "division par z\351ro caus\351e par les abscisses identiques x[{0}] == x[{1}] == {2}"
        }, {
            "spline partition must have at least {0} points, got {1}", "une partiction spline n\351cessite au moins {0} points, seuls {1} ont \351t\351 fournis"
        }, {
            "knot values must be strictly increasing", "les n\u0153uds d''interpolation doivent \352tre strictement croissants"
        }, {
            "number of polynomial interpolants must match the number of segments ({0} != {1} - 1)", "le nombre d''interpolants polyn\364miaux doit correspondre au nombre de segments ({0} != {1} - 1)"
        }, {
            "function to solve cannot be null", "la fonction \340 r\351soudre ne peux pas \352tre nulle"
        }, {
            "invalid interval, initial value parameters:  lower={0}, initial={1}, upper={2}", "param\350tres de l''intervalle initial invalides : borne inf = {0}, valeur initiale = {1}, borne sup = {2}"
        }, {
            "function values at endpoints do not have different signs.  Endpoints: [{0}, {1}], Values: [{2}, {3}]", "les valeurs de la fonction aux bornes n''ont pas des signes diff\351rents. Bornes : [{0}, {1}], valeurs : [{2}, {3}]"
        }, {
            "endpoints do not specify an interval: [{0}, {1}]", "les extr\351mit\351s ne constituent pas un intervalle : [{0}, {1}]"
        }, {
            "function is not polynomial", "la fonction n''est pas p\364lynomiale"
        }, {
            "function is not differentiable", "la fonction n''est pas diff\351rentiable"
        }, {
            "invalid iteration limits: min={0}, max={1}", "limites d''it\351rations invalides : min = {0}, max = {1}"
        }, {
            "{0} points Legendre-Gauss integrator not supported, number of points must be in the {1}-{2} range", "int\351grateur de Legendre-Gauss non support\351 en {0} points, le nombre de points doit \352tre entre {1} et {2}"
        }, {
            "zero denominator in fraction {0}/{1}", "d\351nominateur null dans le nombre rationnel {0}/{1}"
        }, {
            "overflow in fraction {0}/{1}, cannot negate", "d\351passement de capacit\351 pour la fraction {0}/{1}, son signe ne peut \352tre chang\351"
        }, {
            "overflow, numerator too large after multiply: {0}", "d\351passement de capacit\351 pour le num\351rateur apr\350s multiplication : {0}"
        }, {
            "the fraction to divide by must not be zero: {0}/{1}", "division par un nombre rationnel nul : {0}/{1}"
        }, {
            "null fraction", "fraction nulle"
        }, {
            "zero norm for rotation axis", "norme nulle pour un axe de rotation"
        }, {
            "zero norm for rotation defining vector", "norme nulle pour un axe de d\351finition de rotation"
        }, {
            "cannot normalize a zero norm vector", "impossible de normer un vecteur de norme nulle"
        }, {
            "zero norm", "norme nulle"
        }, {
            "no result available", "aucun r\351sultat n''est disponible"
        }, {
            "first {0} rows are not initialized yet", "les {0} premi\350res lignes ne sont pas encore initialis\351es"
        }, {
            "first {0} columns are not initialized yet", "les {0} premi\350res colonnes ne sont pas encore initialis\351es"
        }, {
            "class ({0}) does not implement Comparable", "la classe ({0}) n''implante pas l''interface Comparable"
        }, {
            "instance of class {0} not comparable to existing values", "l''instance de la classe {0} n''est pas comparable aux valeurs existantes"
        }, {
            "input arrays must have the same positive length ({0} and {1})", "les tableaux d''entr\351e doivent avoir la m\352me taille positive ({0} et {1})"
        }, {
            "input arrays must have the same length and at least two elements ({0} and {1})", "les tableaux d''entr\351e doivent avoir la m\352me taille et au moins deux \351l\351ments ({0} et {1})"
        }, {
            "arrays must have the same length and both must have at least two elements. xArray has size {0}, yArray has {1} elements", "les tableaux doivent avoir la m\352me taille et comporter au moins deux \351l\351ments. xArray a une taille de {0}, yArray a {1} \351l\351ments"
        }, {
            "insufficient data: only {0} rows and {1} columns.", "donn\351es insuffisantes : seulement {0} lignes et {1} colonnes."
        }, {
            "covariance matrix is null", "la matrice de covariance est nulle"
        }, {
            "invalid array dimensions. xArray has size {0}; yArray has {1} elements", "dimensions de tableaux invalides. xArray a une taille de {0}, yArray a {1} \351l\351ments"
        }, {
            "window size must be positive ({0})", "la taille de la fen\352tre doit \352tre positive ({0})"
        }, {
            "percentile implementation {0} does not support {1}", "l''implantation de pourcentage {0} ne dispose pas de la m\351thode {1}"
        }, {
            "cannot access {0} method in percentile implementation {1}", "acc\350s impossible \340 la m\351thode {0} dans l''implantation de pourcentage {1}"
        }, {
            "out of bounds quantile value: {0}, must be in (0, 100]", "valeur de quantile {0} hors bornes, doit \352tre dans l''intervalle ]0, 100]"
        }, {
            "input values array is null", "le tableau des valeurs d''entr\351es est nul"
        }, {
            "start position cannot be negative ({0})", "la position de d\351part ne peut pas \352tre n\351gative"
        }, {
            "length cannot be negative ({0})", "la longueur ne peut pas \352tre n\351gative"
        }, {
            "subarray ends after array end", "le sous-tableau se termine apr\350s la fin du tableau"
        }, {
            "{0} values have been added before statistic is configured", "{0} valeurs ont \351t\351 ajout\351es avant que la statistique ne soit configur\351e"
        }, {
            "statistics constructed from external moments cannot be incremented", "les statistiques bas\351es sur des moments externes ne peuvent pas \352tre incr\351ment\351es"
        }, {
            "statistics constructed from external moments cannot be cleared", "les statistiques bas\351es sur des moments externes ne peuvent pas \352tre remises \340 z\351ro"
        }, {
            "expected array length = {0}, must be at least 2", "le tableau des valeurs attendues a une longueur de {0}, elle devrait \352tre au moins de 2"
        }, {
            "observed array length = {0}, must be at least 2", "le tableau des valeurs observ\351es a une longueur de {0}, elle devrait \352tre au moins de 2"
        }, {
            "observed counts are all 0 in first observed array", "aucune occurrence dans le premier tableau des observations"
        }, {
            "observed counts are all 0 in second observed array", "aucune occurrence dans le second tableau des observations"
        }, {
            "observed counts are both zero for entry {0}", "les occurrences observ\351es sont toutes deux nulles pour l'entr\351e {0}"
        }, {
            "invalid row dimension: {0} (must be at least 2)", "nombre de lignes invalide : {0} (doit \352tre au moins de 2)"
        }, {
            "invalid column dimension: {0} (must be at least 2)", "nombre de colonnes invalide : {0} (doit \352tre au moins de 2)"
        }, {
            "element {0} is not positive: {1}", "l''\351l\351ment {0} n''est pas positif : {1}"
        }, {
            "element {0} is negative: {1}", "l''\351l\351ment {0} est n\351gatif : {1}"
        }, {
            "element ({0}, {1}) is negative: {2}", "l''\351l\351ment ({0}, {1}) est n\351gatif : {2}"
        }, {
            "two or more categories required, got {0}", "deux cat\351gories ou plus sont n\351cessaires, il y en a {0}"
        }, {
            "two or more values required in each category, one has {0}", "deux valeurs ou plus sont n\351cessaires pour chaque cat\351gorie, une cat\351gorie en a {0}"
        }, {
            "insufficient data for t statistic, needs at least 2, got {0}", "deux valeurs ou plus sont n\351cessaires pour la statistique t, il y en a {0}"
        }, {
            "out of bounds significance level {0}, must be between {1} and {2}", "niveau de signification {0} hors domaine, doit \352tre entre {1} et {2}"
        }, {
            "not enough data ({0} rows) for this many predictors ({1} predictors)", "pas assez de donn\351es ({0} lignes) pour {1} pr\351dicteurs"
        }, {
            "{0} out of [{1}, {2}] range", "{0} hors du domaine [{1}, {2}]"
        }, {
            "lower endpoint ({0}) must be less than or equal to upper endpoint ({1})", "la borne inf\351rieure ({0}) devrait \352tre inf\351rieure ou \351gale \340 la borne sup\351rieure ({1})"
        }, {
            "Cumulative probability function returned NaN for argument {0} p = {1}", "Fonction de probabilit\351 cumulative retourn\351 NaN \340 l''argument de {0} p = {1}"
        }, {
            "This distribution does not have a density function implemented", "La fonction de densit\351 pour cette distribution n'a pas \351t\351 mis en oeuvre"
        }, {
            "Discrete cumulative probability function returned NaN for argument {0}", "Discr\350tes fonction de probabilit\351 cumulative retourn\351 NaN \340 l''argument de {0}"
        }, {
            "number of trials must be non-negative ({0})", "le nombre d''essais ne doit pas \352tre n\351gatif ({0})"
        }, {
            "mean must be positive ({0})", "la moyenne doit \352tre positive ({0})"
        }, {
            "degrees of freedom must be positive ({0})", "les degr\351s de libert\351 doivent \352tre positifs ({0})"
        }, {
            "alpha must be positive ({0})", "alpha doit \352tre positif ({0})"
        }, {
            "beta must be positive ({0})", "beta doit \352tre positif ({0})"
        }, {
            "number of successes ({0}) must be less than or equal to population size ({1})", "le nombre de succ\350s doit \352tre inf\351rieur ou \351gal \340 la taille de la population ({1})"
        }, {
            "sample size ({0}) must be less than or equal to population size ({1})", "la taille de l''\351chantillon doit \352tre inf\351rieure ou \351gale \340 la taille de la population ({1})"
        }, {
            "population size must be positive ({0})", "la taille de la population doit \352tre positive ({0})"
        }, {
            "sample size must be positive ({0})", "la taille de l''\351chantillon doit \352tre positive ({0})"
        }, {
            "number of successes must be non-negative ({0})", "le nombre de succ\350s ne doit pas \352tre n\351gatif ({0})"
        }, {
            "standard deviation must be positive ({0})", "l''\351cart type doit \352tre positif ({0})"
        }, {
            "the Poisson mean must be positive ({0})", "la moyenne de Poisson doit \352tre positive ({0})"
        }, {
            "shape must be positive ({0})", "le facteur de forme doit \352tre positif ({0})"
        }, {
            "scale must be positive ({0})", "l''\351chelle doit \352tre positive ({0})"
        }, {
            "invalid number of elements {0} (must be positive)", "nombre d''\351l\351ments {0} invalide (doit \352tre positif)"
        }, {
            "invalid exponent {0} (must be positive)", "exposant {0} invalide (doit \352tre positif)"
        }, {
            "{0} is not a power of 2", "{0} n''est pas une puissance de 2"
        }, {
            "cannot compute 0-th root of unity, indefinite result", "impossible de calculer la racine z\351roi\350me de l''unit\351, r\351sultat ind\351fini"
        }, {
            "roots of unity have not been computed yet", "les racines de l''unit\351 n''ont pas encore \351t\351 calcul\351es"
        }, {
            "out of range root of unity index {0} (must be in [{1};{2}])", "index de racine de l''unit\351 hors domaine (devrait \352tre dans [{1}; {2}])"
        }, {
            "number of sample is not positive: {0}", "le nombre d''\351chantillons n''est pas positif : {0}"
        }, {
            "{0} is not a power of 2, consider padding for fix", "{0} n''est pas une puissance de 2, ajoutez des \351l\351ments pour corriger"
        }, {
            "some dimensions don't match: {0} != {1}", "certaines dimensions sont incoh\351rentes : {0} != {1}"
        }, {
            "{0} is not a power of 2 plus one", "{0} n''est pas une puissance de 2 plus un"
        }, {
            "first element is not 0: {0}", "le premier \351l\351ment n''est pas nul : {0}"
        }, {
            "map has been modified while iterating", "la table d''adressage a \351t\351 modifi\351e pendant l''it\351ration"
        }, {
            "iterator exhausted", "it\351ration achev\351e"
        }, {
            "internal error, please fill a bug report at {0}", "erreur interne, veuillez signaler l''erreur \340 {0}"
        }
    };

}
