package com.khulnasoft.coverage.plugin;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.gradle.api.Project;

import java.util.Optional;

public class CoveragentBuilder {
    private String apiKey;
    private String wanDBApiKey;
    private int iterations;
    private int coverage;
    private String coveragentBinaryPath;
    private ModelPrompter modelPrompter;
    private Optional<String> javaClassPath = Optional.empty();
    private Optional<String> javaTestClassPath = Optional.empty();
    private String projectPath;
    private Optional<String> javaClassDir = Optional.empty();
    private String buildDirectory;
    private CoveragentExecutor coveragentExecutor;
    private Project project;
    private OpenAiChatModel.OpenAiChatModelBuilder openAiChatModelBuilder;

    public static CoveragentBuilder builder() {
        return new CoveragentBuilder();
    }

    public CoveragentBuilder apiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public CoveragentBuilder wanDBApiKey(String wanDBApiKey) {
        this.wanDBApiKey = wanDBApiKey;
        return this;
    }

    public CoveragentBuilder iterations(int iterations) {
        this.iterations = iterations;
        return this;
    }

    public CoveragentBuilder coverage(int coverage) {
        this.coverage = coverage;
        return this;
    }

    public CoveragentBuilder coveragentBinaryPath(String coveragentBinaryPath) {
        this.coveragentBinaryPath = coveragentBinaryPath;
        return this;
    }

    public CoveragentBuilder modelPrompter(ModelPrompter modelPrompter) {
        this.modelPrompter = modelPrompter;
        return this;
    }

    public CoveragentBuilder javaClassPath(Optional<String> javaClassPath) {
        this.javaClassPath = javaClassPath;
        return this;
    }

    public CoveragentBuilder javaTestClassPath(Optional<String> javaTestClassPath) {
        this.javaTestClassPath = javaTestClassPath;
        return this;
    }

    public CoveragentBuilder projectPath(String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public CoveragentBuilder javaClassDir(Optional<String> javaClassDir) {
        this.javaClassDir = javaClassDir;
        return this;
    }

    public CoveragentBuilder buildDirectory(String buildDirectory) {
        this.buildDirectory = buildDirectory;
        return this;
    }

    public CoveragentBuilder coveragentExecutor(CoveragentExecutor coveragentExecutor) {
        this.coveragentExecutor = coveragentExecutor;
        return this;
    }

    public CoveragentBuilder project(Project project) {
        this.project = project;
        return this;
    }

    public CoveragentBuilder openAiChatModelBuilder(OpenAiChatModel.OpenAiChatModelBuilder openAiChatModelBuilder) {
        this.openAiChatModelBuilder = openAiChatModelBuilder;
        return this;
    }


    public Coveragent build() {
        return new Coveragent(this);
    }

    public OpenAiChatModel.OpenAiChatModelBuilder openAiChatModelBuilder() {
        return openAiChatModelBuilder;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getWanDBApiKey() {
        return wanDBApiKey;
    }

    public int getIterations() {
        return iterations;
    }

    public int getCoverage() {
        return coverage;
    }

    public String getCoveragentBinaryPath() {
        return coveragentBinaryPath;
    }

    public ModelPrompter getModelPrompter() {
        return modelPrompter;
    }

    public Optional<String> getJavaClassPath() {
        return javaClassPath;
    }

    public Optional<String> getJavaTestClassPath() {
        return javaTestClassPath;
    }

    public String getProjectPath() {
        return projectPath;
    }

    public Optional<String> getJavaClassDir() {
        return javaClassDir;
    }

    public String getBuildDirectory() {
        return buildDirectory;
    }

    public CoveragentExecutor getCoveragentExecutor() {
        return coveragentExecutor;
    }

    public Project getProject() {
        return project;
    }
}
