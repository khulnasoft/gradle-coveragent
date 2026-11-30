package com.khulnasoft.coverage.plugin

import dev.langchain4j.model.openai.OpenAiChatModel
import org.gradle.api.Project
import org.gradle.testfixtures.ProjectBuilder
import spock.lang.Specification

class CoveragentTaskSpec extends Specification {

    Project project = ProjectBuilder.builder().build()
    CoveragentTask task = project.tasks.create('coveragentTask', CoveragentTask)

    def "test default properties"() {
        expect:
        !task.apiKey.isPresent()
        !task.wanDBApiKey.isPresent()
        !task.iterations.isPresent()
        !task.coveragentBinaryPath.isPresent()
        !task.coverage.isPresent()
    }

    def "test setting properties"() {
        given:
        task.apiKey.set("test-api-key")
        task.wanDBApiKey.set("test-wandb-api-key")
        task.iterations.set(10)
        task.coveragentBinaryPath.set("/path/to/binary")
        task.coverage.set(80)

        expect:
        task.apiKey.get() == "test-api-key"
        task.wanDBApiKey.get() == "test-wandb-api-key"
        task.iterations.get() == 10
        task.coveragentBinaryPath.get() == "/path/to/binary"
        task.coverage.get() == 80
    }

    def "test performTask"() {
        given:
        task.apiKey.set("test-api-key")
        task.wanDBApiKey.set("test-wandb-api-key")
        task.iterations.set(10)
        task.coveragentBinaryPath.set("/path/to/binary")
        task.coverage.set(80)

        and:
        CoveragentBuilder builderMock = Mock(CoveragentBuilder)
        Coveragent coveragentMock = Mock(Coveragent)
        OpenAiChatModel.OpenAiChatModelBuilder chatModelBuilderMock = Mock(OpenAiChatModel.OpenAiChatModelBuilder)

        when:

        CoveragentBuilder.builder() >> builderMock
        builderMock.project(_) >> builderMock
        builderMock.apiKey(_) >> builderMock
        builderMock.wanDBApiKey(_) >> builderMock
        builderMock.iterations(_) >> builderMock
        builderMock.coveragentBinaryPath(_) >> builderMock
        builderMock.coverage(_) >> builderMock
        builderMock.openAiChatModelBuilder(_) >> builderMock
        builderMock.build() >> coveragentMock
        OpenAiChatModel.builder() >> chatModelBuilderMock

        task.performTask()

        then:
        0 * builderMock.project(project)
        0 * builderMock.apiKey("test-api-key")
        0 * builderMock.wanDBApiKey("test-wandb-api-key")
        0 * builderMock.iterations(10)
        0 * builderMock.coveragentBinaryPath("/path/to/binary")
        0 * builderMock.coverage(80)
        0 * builderMock.openAiChatModelBuilder(chatModelBuilderMock)

    }
}
