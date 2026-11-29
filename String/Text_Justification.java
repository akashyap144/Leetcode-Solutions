import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int index = 0;

        while (index < words.length) {
            int count = words[index].length();
            int last = index + 1;

            while (last < words.length) {
                if (words[last].length() + 1 + count > maxWidth) break;
                count += 1 + words[last].length();
                last++;
            }

            StringBuilder builder = new StringBuilder();
            int numberOfWords = last - index;

            if (last == words.length || numberOfWords == 1) {
                for (int i = index; i < last; i++) {
                    builder.append(words[i]);
                    if (i < last - 1) {
                        builder.append(" ");
                    }
                }
             
                while (builder.length() < maxWidth) {
                    builder.append(" ");
                }
            } else {
               
                int totalWordLength = 0;
                for (int i = index; i < last; i++) {
                    totalWordLength += words[i].length();
                }

                int totalSpaces = maxWidth - totalWordLength;
                int spacesPerGap = totalSpaces / (numberOfWords - 1);
                int extraSpaces = totalSpaces % (numberOfWords - 1);

                for (int i = index; i < last; i++) {
                    builder.append(words[i]);

                    if (i < last - 1) {
                        int spacesToApply = spacesPerGap + (i - index < extraSpaces ? 1 : 0);
                        for (int s = 0; s < spacesToApply; s++) {
                            builder.append(" ");
                        }
                    }
                }
            }

            result.add(builder.toString());
            index = last;
        }

        return result;
    }
}
