package com.khulnasoft.coverage.plugin

import org.gradle.api.Project
import org.gradle.api.logging.Logger
import spock.lang.Specification

class CoveragentBuilderSpec extends Specification {
    void setup() {
    }
    // Builder correctly initializes all fields
    def "should initialize all fields correctly when built"() {
        given:
        Project project = Mock(Project)
        Logger logger = Mock(Logger)
        def builder = new CoveragentBuilder()
                .apiKey("testApiKey")
                .wanDBApiKey("testWanDBApiKey")
                .iterations(5)
                .coverage(80)
                .coveragentBinaryPath("/path/to/binary")
                .modelPrompter(Mock(ModelPrompter))
                .javaClassPath(Optional.of("/path/to/class"))
                .javaTestClassPath(Optional.of("/path/to/test/class"))
                .projectPath("/path/to/project")
                .javaClassDir(Optional.of("/path/to/class/dir"))
                .buildDirectory("/path/to/build")
                .coveragentExecutor(Mock(CoveragentExecutor))
                .project(project)

        when:
        def coveragent = builder.build()

        then:
        1 * project.getLogger() >> logger
        coveragent.apiKey == "testApiKey"
        coveragent.wanDBApiKey == "testWanDBApiKey"
        coveragent.iterations == 5
        coveragent.coverage == 80
        coveragent.coveragentBinaryPath == "/path/to/binary"
        coveragent.modelPrompter != null
        coveragent.javaClassPath.get() == "/path/to/class"
        coveragent.javaTestClassPath.get() == "/path/to/test/class"
        coveragent.projectPath == "/path/to/project"
        coveragent.javaClassDir.get() == "/path/to/class/dir"
        coveragent.buildDirectory == "/path/to/build"
        coveragent.coveragentExecutor != null
        coveragent.project != null
    }

}
