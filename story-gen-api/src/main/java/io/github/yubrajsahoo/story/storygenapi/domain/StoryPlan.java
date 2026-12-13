package io.github.yubrajsahoo.story.storygenapi.domain;

import java.util.List;

/**
 * Represents a structured outline for a generated story and its chapters.
 *
 * @author Yubraj Sahoo
 * @param name title or working name of the planned story
 * @param description high-level premise or summary of the story arc
 * @param chapters ordered list of chapter plans that make up the story
 */
public record StoryPlan(
        String name,
        String description,
        List<ChapterPlan> chapters
) {
}