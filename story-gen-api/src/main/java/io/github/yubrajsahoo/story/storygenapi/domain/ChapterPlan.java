package io.github.yubrajsahoo.story.storygenapi.domain;

/**
 * Represents the structural outline and length guidelines for a single story chapter.
 *
 * @author Yubraj Sahoo
 * @param name title or heading of the planned chapter
 * @param description summary of events, themes, or beats covered in the chapter
 * @param noOfParagraph target number of paragraphs to generate for the chapter
 * @param minNoOfWords minimum word-count guideline for the generated chapter
 */
public record ChapterPlan(
        String name,
        String description,
        String noOfParagraph,
        String minNoOfWords
) {
}
