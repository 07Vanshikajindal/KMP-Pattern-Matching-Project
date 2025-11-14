**Project: KMP String Matching Tool**

**Assignment: String Matching Implementation (Java)**

**What this project does :** This project implements the Knuth–Morris–Pratt (KMP) string matching algorithm from scratch in 
                         Java. It searches a given pattern inside a given text and returns all starting positions where 
                         the pattern appears. The program also measures how long the search takes and saves results 
                         into a CSV file.

**After running a search the result will be appended to src/main/resources/results.csv. Each row has the format:**

text,pattern,time_in_nanoseconds,number_of_matches

**What each file does:**
_**KMPMatcher.java**:_ 
This file contains two main pieces:

**computeLPS(String pattern)**: builds the LPS (longest prefix which is also suffix) array. LPS helps the algorithm skip comparisons when a mismatch happens.

**search(String text, String pattern)**: uses the LPS array to scan the text efficiently and find all starting indices where the pattern occurs.

**Important improvement included**: early check for empty pattern (pattern == null || pattern.isEmpty()). This prevents a runtime error (StringIndexOutOfBoundsException) and returns an empty result list instead.

**_CSVLogger.java_**

A tiny helper that opens results.csv in append mode and writes one line per run. If the file does not exist, append mode creates it (depending on environment).

**_Main.java_**

Command-line interface. It asks the user to enter a text and a pattern, runs the KMP search, prints results (matches and time taken), and calls CSVLogger.log(...) to save a row.

_**KMPTest.java**_

Contains JUnit tests for:

short string no-match

medium example match

overlapping matches

long stress test (e.g., 5000 A's, then BABA, then 5000 A's)

edge cases (pattern longer than text, empty pattern)

Sample CSV results (what your results.csv looks like)

You shared these example rows:

avnbsndjekbbbbccc,bb,1872300,3
abcabcabcdeabcd,ab,4104900,4
abcabcabcababbaaaadada,ab,4272200,5
rereretttttwwwwwfshhsabdaccAAACCCC,ac,2543800,1

Each row means: text,pattern,time(ns),matches

Complexity analysis 

**_Time complexity: O(n + m)_**

Building the LPS array takes O(m) where m is pattern length.

Scanning the text with KMP takes O(n) where n is the text length. Thanks to the LPS array, we never re-check characters unnecessarily.

So total is linear in the sum of text and pattern lengths.

**_Space complexity: O(m)_**

The algorithm stores the LPS array of length m and a few integer variables. The output list of matches can be up to O(n) in the worst case (if pattern is e.g., single char and text is all that char), but algorithmic extra memory is O(m).

**Limitations and notes** 

The current CLI treats strings literally and is case-sensitive. If you need case-insensitive matching, convert both text and pattern to the same case before searching.

For extremely large inputs (multi-GB strings) the program may run into memory or IO limitations; for real large-scale use, streaming inputs and more advanced file handling would be needed.

results.csv stores full text in the CSV row. For long texts, consider storing a short identifier or truncated text to keep CSV readable.

**How to interpret the saved results** 

time is measured in nanoseconds. For short inputs the time is small and dominated by JVM overhead; for bigger inputs the time reflects algorithm work.

matches is the count of pattern occurrences found.

Compare time across different text lengths to see how performance scales. For KMP you should see nearly linear scaling.

Future improvements (quick ideas)

Add options for case-insensitive search, or regex-like preprocessing.

Add a small GUI using zenity/Swing or web interface for easier demos.

Add streaming mode or file-based search for very large texts.

Add more performance metrics (average comparison count, memory measurements).