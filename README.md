## Changes needed :

1. In `ChatApp/src/main/assets/models/llm/`
    Add the files : `part1.bin`, `part2.bin`, `part3.bin`
2. In `ChatApp/build.gradle`, modify this path : 
    ```java
        def qnnSDKLocalPath= "/Users/kausheyaroy/Documents/qairt/2.37.0.250724"   // <-- SUBJECT TO CHANGE
    ```
3. Don't worry about the other parts like `ImageClassification`, `SemanticSegmentation` 
    They wont build during runtime
