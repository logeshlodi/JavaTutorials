# Contributing

Thanks for helping make these lessons better.

1. Fork the repository and create a branch.
2. Keep one concept per lesson file, in the package for its topic (`src/main/java/io/github/logeshlodi/javacore/lessonNN_topic`).
3. Explain the concept and the common mistakes in the class's Javadoc, in plain words.
4. Give the lesson a `main` method. `AllLessonsRunTest` runs it automatically; if it reads the keyboard, add its
   input to `KEYBOARD_INPUT` there.
5. When the output is deterministic, assert it in a test.
6. Write examples in your own words: no copied tutorial or book text.
7. Run `./mvnw verify` and open a pull request.

Code style: Java naming conventions, four-space indentation, no compiler warnings.
