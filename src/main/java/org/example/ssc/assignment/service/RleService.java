package org.example.ssc.assignment.service;


import org.springframework.stereotype.Service;

import static org.apache.commons.lang3.StringUtils.isAlpha;
import static org.example.ssc.assignment.constants.RleConstants.INVALID_INPUT;

@Service
public class RleService {

    public String encode(String input) {
        validateInput(input);

        char[] chars = input.toLowerCase().toCharArray();
        return applyRunLengthEncoding(chars);
    }

    private void validateInput(String input) {
        if (!isAlpha(input)) {
            throw new IllegalArgumentException(INVALID_INPUT);
        }
    }

    private String applyRunLengthEncoding(char[] chars) {
        StringBuilder result = new StringBuilder();

        int count = 1;

        for (int i = 0; i < chars.length; i++) {
            boolean isLastChar = (i == chars.length - 1);
            boolean isSameAsNext = !isLastChar && chars[i] == chars[i + 1];

            if (isSameAsNext) {
                count++;
            } else {
                appendEncoded(result, chars[i], count);
                count = 1;
            }
        }

        return result.toString();
    }

    private void appendEncoded(StringBuilder result, char character, int count) {
        result.append(character).append(count);
    }

}
