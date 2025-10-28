package br.com.fiap.compareja.runners

import io.cucumber.junit.Cucumber
import io.cucumber.junit.CucumberOptions
import org.junit.runner.RunWith

@RunWith(Cucumber::class)
@CucumberOptions(
    features = ["src/test/resources/features"],
    glue = ["br.com.fiap.compareja.steps"],
    plugin = [
        "pretty",
        "html:target/cucumber-reports/cucumber-html-report",
        "json:target/cucumber-reports/cucumber.json",
        "junit:target/cucumber-reports/cucumber.xml"
    ],
    tags = "not @ignored"
)
class CucumberTestRunner

